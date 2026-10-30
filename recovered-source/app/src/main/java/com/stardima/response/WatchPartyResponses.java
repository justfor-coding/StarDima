package com.stardima.response;

import com.google.gson.annotations.SerializedName;
import com.stardima.models.User;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes3.dex */
public class WatchPartyResponses {

    public static class BaseResponse {

        @SerializedName("message")
        public String message;

        @SerializedName("success")
        public boolean success;
    }

    public static class JoinResponse {

        @SerializedName("data")
        public CreateResponse.RoomData data;

        @SerializedName("success")
        public boolean success;
    }

    public static class RoomsListResponse {

        @SerializedName("data")
        public List<CreateResponse.RoomData> data;

        @SerializedName("success")
        public boolean success;
    }

    public static class UserSearchResponse {

        @SerializedName("users")
        public List<User> users;
    }

    public static class CreateResponse {

        @SerializedName("data")
        public RoomData data;

        @SerializedName("success")
        public boolean success;

        public String toString() {
            return "CreateResponse{success=" + this.success + ", data=" + this.data + AbstractJsonLexerKt.END_OBJ;
        }

        public static class RoomData {

            @SerializedName("episode_id")
            public int episodeId;

            @SerializedName("firebase_node")
            public String firebaseNode;

            @SerializedName("host")
            public Host host;

            @SerializedName("partyid")
            public int partyid;

            @SerializedName("room_code")
            public String roomCode;

            @SerializedName("video_cover")
            public String videoCover;

            @SerializedName("video_id")
            public int videoId;

            @SerializedName("video_subtitle")
            public String videoSubtitle;

            @SerializedName("video_title")
            public String videoTitle;

            @SerializedName("video_url")
            public String videoUrl;

            public static class Host {

                @SerializedName("avatar")
                public String avatar;

                @SerializedName("id")
                public int id;

                @SerializedName("name")
                public String name;
            }

            public String toString() {
                return "RoomData{partyid=" + this.partyid + ", roomCode='" + this.roomCode + "', firebaseNode='" + this.firebaseNode + "', videoUrl='" + this.videoUrl + "', videoTitle='" + this.videoTitle + "', videoSubtitle='" + this.videoSubtitle + "', videoCover='" + this.videoCover + "', videoId=" + this.videoId + ", episodeId=" + this.episodeId + AbstractJsonLexerKt.END_OBJ;
            }
        }
    }
}
