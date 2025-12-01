package co.com.flexiespumas.erp.controllers.user;

import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.request.user.UserRequest;
import co.com.flexiespumas.erp.responses.users.UserResponse;
import co.com.flexiespumas.erp.responses.utils.DefaultResponse;
import co.com.flexiespumas.erp.services.user.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

/**
 * The type User controller.
 */
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Metodos GET

    /*
     * Método utilizado para realizar la búsqueda del listado de usuarios activos
     * sin paginación
     */
    @GetMapping(path = "/", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<List<Users>> findAllUsers(@RequestParam(required = false) String email) {
        return new DefaultResponse<>(userService.findAllUsers());
    }

    /**
     * Find user by id default response.
     *
     * @param userId the user id
     * @return user detail
     */
    /*
     * Metodo utilizado para buscar la informacion detallada de un usuario mediante
     * su id
     */
    @GetMapping(path = "/{userId}", produces = { MediaType.APPLICATION_JSON_VALUE
    })
    public DefaultResponse<Users> findUserById(@PathVariable Long userId) {
        return new DefaultResponse<>(userService.findUserById(userId));
    }

    /**
     * Find user by email default response.
     *
     * @param email the email
     * @return user
     */
    /* Metodo utilizado para realizar la busqueda de un usuario mediante su email */
    @GetMapping(path = "/email/{email}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse<Users> findUserByEmail(@PathVariable String email) {
        return new DefaultResponse<>(userService.findUserByEmail(email));
    }

    /**
     * Find all users with pagination default response.
     *
     * @param ust the user status id
     * @param usn the name user
     * @param rid the role id
     * @param sz  the page size
     * @param pg  the page from
     * @param clm the column name for order
     * @param dir the order direction(ASC or DESC)
     * @return the user list with pagination
     */
    /*
     * Metodo utilizado para realizar la busqueda del listado de usuarios activos
     * con la respectiva paginacion
     */
    // @GetMapping(path = "", produces = { MediaType.APPLICATION_JSON_VALUE })
    // public DefaultResponse findAllUsersWithPagination(@RequestParam(required =
    // false) List<Long> ust,
    // @RequestParam(required = false) String usn,
    // @RequestParam(required = false) List<Long> rid,
    // @RequestParam int sz,
    // @RequestParam int pg,
    // @RequestParam(required = false) String clm,
    // @RequestParam(required = false) String dir) {
    // return new
    // DefaultResponse(userService.findAllActiveUserDetailsWithPagination(ust, usn,
    // rid, sz, pg, clm, dir));
    // }

    // Metodos POST

    /**
     * Create user default response.
     *
     * @param userRequest the user request
     * @return user created
     */
    /* Metodo utilizado para la creacion de un nuevo usuario */
    @PostMapping(value = "", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    private DefaultResponse<Users> createUser(@Valid @RequestBody UserRequest userRequest,
            HttpServletRequest tokenRequest) {
        return new DefaultResponse<>(userService.createUser(userRequest, tokenRequest));
    }

    // Metodos PUT

    /**
     * Update user default response.
     *
     * @param userRequest  the user request
     * @param userId       the user id
     * @param tokenRequest the token request
     * @return the user updated
     */
    /* Metodo utilizado para la actualizacion de un usuario existente */
    @PutMapping(value = "/{userId}", consumes = { MediaType.APPLICATION_JSON_VALUE }, produces = {
            MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse updateUser(@Valid @RequestBody UserRequest userRequest, @PathVariable Long userId,
            HttpServletRequest tokenRequest) {
        return new DefaultResponse(userService.updateUser(userRequest, userId, tokenRequest));
    }

    // Metodos DELETE

    /**
     * Delete user by id default response.
     *
     * @param userId       the user id
     * @param tokenRequest the token request
     * @return the user deleted
     */
    /* Metodo utilizado para eliminar un usuario existente mediante su Id */
    @DeleteMapping(path = "/{userId}", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse deleteUserById(@PathVariable Long userId, HttpServletRequest tokenRequest) {
        return new DefaultResponse(userService.deleteUserById(userId, tokenRequest));
    }

    // Metodos PATCH

    /**
     * Update status product default response.
     *
     * @param userId       the user id
     * @param tokenRequest the token request
     * @return the user updated
     */
    /* Metodo utilizado para realizar la actualizacion del status del usuario */
    @PatchMapping(path = "/{userId}/status", produces = { MediaType.APPLICATION_JSON_VALUE })
    public DefaultResponse updateStatusProduct(@PathVariable Long userId, HttpServletRequest tokenRequest) {
        return new DefaultResponse(userService.updateStatusUser(userId, tokenRequest));
    }

}
