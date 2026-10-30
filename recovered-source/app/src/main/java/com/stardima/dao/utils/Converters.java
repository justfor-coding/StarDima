package com.stardima.dao.utils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.stardima.models.category;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Converters {
    private static final Gson gson = new Gson();

    public static String fromCategoryList(List<category> categories) {
        if (categories == null) {
            return null;
        }
        return gson.toJson(categories);
    }

    public static List<category> toCategoryList(String json) {
        if (json == null) {
            return Collections.emptyList();
        }
        return (List) gson.fromJson(json, new TypeToken<List<category>>() { // from class: com.stardima.dao.utils.Converters.1
        }.getType());
    }
}
