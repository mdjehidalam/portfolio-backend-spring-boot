package com.portfolio.portfolio.advices;

import org.springframework.http.HttpStatus;

import static org.springframework.http.HttpStatus.PAYLOAD_TOO_LARGE;

public enum Code {

    // Success responses
    SUCCESS("PF_2000", HttpStatus.OK, "Request completed successfully"),
    USER_FETCHED("PF_2001", HttpStatus.OK, "User fetched successfully"),
    USER_CREATED("PF_2002", HttpStatus.CREATED, "User created successfully"),
    USER_UPDATED("PF_2003", HttpStatus.OK, "User updated successfully"),
    USER_DELETED("PF_2004", HttpStatus.OK, "User deleted successfully"),
    USER_ALREADY_EXISTS("PF_2005", HttpStatus.OK, "User Already Exists"),
    // Cloudinary Media Operations

    MEDIA_UPLOADED(
            "PF_2010",
            HttpStatus.CREATED,
            "Media uploaded successfully"
    ),

    MEDIA_FETCHED(
            "PF_2011",
            HttpStatus.OK,
            "Media fetched successfully"
    ),

    ALL_MEDIA_FETCHED(
            "PF_2012",
            HttpStatus.OK,
            "All media fetched successfully"
    ),

    MEDIA_DELETED(
            "PF_2013",
            HttpStatus.OK,
            "Media deleted successfully"
    ),

    MEDIA_NOT_FOUND(
            "PF_2014",
            HttpStatus.NOT_FOUND,
            "Media not found"
    ),

    MEDIA_UPLOAD_FAILED(
            "PF_2015",
            HttpStatus.INTERNAL_SERVER_ERROR,
            "Media upload failed"
    ),

    MEDIA_DELETE_FAILED(
            "PF_2016",
            HttpStatus.INTERNAL_SERVER_ERROR,
            "Media deletion failed"
    ),

    INVALID_MEDIA_FILE(
            "PF_2017",
            HttpStatus.BAD_REQUEST,
            "Invalid media file"
    ),

    MEDIA_SIZE_EXCEEDED(
            "PF_2018",
            PAYLOAD_TOO_LARGE,
            "Media file size exceeded"
    ),

    UNSUPPORTED_MEDIA_TYPE(
            "PF_2019",
            HttpStatus.UNSUPPORTED_MEDIA_TYPE,
            "Unsupported media type"
    ),


    //skill
    SKILL_CREATED(
            "PF_2030",
            HttpStatus.CREATED,
            "Skill created successfully"
    ),

    SKILL_UPDATED(
            "PF_2031",
            HttpStatus.OK,
            "Skill updated successfully"
    ),

    SKILL_DELETED(
            "PF_2032",
            HttpStatus.OK,
            "Skill deleted successfully"
    ),

    SKILL_FETCHED(
            "PF_2033",
            HttpStatus.OK,
            "Skill fetched successfully"
    ),

    SKILLS_FETCHED(
            "PF_2034",
            HttpStatus.OK,
            "Skills fetched successfully"
    ),

    SKILL_NOT_FOUND(
            "PF_2035",
            HttpStatus.NOT_FOUND,
            "Skill not found"
    ),

    SKILL_ALREADY_EXISTS(
            "PF_2036",
            HttpStatus.CONFLICT,
            "Skill already exists"
    ),
    //skill category
    SKILL_CATEGORY_CREATED(
            "PF_2020",
            HttpStatus.CREATED,
            "Skill category created successfully"
    ),

    SKILL_CATEGORY_UPDATED(
            "PF_2021",
            HttpStatus.OK,
            "Skill category updated successfully"
    ),

    SKILL_CATEGORY_DELETED(
            "PF_2022",
            HttpStatus.OK,
            "Skill category deleted successfully"
    ),

    SKILL_CATEGORY_FETCHED(
            "PF_2023",
            HttpStatus.OK,
            "Skill category fetched successfully"
    ),

    SKILL_CATEGORIES_FETCHED(
            "PF_2024",
            HttpStatus.OK,
            "Skill categories fetched successfully"
    ),

    SKILL_CATEGORY_NOT_FOUND(
            "PF_2025",
            HttpStatus.NOT_FOUND,
            "Skill category not found"
    ),

    SKILL_CATEGORY_ALREADY_EXISTS(
            "PF_2026",
            HttpStatus.CONFLICT,
            "Skill category already exists"
    ),
    SKILLS_BY_CATEGORY_FETCHED(
            "PF_2037",
            HttpStatus.OK,
            "Skills by category fetched successfully"
    ),

