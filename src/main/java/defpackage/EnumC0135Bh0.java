package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Bh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0135Bh0 {
    R("call", "call lagane wala kaam", Collections.singletonList("make_call")),
    S("message", "message bhejne wala kaam", AbstractC6820pM.i("whatsapp_send_message", "send_sms")),
    T("read_messages", "message padhne wala kaam", Collections.singletonList("read_notifications")),
    U("song", "gaana chalane wala kaam", AbstractC6820pM.i("play_song", "youtube_search_and_play")),
    V("youtube", "YouTube chalane wala kaam", AbstractC6820pM.i("youtube_search_and_play", "open_app")),
    W("video", "video chalane wala kaam", Collections.singletonList("youtube_search_and_play")),
    X("open_app", "app kholne wala kaam", AbstractC6820pM.i("open_app", "open_app_by_name")),
    Y("camera", "camera aur photo wala kaam", AbstractC6820pM.i("look_through_camera", "take_photo")),
    Z("alarm", "alarm lagane wala kaam", AbstractC6820pM.i("set_alarm", "add_reminder")),
    a0("lock", "phone lock ya unlock karne wala kaam", AbstractC6820pM.i("lock_device", "unlock_phone")),
    b0("screen", "screen dekhne wala kaam", AbstractC6820pM.i("read_screen_text", "start_screen_share")),
    c0("setting", "phone ki setting badalne wala kaam", Collections.singletonList("settings_toggle")),
    d0("install", "app download karne wala kaam", Collections.singletonList("install_app"));

    public final String O;
    public final String P;
    public final List Q;

    EnumC0135Bh0(String str, String str2, List list) {
        this.O = str;
        this.P = str2;
        this.Q = list;
    }
}
