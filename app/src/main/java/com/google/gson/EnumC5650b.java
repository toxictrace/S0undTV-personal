package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;

public enum EnumC5650b implements InterfaceC5651c {
    IDENTITY {
        @Override
        public String mo28138b(Field field) {
            return field.getName();
        }
    },
    UPPER_CAMEL_CASE {
        @Override
        public String mo28138b(Field field) {
            return m28137i(field.getName());
        }
    },
    UPPER_CAMEL_CASE_WITH_SPACES {
        @Override
        public String mo28138b(Field field) {
            return m28137i(m28136f(field.getName(), ' '));
        }
    },
    UPPER_CASE_WITH_UNDERSCORES {
        @Override
        public String mo28138b(Field field) {
            return m28136f(field.getName(), '_').toUpperCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_UNDERSCORES {
        @Override
        public String mo28138b(Field field) {
            return m28136f(field.getName(), '_').toLowerCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_DASHES {
        @Override
        public String mo28138b(Field field) {
            return m28136f(field.getName(), '-').toLowerCase(Locale.ENGLISH);
        }
    },
    LOWER_CASE_WITH_DOTS {
        @Override
        public String mo28138b(Field field) {
            return m28136f(field.getName(), '.').toLowerCase(Locale.ENGLISH);
        }
    };

    public static final EnumC5650b f24505n = IDENTITY;
    public static final EnumC5650b f24506o = UPPER_CAMEL_CASE;
    public static final EnumC5650b f24507p = UPPER_CAMEL_CASE_WITH_SPACES;
    public static final EnumC5650b f24508q = UPPER_CASE_WITH_UNDERSCORES;
    public static final EnumC5650b f24509r = LOWER_CASE_WITH_UNDERSCORES;
    public static final EnumC5650b f24510s = LOWER_CASE_WITH_DASHES;
    public static final EnumC5650b f24511t = LOWER_CASE_WITH_DOTS;

    static String m28136f(String str, char separator) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isUpperCase(ch) && result.length() != 0) {
                result.append(separator);
            }
            result.append(ch);
        }
        return result.toString();
    }

    static String m28137i(String str) {
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isLetter(ch)) {
                if (Character.isUpperCase(ch)) {
                    return str;
                }
                char upper = Character.toUpperCase(ch);
                if (i == 0) {
                    return upper + str.substring(1);
                }
                return str.substring(0, i) + upper + str.substring(i + 1);
            }
        }
        return str;
    }
}