    SKILL_CATEGORY_NAME_REQUIRED(
            "PF_2038",
            HttpStatus.BAD_REQUEST,
            "Skill category name is required"
    ),

    SKILL_NAME_REQUIRED(
            "PF_2039",
            HttpStatus.BAD_REQUEST,
            "Skill name is required"
    ),

    //PROJECTS
    PROJECT_FETCHED(
            "PF_2040",
            HttpStatus.OK,
            "Projects fetched successfully"
    ),

    PROJECT_CREATED(
            "PF_2041",
            HttpStatus.CREATED,
            "Project created successfully"
    ),

    PROJECT_UPDATED(
            "PF_2042",
            HttpStatus.OK,
            "Project updated successfully"
    ),

    PROJECT_DELETED(
            "PF_2043",
            HttpStatus.OK,
            "Project deleted successfully"
    ),

    PROJECT_NOT_FOUND(
            "PF_2044",
            HttpStatus.NOT_FOUND,
            "Project not found"
    ),

    PROJECT_ALREADY_EXISTS(
            "PF_2045",
            HttpStatus.CONFLICT,
            "Project already exists"
    ),
    PROJECT_INVALID_DETAILS(
            "PF_2054",
            HttpStatus.NOT_ACCEPTABLE,
            "Project invalid details"
    ),

    /// Education ///////
    EDUCATION_CREATED(
            "PF_2050",
            HttpStatus.CREATED,
            "Education created successfully"
    ),

    EDUCATION_FETCHED(
            "PF_2051",
            HttpStatus.OK,
            "Education fetched successfully"
    ),

    EDUCATION_LIST_FETCHED(
            "PF_2052",
            HttpStatus.OK,
            "Education list fetched successfully"
    ),

    EDUCATION_UPDATED(
            "PF_2053",
            HttpStatus.OK,
            "Education updated successfully"
    ),

    EDUCATION_DELETED(
            "PF_2054",
            HttpStatus.OK,
            "Education deleted successfully"
    ),

    EDUCATION_ALREADY_EXISTS(
            "PF_2055",
            HttpStatus.CONFLICT,
            "Education already exists"
    ),

    EDUCATION_NOT_FOUND(
            "PF_2056",
            HttpStatus.NOT_FOUND,
            "Education not found"
    ),

    EDUCATION_INVALID_DETAILS(
            "PF_2057",
            HttpStatus.BAD_REQUEST,
            "Invalid education details"
    ),
    /// social media
    SOCIAL_MEDIA_INVALID_DETAILS(
            "PF_2057",
            HttpStatus.BAD_REQUEST,
            "Invalid social media profile details"
    ),

    SOCIAL_MEDIA_NOT_FOUND(
            "PF_2058",
            HttpStatus.NOT_FOUND,
            "Social media profile not found"
    ),

    SOCIAL_MEDIA_ALREADY_EXISTS(
            "PF_2059",
            HttpStatus.CONFLICT,
            "Social media profile already exists"
    ),

    SOCIAL_MEDIA_CREATED(
            "PF_2060",
            HttpStatus.CREATED,
            "Social media profile created successfully"
    ),

    SOCIAL_MEDIA_UPDATED(
            "PF_2061",
            HttpStatus.OK,
            "Social media profile updated successfully"
    ),

    SOCIAL_MEDIA_DELETED(
            "PF_2062",
            HttpStatus.OK,
            "Social media profile deleted successfully"
    ),

    SOCIAL_MEDIA_FETCHED(
            "PF_2063",
            HttpStatus.OK,
            "Social media profiles fetched successfully"
    ),

    SOCIAL_MEDIA_FETCHED_BY_ID(
            "PF_2064",
            HttpStatus.OK,
            "Social media profile fetched successfully"
    ),


    // Client errors
    BAD_REQUEST("PF_4000", HttpStatus.BAD_REQUEST, "Invalid request"),
    UNAUTHORIZED("PF_4001", HttpStatus.UNAUTHORIZED, "Authentication required"),
    FORBIDDEN("PF_4003", HttpStatus.FORBIDDEN, "Access denied"),
    NOT_FOUND("PF_4004", HttpStatus.NOT_FOUND, "Resource not found"),
    ALREADY_EXISTS("PF_4009", HttpStatus.CONFLICT, "Resource already exists"),

    // Server errors
    INTERNAL_SERVER_ERROR(
            "PF_5000",
            HttpStatus.INTERNAL_SERVER_ERROR,
            "Something went wrong"
    );

    private final String code;
    private final HttpStatus status;
    private final String message;

    Code(String code, HttpStatus status, String message) {
        this.code = code;
        this.status = status;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}