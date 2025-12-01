package co.com.flexiespumas.erp.services.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.com.flexiespumas.erp.enums.exceptions.ExceptionCodeEnum;
import co.com.flexiespumas.erp.enums.utils.ServAttributes;
import co.com.flexiespumas.erp.exceptions.BadRequestException;
import co.com.flexiespumas.erp.exceptions.ForbiddenException;
import co.com.flexiespumas.erp.exceptions.InternalServerException;
import co.com.flexiespumas.erp.exceptions.NotFoundException;
import co.com.flexiespumas.erp.exceptions.UnauthorizedException;
import co.com.flexiespumas.erp.responses.utils.ErrorDetailResponse;
import co.com.flexiespumas.erp.responses.utils.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import java.util.*;

@Service
@Slf4j
public class ExternalServiceRequest {

    private static final String FIELD = "field";
    private static final String CODE = "code";
    private static final String DESCRIPTION = "description";

    public <T> T getRestClient(String serviceUrl, String authorization, ExceptionCodeEnum exceptionCodeEnum,
                               ParameterizedTypeReference<T> responseType) {
        try {
            RestClient restClient = RestClient.create();
            return restClient.get()
                    .uri(serviceUrl)
                    .accept(MediaType.APPLICATION_JSON)
                    .header(ServAttributes.AUTHORIZATION.getValue(), authorization)
                    .retrieve()
                    .body(responseType);
        } catch (HttpClientErrorException e) {
            this.handleHttpClientErrorException(e, exceptionCodeEnum);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            throw new InternalServerException(exceptionCodeEnum);
        }
    }

    public <T> T postRestClient(String serviceUrl, Object body, String authorization, ExceptionCodeEnum exceptionCodeEnum,
                                ParameterizedTypeReference<T> responseType) {
        try {
            RestClient restClient = RestClient.create();
            return restClient.post()
                    .uri(serviceUrl)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .accept(MediaType.APPLICATION_JSON)
                    .header(ServAttributes.AUTHORIZATION.getValue(), authorization)
                    .retrieve()
                    .body(responseType);
        } catch (HttpClientErrorException e) {
            this.handleHttpClientErrorException(e, exceptionCodeEnum);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            throw new InternalServerException(exceptionCodeEnum);
        }
    }

    public Object postEndPointIntegration(String serviceUrl, Object body, Map<String, String> headers) {
        Object object = null;

        try {
            RestClient restClient = RestClient.create();
            object = restClient.post()
                    .uri(serviceUrl)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .accept(MediaType.APPLICATION_JSON)
                    .headers(httpHeaders -> {
                        headers.forEach((k, v) -> {
                            httpHeaders.set(k, (v == null) ? "" : v);
                        });
                    })
                    .retrieve()
                    .body(Map.class);
        } catch (HttpClientErrorException e) {
            if (e.getStatusCode().value() == HttpStatus.NOT_FOUND.value()) {
                object = this.fillErrorIntegration(e.getStatusCode().value(), "", e);
            
            } else if (e.getStatusCode().value() == HttpStatus.BAD_REQUEST.value()) {
                return e.getResponseBodyAs(Object.class);
            }else {
                object = this.fillErrorIntegration(e.getStatusCode().value(), e.getResponseBodyAsString(), null);
            }
        } catch (HttpServerErrorException e) {
            object = this.fillErrorIntegration(e.getStatusCode().value(), e.getResponseBodyAsString(), null);
        } catch (ResourceAccessException e) {
            object = this.fillErrorIntegration(HttpStatus.INTERNAL_SERVER_ERROR.value(), "", e);
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
            throw new InternalServerException(ExceptionCodeEnum.N01GNRC02);
        }
        return object;
    }

    /**
     * Método para realizar una petición POST con Content-Type application/vnd.api+json
     * y autenticación básica (Basic Auth) en el header.
     * 
     * @param serviceUrl URL del servicio externo
     * @param body Cuerpo de la petición
     * @param username Usuario para autenticación básica
     * @param password Contraseña para autenticación básica
     * @param headers Headers adicionales (puede ser null o vacío)
     * @return Respuesta del servicio como Object (Map)
     */
    public Object postEndPointIntegrationWithBasicAuth(
        String serviceUrl, 
        Object body, 
        Map<String, String> headers) {

        Object object = null;
        try {
            RestClient restClient = RestClient.create();
            object = restClient.post()
                    .uri(serviceUrl)
                    .contentType(MediaType.valueOf("application/vnd.api+json"))
                    .headers(httpHeaders -> {

                        // Agregar headers adicionales si existen
                        if (headers != null) {
                            headers.forEach((k, v) -> {
                                httpHeaders.set(k, (v == null) ? "" : v);
                            });
                        }
                    })
                    .retrieve()
                    .body(Map.class);
        } catch (HttpClientErrorException e) {

            log.info("Error de httpClientErrorException");
            log.info(e.toString());

            if (e.getStatusCode().value() == HttpStatus.NOT_FOUND.value()) {
                object = this.fillErrorIntegration(e.getStatusCode().value(), "", e);
            } else {
                object = this.fillErrorIntegration(e.getStatusCode().value(), e.getResponseBodyAsString(), null);
            }
        } catch (HttpServerErrorException e) {
            
            log.info("Error de HttpServerErrorException");
            log.info(e.toString());

            object = this.fillErrorIntegration(e.getStatusCode().value(), e.getResponseBodyAsString(), null);
        } catch (ResourceAccessException e) {

            log.info("Error de resourceAccesException");
            log.info(e.toString());

            object = this.fillErrorIntegration(HttpStatus.INTERNAL_SERVER_ERROR.value(), "", e);
        } catch (Exception e) {

            log.info("Error de Exception");
            log.info(e.toString());

            throw new InternalServerException(ExceptionCodeEnum.N01GNRC02);
        }
        return object;
    }

