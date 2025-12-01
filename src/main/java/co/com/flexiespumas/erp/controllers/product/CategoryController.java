package co.com.flexiespumas.erp.controllers.product;

import co.com.flexiespumas.erp.entities.product.Category;
import co.com.flexiespumas.erp.request.utils.ParentRequest;
import co.com.flexiespumas.erp.responses.users.ModuleResponse;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.responses.utils.VerifyUsingResponse;
import co.com.flexiespumas.erp.services.inventory.CategoryService;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    CategoryService categoryService;

    // Metodos GET

    /**
     * Find all categories default response.
     *
     * @return category and subcategory list
     */
    /* Metodo utilizado para listar todas las categorias y subcategorias */
    @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<ModuleResponse>> findAllCategories() {
        return new DefaultResponse<>(categoryService.findAllCategoriesAndSubcategorties());
    }

    /**
     * Find all parent categories default response.
     *
     * @return parent category list
     */
    /* Metodo utilizado para listar todas las categorias principales */
    @GetMapping(path = "/parents", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<Category>> findAllParentCategories() {
        return new DefaultResponse<>(categoryService.findAllParentCategories());
    }

    /**
     * Find category by id default response.
     *
     * @param categoryId the category id
     * @return category detail
     */
    /*
     * Metodo utilizado para obtener el detalle de una categoria por medio de su Id
     */
    @GetMapping(path = "/{categoryId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Category> findCategoryById(@PathVariable Long categoryId) {
        return new DefaultResponse<>(categoryService.findCategoryById(categoryId));
    }

    /**
     * Verify using category default response.
     *
     * @param categoryId the category id
     * @return status
     */
    /* Metodo para verificar si el category se encuentra en uso */
    @GetMapping(path = "/{categoryId}/verify", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<VerifyUsingResponse> verifyUsingCategory(@PathVariable Long categoryId) {
        return new DefaultResponse<>(categoryService.verifyUsingCategory(categoryId));
    }

    /**
     * Find category by name default response.
     *
     * @param name the category name
     * @return category detail
     */
    /* Metodo utilizado para obtener una categoria por medio de su nombre */
    // @GetMapping(path = "/getByName")
    // public DefaultResponse findCategoryById(@RequestParam String name) {
    // return new DefaultResponse(categoryService.findCategoryByName(name));
    // }

    // Metodos POST

    /**
     * Create category default response.
     *
     * @param parentRequest the category info request
     * @return category created
     */
    /* Metodo para registrar un nuevo category */
    @PostMapping(path = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Category> createCategory(@Valid @RequestBody ParentRequest parentRequest) {
        return new DefaultResponse<>(categoryService.createCategory(parentRequest));
    }

    // Metodos PUT

    /**
     * Update category default response.
     *
     * @param updateParentRequest the update category request
     * @param categoryId          the category id
     * @return category updated
     */
    /* Metodo para actualizar un category existente por su Id */
    @PutMapping(path = "/{categoryId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Category> updateCategory(@Valid @RequestBody ParentRequest updateParentRequest,
            @PathVariable Long categoryId) {
        return new DefaultResponse<>(categoryService.updateCategory(updateParentRequest, categoryId));
    }

    // Metodos DELETE

    /**
     * Delete category by id default response.
     *
     * @param categoryId the category id
     * @return the category deleted
     */
    /* Metodo para eliminar un category existente por medio de su Id */
    @DeleteMapping(path = "/{categoryId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Category> deleteCategoryById(@PathVariable Long categoryId) {
        return new DefaultResponse<>(categoryService.deleteCategoryById(categoryId));
    }
}
