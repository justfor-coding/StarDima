package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import com.stardima.models.QuestItem;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class QuestListResponse {

    @SerializedName("quests")
    public List<QuestItem> quests;
}
