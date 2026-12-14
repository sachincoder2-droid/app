package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: kH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5460kH {
    public static final HashMap a;
    public static final Set b;
    public static final Set c;
    public static final List d;
    public static final HashMap e;

    static {
        HashMap map = new HashMap();
        EnumC5192jH enumC5192jH = EnumC5192jH.O;
        a(map, enumC5192jH, "open_app", "open_app_by_name", "open_url", "open_website", "open_setting", "open_settings", "open_wifi_settings", "open_bluetooth_settings", "open_hotspot_settings", "open_recents", "open_file", "open_document", "web_open", "show_on_map", "navigate_to", "huntercode_open", "open_whiteboard", "youtube_open", "termux_open_session");
        EnumC5192jH enumC5192jH2 = EnumC5192jH.P;
        a(map, enumC5192jH2, "scroll_screen", "scroll_to", "swipe_screen", "go_back", "go_home", "wait_for_screen_text", "web_close");
        EnumC5192jH enumC5192jH3 = EnumC5192jH.Q;
        a(map, enumC5192jH3, "whatsapp_send_message", "whatsapp_send_to_number", "whatsapp_send_file", "whatsapp_send_voice_note", "reply_to_voice_note", "send_sms", "send_email", "telegram_send_message", "telegram_send_file", "send_file_to_pc", "send_report", "send_screenshot", "send_webhook", "send_lead_message", "share_text", "share_file", "share_photo_with_everyone_in_it", "whatsapp_delete_message", "play_message");
        EnumC5192jH enumC5192jH4 = EnumC5192jH.R;
        a(map, enumC5192jH4, "post_story", "post_to_social", "post_photo_to_social", "publish_content", "schedule_post", "instagram", "facebook", "set_daily_story", "publish_to_github");
        EnumC5192jH enumC5192jH5 = EnumC5192jH.S;
        a(map, enumC5192jH5, "play_song", "play_favorite_song", "spotify_play", "youtube_search_and_play", "youtube", "youtube_next", "youtube_previous", "youtube_pause_resume", "media_play_pause", "media_next", "media_previous", "media_stop", "instagram_reels", "start_commentary", "stop_commentary");
        EnumC5192jH enumC5192jH6 = EnumC5192jH.T;
        a(map, enumC5192jH6, "make_call", "whatsapp_call", "answer_call", "end_call", "reject_call", "call_speaker", "call_my_pc", "duet_call_pc", "end_pc_call");
        EnumC5192jH enumC5192jH7 = EnumC5192jH.U;
        a(map, enumC5192jH7, "set_torch", "set_volume", "adjust_volume", "set_brightness", "set_auto_brightness", "set_ringer_mode", "settings_toggle", "set_wallpaper", "set_driving_mode", "set_touch_guard", "set_listen_mode", "set_message_alerts", "maya_settings", "mute_mic", "set_whatsapp_autoreply", "set_music_preferences", "start_screen_share", "stop_screen_share", "disable_battery_optimization", "set_country_code", "set_call_sim", "switch_persona", "set_voice_role", "smart_home_control", "arm_guard", "disarm_guard", "block_number", "watchman_mode", "set_git_identity", "whatsapp_handle_chat", "whatsapp_stop_handling");
        EnumC5192jH enumC5192jH8 = EnumC5192jH.V;
        a(map, enumC5192jH8, "set_alarm", "cancel_alarm", "set_timer", "cancel_timer", "add_reminder", "complete_reminder", "schedule_task", "cancel_scheduled_task", "add_calendar_event", "set_event_trigger", "set_price_alert", "cancel_price_alert", "watch_for", "cancel_watch", "todoist_add_task", "todoist_complete_task");
        EnumC5192jH enumC5192jH9 = EnumC5192jH.W;
        a(map, enumC5192jH9, "type_text", "fill_form", "web_fill", "whatsapp_write_message", "compose_email", "write_email", "write_clipboard", "write_video_script", "create_document", "update_document", "drive_create_doc", "notion_append_text", "notion_create_page");
        EnumC5192jH enumC5192jH10 = EnumC5192jH.X;
        a(map, enumC5192jH10, "take_photo", "take_selfie", "take_screenshot", "record_video", "stop_video_recording", "edit_photo", "generate_image", "generate_quote_image", "copy_photos_to_folder");
        EnumC5192jH enumC5192jH11 = EnumC5192jH.Y;
        a(map, enumC5192jH11, "remember_fact", "add_rule", "update_rule", "delete_rule", "set_user_name", "set_my_detail", "save_contact", "edit_contact", "add_favorite", "remove_favorite", "remember_app_name", "forget_app_name", "save_macro", "record_macro", "delete_macro", "save_report_format", "delete_report_format", "save_script_to_notes", "forget_memory", "forget_face", "forget_procedure", "enroll_voice", "enroll_face", "remove_voice", "create_skill", "install_skill", "uninstall_skill", "remember_document", "add_to_watchlist", "remove_from_watchlist", "add_holding", "remove_holding");
        EnumC5192jH enumC5192jH12 = EnumC5192jH.Z;
        a(map, enumC5192jH12, "lock_device", "unlock_phone");
        EnumC5192jH enumC5192jH13 = EnumC5192jH.a0;
        a(map, enumC5192jH13, "install_app", "install_apk", "uninstall_app", "termux_install_package", "termux_get_app");
        EnumC5192jH enumC5192jH14 = EnumC5192jH.b0;
        a(map, enumC5192jH14, "run_agent_task", "run_mission", "deep_research", "create_code_project", "resume_coding", "termux_setup_recipe", "create_website", "huntercode_task", "delegate_task", "analyze_stock", "competitor_research", "trend_research", "use_skill", "guide_task");
        a(map, EnumC5192jH.c0, "chess_start", "chess_move", "chess_hint", "chess_undo", "chess_resign", "chess_set_level", "chess_lesson", "chess_analyze", "carrom_start", "carrom_play_for_me", "carrom_suggest", "carrom_resign", "ludo_start", "ludo_roll", "ludo_move", "ludo_play_for_me", "ludo_quit", "snakes_start", "snakes_roll", "snakes_quit", "play_move_for_me", "play_invite", "play_find_match", "play_answer_invite", "play_suggest", "play_cancel_match", "play_friends");
        EnumC5192jH enumC5192jH15 = EnumC5192jH.d0;
        a(map, enumC5192jH15, "find_tool", "read_screen_elements", "read_screen_text", "search_web", "browser_search", "get_current_time", "get_weather", "get_battery_status", "get_location", "get_lock_state", "read_url", "read_page", "recall_memory", "recall_episodes", "read_notifications", "find_contact", "find_email_address", "find_files", "coding_status", "whose_voice", "whose_face", "who_is_in_photo", "wait", "look_through_camera", "look_at_file", "get_news", "get_now_playing", "get_sound_status", "get_driving_mode", "get_touch_guard_status", "get_whatsapp_autoreply", "show_alarms", "show_macro", "list_reminders", "list_rules", "list_macros", "list_favorites", "list_installed_apps", "list_scheduled_tasks", "list_event_triggers", "list_watches", "list_voices", "list_faces", "list_skills", "list_documents", "call_history", "my_details", "licence_status", "storage_status", "backup_status", "mission_status", "research_status", "analysis_status", "script_status", "email_status", "termux_status", "termux_read_file", "termux_read_more", "termux_find_in_output", "read_clipboard", "read_document", "whatsapp_read_messages", "nearby_places", "search_nearby", "translate_text", "recent_songs", "check_maya_update", "get_image_setup", "get_market_news", "get_market_snapshot", "get_stock_quote", "get_stock_history", "get_stock_indicators", "get_crypto_price", "get_forex_rate", "get_portfolio", "get_watchlist", "get_trending_stocks", "search_stock", "smart_home_list", "smart_home_query", "drive_list_files", "drive_read_file", "youtube_channel_stats", "youtube_recent_videos", "youtube_video_stats", "touch_guard_report", "pc_job_status", "marketing_status", "chess_status", "carrom_status", "ludo_status", "snakes_status", "web_read", "list_price_alerts", "list_scheduled_posts", "list_report_formats", "list_procedures", "list_websites", "list_live_websites", "list_project_files", "photos_of_person", "support_summary");
        a = map;
        b = B52.i("diya", "di", "diye", "dia", "kiya", "kiye", "kia", "gaya", "gayi", "gai", "gya", "gaye", "liya", "lia", "liye", "chuki", "chuka", "diyechhi", "diyechi", "dilam", "karechhi", "korechi", "karalam", "gechhe", "geche", "hayechhe", "pathiyechhi", "pathiyechi", "pathalam", "khulechhi", "khulalam");
        c = B52.i("kar", "karke", "kare", "kore", "ke", "ho", "hoye", "haye", "de", "le", "laga", "lag", "chala", "chal", "maine", "mene", "ne", "abhi", "ab", "bhi", "to", "toh", "hai", "ko", "ki", "ka", "aur", "bas", "successfully", "already", "start", "shuru", "chalu", "band", "on", "off", "save", "saved");
        d = AbstractC6820pM.i(enumC5192jH3, enumC5192jH4, enumC5192jH6, enumC5192jH8, enumC5192jH10, enumC5192jH5, enumC5192jH13, enumC5192jH12, enumC5192jH7, enumC5192jH11, enumC5192jH9, enumC5192jH14, enumC5192jH2, enumC5192jH, enumC5192jH15);
        HashMap map2 = new HashMap();
        b(map2, enumC5192jH3, "bhej bheja bheji bheje bhejdiya message msg mesej masej sms mail email send sent forward reply pathiye pathiyechhi pathiyechi pathalam pathano pathay pathachhi pathachchhi");
        b(map2, enumC5192jH4, "post story status upload reel like comment follow unfollow publish posted uploaded");
        b(map2, enumC5192jH5, "gana gane song songs music gaana bhajan playlist play played playing baja bajaya bajayi bajiye bajalam video videos gan gaan");
        b(map2, enumC5192jH6, "call kol dial called calling");
        b(map2, enumC5192jH7, "torch flashlight flash volume awaz awaj sound brightness wifi bluetooth hotspot data location gps dnd silent vibrate ringer wallpaper mute unmute airplane setting settings mode guard tarch bhalium brightnes netvark");
        b(map2, enumC5192jH8, "alarm reminder timer remind schedule calendar event alarum alaram rimaindar");
        b(map2, enumC5192jH9, "type likh likha likhi likhe draft taip");
        b(map2, enumC5192jH10, "photo selfie screenshot camera tasvir pic picture chhabi chhobi photu foto record recording scanner");
        b(map2, enumC5192jH11, "remember memory note rule yaad save saved");
        b(map2, enumC5192jH12, "lock unlock lak anlak");
        b(map2, enumC5192jH13, "install uninstall instal");
        b(map2, enumC5192jH14, "shuru start research");
        b(map2, enumC5192jH2, "scroll back home swipe upar niche neeche agli");
        b(map2, enumC5192jH, "khol khola kholi khole khul khula open opened opan launch khule khulechhi khulalam navigation navigate map maps rasta route");
        b(map2, enumC5192jH15, "search searched dhundh dhundha dhundhi khoj khoja check checked dekh dekha dekhi dekhna padh padha padhi scan");
        e = map2;
    }

    public static final void a(HashMap map, EnumC5192jH enumC5192jH, String... strArr) {
        for (String str : strArr) {
            map.put(str, enumC5192jH);
        }
    }

    public static final void b(HashMap map, EnumC5192jH enumC5192jH, String str) {
        List listD0 = AbstractC5868ln2.d0(str, new char[]{' '}, 0, 6);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        for (String str2 : arrayList) {
            map.put(str2, enumC5192jH);
            map.put(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(str2, "aa", "a", false), "ee", "i", false), "oo", "u", false), enumC5192jH);
        }
    }

    public static EnumC5192jH c(String str) {
        HashMap map;
        ArrayList arrayListB = AbstractC8871x10.b(str);
        boolean zIsEmpty = arrayListB.isEmpty();
        EnumC5192jH enumC5192jH = EnumC5192jH.e0;
        if (zIsEmpty) {
            return enumC5192jH;
        }
        Object[] objArr = new EnumC5192jH[arrayListB.size()];
        int size = arrayListB.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            map = e;
            if (i2 >= size) {
                break;
            }
            objArr[i2] = map.get(arrayListB.get(i2));
            i2++;
        }
        int size2 = arrayListB.size();
        int i3 = 0;
        while (i3 < size2) {
            int i4 = i3 + 1;
            EnumC5192jH enumC5192jHE = e((String) arrayListB.get(i3), (String) AbstractC6552oM.L(i4, arrayListB));
            if (enumC5192jHE != null) {
                objArr[i3] = enumC5192jHE;
                if (i4 < arrayListB.size()) {
                    objArr[i4] = enumC5192jHE;
                }
            }
            i3 = i4;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size3 = arrayListB.size();
        for (int i5 = 0; i5 < size3 && (!(!linkedHashSet.isEmpty()) || (!AbstractC2894ag3.b(arrayListB.get(i5), "ki") && !AbstractC2894ag3.b(arrayListB.get(i5), "that"))); i5++) {
            if (b.contains(arrayListB.get(i5))) {
                int i6 = 0;
                for (int i7 = i5 - 1; i7 >= 0 && i6 < 3; i7--) {
                    String str2 = (String) arrayListB.get(i7);
                    Object obj = objArr[i7];
                    Set set = c;
                    if (obj != null) {
                        if (set.contains(str2)) {
                            String str3 = (String) AbstractC6552oM.L(i7 - 1, arrayListB);
                            if (str3 == null) {
                                str3 = "";
                            }
                            if (e(str3, str2) != null) {
                            }
                        }
                        linkedHashSet.add(obj);
                        break;
                    }
                    if (!set.contains(str2)) {
                        i6++;
                    }
                }
            }
        }
        boolean zIsEmpty2 = linkedHashSet.isEmpty();
        List<EnumC5192jH> list = d;
        EnumC5192jH enumC5192jH2 = null;
        if (!zIsEmpty2) {
            for (EnumC5192jH enumC5192jH3 : list) {
                if (linkedHashSet.contains(enumC5192jH3)) {
                    enumC5192jH2 = enumC5192jH3;
                    break;
                }
            }
        }
        if (enumC5192jH2 != null) {
            return enumC5192jH2;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int size4 = arrayListB.size();
        while (i < size4) {
            String str4 = (String) arrayListB.get(i);
            i++;
            String str5 = (String) AbstractC6552oM.L(i, arrayListB);
            EnumC5192jH enumC5192jH4 = (EnumC5192jH) map.get(str4);
            if (enumC5192jH4 != null) {
                linkedHashSet2.add(enumC5192jH4);
            }
            EnumC5192jH enumC5192jHE2 = e(str4, str5);
            if (enumC5192jHE2 != null) {
                linkedHashSet2.add(enumC5192jHE2);
            }
        }
        if (linkedHashSet2.isEmpty()) {
            return enumC5192jH;
        }
        for (EnumC5192jH enumC5192jH5 : list) {
            if (linkedHashSet2.contains(enumC5192jH5)) {
                return enumC5192jH5;
            }
        }
        return enumC5192jH;
    }

    public static EnumC5192jH d(String str) {
        EnumC5192jH enumC5192jH = (EnumC5192jH) a.get(str);
        return enumC5192jH == null ? EnumC5192jH.e0 : enumC5192jH;
    }

    public static EnumC5192jH e(String str, String str2) {
        if ((AbstractC2894ag3.b(str, "screen") || AbstractC2894ag3.b(str, "scrin")) && AbstractC2894ag3.b(str2, "share")) {
            return EnumC5192jH.U;
        }
        if (AbstractC2894ag3.b(str, "phone") && (AbstractC2894ag3.b(str2, "laga") || AbstractC2894ag3.b(str2, "lagaya") || AbstractC2894ag3.b(str2, "lag"))) {
            return EnumC5192jH.T;
        }
        if (AbstractC2894ag3.b(str, "voice") && AbstractC2894ag3.b(str2, "note")) {
            return EnumC5192jH.Q;
        }
        if ((AbstractC2894ag3.b(str, "phone") || AbstractC2894ag3.b(str, "fon") || AbstractC2894ag3.b(str, "lock") || AbstractC2894ag3.b(str, "lak")) && str2 != null && AbstractC8011tn2.u(str2, "khul", false)) {
            return EnumC5192jH.Z;
        }
        if ((AbstractC2894ag3.b(str, "yad") || AbstractC2894ag3.b(str, "yaad")) && (AbstractC2894ag3.b(str2, "dila") || AbstractC2894ag3.b(str2, "dilaungi"))) {
            return EnumC5192jH.V;
        }
        if ((AbstractC2894ag3.b(str, "yad") || AbstractC2894ag3.b(str, "yaad")) && (AbstractC2894ag3.b(str2, "rakh") || AbstractC2894ag3.b(str2, "rakha") || AbstractC2894ag3.b(str2, "rakhungi"))) {
            return EnumC5192jH.Y;
        }
        return null;
    }
}