    private Map<String, Object> fillErrorIntegration(int status, String responseBody, Exception exception) {
        try {

            System.out.println("Llenar errores " + responseBody);
            
            Map<String, Object> response = new HashMap<>();

            response.put("status", status);

            if (exception != null) {

                response.put("errors", exception.getMessage());
                return response;

            } else {

                ObjectMapper objectMapper = new ObjectMapper();
                JsonNode jsonNode = objectMapper.readTree(responseBody);
                String errors = jsonNode.get("errors").toString().replace("\"", "").replace("\\", "");
                response.put("errors", errors);
                return response;

            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new BadRequestException(ExceptionCodeEnum.N01GNRC02);
        }
    }

    public <T> T putRestClient(String serviceUrl, Object body, String authorization, ExceptionCodeEnum exceptionCodeEnum,
                               ParameterizedTypeReference<T> responseType) {
        try {
            RestClient restClient = RestClient.create();
            return restClient.put()
                    .uri(serviceUrl)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .accept(MediaType.APPLICATION_JSON)
                    .header(ServAttributes.AUTHORIZATION.getValue(), authorization)
                    .retrieve()
                    .body(responseType);
        } catch (HttpClientErrorException e) {
            this.handleHttpClientErrorException(e, exceptionCodeEnum);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            throw new InternalServerException(exceptionCodeEnum);
        }
    }

    public <T> T patchRestClient(String serviceUrl, Object body, String authorization, ExceptionCodeEnum exceptionCodeEnum,
                                 ParameterizedTypeReference<T> responseType) {
        try {
            RestClient restClient = RestClient.create();
            return restClient.patch()
                    .uri(serviceUrl)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .accept(MediaType.APPLICATION_JSON)
                    .header(ServAttributes.AUTHORIZATION.getValue(), authorization)
                    .retrieve()
                    .body(responseType);
        } catch (HttpClientErrorException e) {
            this.handleHttpClientErrorException(e, exceptionCodeEnum);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            throw new InternalServerException(exceptionCodeEnum);
        }
    }

    private void handleHttpClientErrorException(HttpClientErrorException e, ExceptionCodeEnum exceptionCodeEnum) {
        switch (e.getStatusCode()) {
            case HttpStatus.BAD_REQUEST:
                throw new BadRequestException(this.fillErrorResponse(e.getResponseBodyAsString(), exceptionCodeEnum));
            case HttpStatus.UNAUTHORIZED:
                throw new UnauthorizedException(this.fillErrorResponse(e.getResponseBodyAsString(), exceptionCodeEnum));
            case HttpStatus.FORBIDDEN:
                throw new ForbiddenException(this.fillErrorResponse(e.getResponseBodyAsString(), exceptionCodeEnum));
            case HttpStatus.NOT_FOUND:
                throw new NotFoundException(this.fillErrorResponse(e.getResponseBodyAsString(), exceptionCodeEnum));
            default:
                throw new InternalServerException(this.fillErrorResponse(e.getResponseBodyAsString(), exceptionCodeEnum));
        }
    }

    private ErrorResponse fillErrorResponse(String responseBody, ExceptionCodeEnum exceptionCodeEnum) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonNode = objectMapper.readTree(responseBody);
            String code;
            String description;
            JsonNode errors = jsonNode.get("errors");
            log.error("Error response: {}", exceptionCodeEnum);
            log.error(objectMapper.writeValueAsString(jsonNode));
            List<String> fields = new ArrayList<>();
            if (errors != null) {
                if (errors.get(0) != null) {
                    code = errors.get(0).get(CODE).toString().replace("\"", "").replace("\\", "");
                    description = errors.get(0).get(DESCRIPTION).toString().replace("\"", "").replace("\\", "");
                } else {
                    code = errors.get(CODE).toString().replace("\"", "").replace("\\", "");
                    description = errors.get(DESCRIPTION).toString().replace("\"", "").replace("\\", "");
                }
                Iterator<JsonNode> elements = errors.elements();
                while (elements.hasNext()) {
                    JsonNode field = elements.next();
                    if (field.get(FIELD) != null) {
                        fields.add(field.get(FIELD).toString().replace("\"", ""));
                    } else if (field.get(0) != null) {
                        fields.add(field.get(0).toString().replace("\"", ""));
                    }
                }
            } else {
                code = jsonNode.get(CODE).toString().replace("\"", "").replace("\\", "");
                description = jsonNode.get(DESCRIPTION).toString().replace("\"", "").replace("\\", "");
                fields.add(jsonNode.get(FIELD).toString().replace("\"", "").replace("\\", ""));
            }
            ErrorDetailResponse errorDetailResponse = new ErrorDetailResponse(code, description);
            errorDetailResponse.setFields(fields);
            ErrorResponse errorResponse = new ErrorResponse();
            errorResponse.setErrors(errorDetailResponse);
            return errorResponse;
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new BadRequestException(exceptionCodeEnum);
        }
    }
}