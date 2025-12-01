package co.com.flexiespumas.erp.services.inventory;

import co.com.flexiespumas.erp.entities.product.Category;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.repositories.inventory.CategoryRepository;
import co.com.flexiespumas.erp.request.utils.ParentRequest;
import co.com.flexiespumas.erp.responses.users.ModuleResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import co.com.flexiespumas.erp.responses.utils.VerifyUsingResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    @Autowired
    CategoryRepository categoryRepository;


    /*
     * Listado de todas las categorias registradas
     * */
    public List<Category> findAllCategories() {
        return categoryRepository.findAll();
    }

    /*
     *Listado de todas las categorias con sus respectivas subcategorias
     * */
    public List<ModuleResponse> findAllCategoriesAndSubcategorties() {
        List<Category> categories = this.findAllParentCategories();
        List<ModuleResponse> moduleResponses = new ArrayList<>();

        if (!categories.isEmpty()) {
            for (Category cat : categories) {
                ModuleResponse modResponse = new ModuleResponse();
                modResponse.setId(cat.getId());
                modResponse.setName(cat.getName());
                List<ModuleResponse> subModuleList = new ArrayList<>();
                List<Category> subCategories = categoryRepository.findCategoryByParentAndIsActiveTrue(cat);
                if (!subCategories.isEmpty()) {
                    for (Category sub : subCategories) {
                        ModuleResponse subCategory = new ModuleResponse();
                        subCategory.setId(sub.getId());
                        subCategory.setName(sub.getName());
                        subModuleList.add(subCategory);
                    }
                }
                moduleResponses.add(modResponse);
            }
        }
        return moduleResponses;
    }

    /*
     * Listado de todas las categorias padres
     * */
    public List<Category> findAllParentCategories() {
        return categoryRepository.findCategoryByParentIsNullAndIsActiveTrue();
    }

    /*
     *Busqueda de categoria por id
     * */
    public Category findCategoryById(Long id) {
        Optional<Category> category = categoryRepository.findByIdAndIsActiveTrue(id);
        if (category.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR01", "NotFound exception",
                    Collections.singletonList("The category was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return category.get();
    }

    /*
     *Busqueda de categoria por nombre
     * */
    public Category findCategoryByName(String name) {
        Optional<Category> category = categoryRepository.findByNameEqualsIgnoreCase(name);
        if (category.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("N01GNR02", "Request exception",
                    Collections.singletonList("The category " + name + " was not found"));
            throw new NotFoundException(new ErrorResponse(errors));
        }
        return category.get();
    }

    /*
     *Creacion de una nueva categoria
     * */
    public Category createCategory(ParentRequest parentRequest) {
        Category category = new Category();
        Optional<Category> categoryOptional = categoryRepository.findByNameEqualsIgnoreCase(parentRequest.getName());
        if (!categoryOptional.isEmpty()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01CAT01", "Request exception",
                    Collections.singletonList("The category already exist"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        if (parentRequest.getParentId() == null) {
            category.setName(parentRequest.getName());
        } else {

            Optional<Category> parentCategoryOptional = categoryRepository.findById(parentRequest.getParentId());
            if (parentCategoryOptional.isEmpty()) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01CAT02", "Request exception",
                        Collections.singletonList("The parent category was not found"));
                throw new NotFoundException(new ErrorResponse(errors));
            }
            if (parentCategoryOptional.get().getParent() != null) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01CAT03", "Request exception",
                        Collections.singletonList("The category " + parentCategoryOptional.get().getName() + " is not a parent module"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            category.setName(parentRequest.getName());
            category.setParent(parentCategoryOptional.get());

        }
        category.setActive(true);
        categoryRepository.save(category);
        return category;
    }

    /*
     *Actualizacion de una categoria especifica
     * */
    public Category updateCategory(ParentRequest updateParentRequest, Long categoryId) {

        if (categoryId == 1 || categoryId == 2) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01CAT05", "Request exception",
                    Collections.singletonList("You do not have permissions to update this category"));
            throw new BadRequestException(new ErrorResponse(errors));
        }

        Category category = this.findCategoryById(categoryId);

        if (updateParentRequest.getName().equals(category.getName())) {
            if (updateParentRequest.getParentId() != null) {
                Category validateParent = this.verifyParentCategory(updateParentRequest.getParentId());
                if (validateParent == null) {
                    ErrorDetailResponse errors = new ErrorDetailResponse("C01CAT03", "Request exception",
                            Collections.singletonList("The parent category is not a parent module"));
                    throw new BadRequestException(new ErrorResponse(errors));
                }
                category.setParent(validateParent);
            }
        } else {
            Optional<Category> categoryOptional = categoryRepository.findByNameEqualsIgnoreCase(updateParentRequest.getName());
            if (!categoryOptional.isEmpty()) {
                ErrorDetailResponse errors = new ErrorDetailResponse("C01CAT01", "Request exception",
                        Collections.singletonList("The category already exist"));
                throw new BadRequestException(new ErrorResponse(errors));
            }
            category.setName(updateParentRequest.getName());
            if (updateParentRequest.getParentId() != null) {
                Category validateParent = this.verifyParentCategory(updateParentRequest.getParentId());
                if (validateParent == null) {
                    ErrorDetailResponse errors = new ErrorDetailResponse("C01CAT03", "Request exception",
                            Collections.singletonList("The parent category is not a parent module"));
                    throw new BadRequestException(new ErrorResponse(errors));
                }
                category.setParent(validateParent);

            }
        }
        categoryRepository.save(category);
        return category;
    }

    /*
     *Verificacion de categoria para saber si es una categoria padre
     * */
    public Category verifyParentCategory(Long categoryId) {
        Category category = this.findCategoryById(categoryId);
        if (category.getParent() != null) {
            return null;
        }
        return category;
    }

    /*
     *Eliminacion logica de una categoria y sus respectivos padres si se tiene relacion
     * */
    public Category deleteCategoryById(Long categoryId) {
        Category category = this.findCategoryById(categoryId);
        VerifyUsingResponse verifyUsingResponse = this.verifyUsingCategory(categoryId);
        if (verifyUsingResponse.isUsed()) {
            ErrorDetailResponse errors = new ErrorDetailResponse("C01CAT04", "Request exception",
                    Collections.singletonList("The category cannot be deleted, it has assigned users"));
            throw new BadRequestException(new ErrorResponse(errors));
        }
        category.setActive(false);
        categoryRepository.save(category);
        if (category.getParent() == null) {
            this.deleteCategoryParent(category);
        }
        return category;
    }

    /*
     *Eliminacion logica de una categoria padre
     * */
    public List<Category> deleteCategoryParent(Category category) {
        List<Category> categories = categoryRepository.findCategoryByParent(category);
        if (!categories.isEmpty()) {
            for (Category cat : categories) {
                cat.setActive(false);
                categoryRepository.save(cat);
            }
        }
        return categories;
    }

    /*
     *Se verifica si la categoria se encuentra en uso con alguna relacion
     * true = se esta usando
     * false = no se esta usando
     * */
    public VerifyUsingResponse verifyUsingCategory(Long categoryId) {
        Optional<Category> category = categoryRepository.verifyUsingCategory(categoryId);
        VerifyUsingResponse verifyUsingResponse = new VerifyUsingResponse();
        if (!category.isEmpty()) {
            verifyUsingResponse.setMessage("Category in use");
            if (category.get().getParent() == null) {
                List<Category> categories = categoryRepository.findCategoryByParent(category.get());
                for (Category cat : categories) {
                    Optional<Category> verifyCategory = categoryRepository.verifyUsingCategory(cat.getId());
                    if (!verifyCategory.isEmpty()) {
                        verifyUsingResponse.setMessage("The Subcategory " + verifyCategory.get().getName() + " of this category is currently in use");
                    }
                }
            }
            verifyUsingResponse.setUsed(true);
        } else {
            verifyUsingResponse.setMessage("Category not in use");
            verifyUsingResponse.setUsed(false);
        }
        return verifyUsingResponse;
    }
}
