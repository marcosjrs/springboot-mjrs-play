package com.mjrs.play.persistence.mapper;

import com.mjrs.play.domain.Gender;
import org.mapstruct.Named;

public class GenderMapper {

    @Named("stringToGender")
    public static Gender stringToGender(String genderName) {
        if (genderName == null)
            return null;

        return switch (genderName.toUpperCase()) {
            case "ACCION" -> Gender.ACTION;
            case "COMEDIA" -> Gender.COMEDY;
            case "DRAMA" -> Gender.DRAMA;
            case "ANIMADA" -> Gender.ANIMATED;
            case "TERROR" -> Gender.HORROR;
            case "CIENCIA_FICCION" -> Gender.SCI_FI;
            default -> null;
        };
    }

    @Named("genderToString")
    public static String genderToString(Gender genderEnum) {
        if (genderEnum == null)
            return null;

        return switch (genderEnum) {
            case ACTION -> "ACCION";
            case COMEDY -> "COMEDIA";
            case DRAMA -> "DRAMA";
            case ANIMATED -> "ANIMADA";
            case HORROR -> "TERROR";
            case SCI_FI -> "CIENCIA_FICCION";
        };
    }
}