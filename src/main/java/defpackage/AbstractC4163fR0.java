package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: fR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4163fR0 {
    public static final Set a = B52.i("recall_memory", "recall_episodes", "read_page", "my_details", "remember_fact", "remember_document", "set_my_detail", "read_notifications", "whatsapp_read_messages", "whatsapp_handle_chat", "get_whatsapp_autoreply", "support_summary", "call_history", "find_contact", "find_email_address", "list_favorites", "read_document", "open_document", "list_documents", "find_files", "look_at_file", "photos_of_person", "who_is_in_photo", "list_faces", "copy_photos_to_folder", "share_photo_with_everyone_in_it", "edit_photo", "share_file", "nearby_send", "whatsapp_send_file", "telegram_send_file", "touch_guard_report", "get_location", "read_clipboard", "read_screen_text", "send_screenshot", "start_screen_share", "list_reminders", "list_scheduled_tasks", "get_portfolio", "review_portfolio", "business_profile", "manage_leads", "lead_followup", "kpi_log", "website_data");
    public static final List b = AbstractC6820pM.i("notion_", "todoist_", "linear_", "gitlab_", "github_", "drive_", "termux_");
    public static final Set c = B52.i("export_backup", "forget_memory");
    public static final Set d = B52.i("go_to_sleep", "find_tool", "cancel_agent_task", "cancel_mission", "cancel_research", "cancel_coding", "cancel_script", "cancel_marketing", "cancel_analysis", "cancel_alarm", "cancel_timer", "cancel_watch", "sos_alert", "cancel_sos", "lock_device", "get_current_time", "get_weather", "play_song", "play_favorite_song", "spotify_play", "youtube_search_and_play", "media_play_pause", "media_next", "media_previous", "media_stop", "set_volume", "adjust_volume");

    public static EnumC3628dR0 a(String str, C2825aR0 c2825aR0) {
        EnumC3093bR0 enumC3093bR0B = b(str);
        if (enumC3093bR0B == EnumC3093bR0.O || !c2825aR0.a) {
            return EnumC3628dR0.OPEN;
        }
        if (!c2825aR0.b) {
            return EnumC3628dR0.UNLOCKED;
        }
        EnumC3093bR0 enumC3093bR0 = EnumC3093bR0.Q;
        EnumC3628dR0 enumC3628dR0 = EnumC3628dR0.FINGER;
        EnumC3628dR0 enumC3628dR1 = EnumC3628dR0.UI_RECENT;
        boolean z = c2825aR0.f;
        boolean z2 = c2825aR0.d;
        if (enumC3093bR0B == enumC3093bR0) {
            if (z2) {
                return enumC3628dR1;
            }
            return z ? enumC3628dR0 : EnumC3628dR0.REFUSED_UI;
        }
        if (c2825aR0.c) {
            return EnumC3628dR0.IN_APP;
        }
        if (z2) {
            return enumC3628dR1;
        }
        if (z) {
            return enumC3628dR0;
        }
        if (c2825aR0.e) {
            return EnumC3628dR0.VOICE;
        }
        return c2825aR0.g ? EnumC3628dR0.SCHEDULED : EnumC3628dR0.REFUSED;
    }

    public static EnumC3093bR0 b(String str) {
        boolean zContains = d.contains(str);
        EnumC3093bR0 enumC3093bR0 = EnumC3093bR0.O;
        if (zContains) {
            return enumC3093bR0;
        }
        if (c.contains(str)) {
            return EnumC3093bR0.Q;
        }
        boolean zContains2 = a.contains(str);
        EnumC3093bR0 enumC3093bR1 = EnumC3093bR0.P;
        if (!zContains2) {
            List list = b;
            if ((list instanceof Collection) && list.isEmpty()) {
                return enumC3093bR0;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC8011tn2.u(str, (String) it.next(), false)) {
                }
            }
            return enumC3093bR0;
        }
        return enumC3093bR1;
    }

    public static C3360cR0 c(boolean z, boolean z2, boolean z3, boolean z4, C3360cR0 c3360cR0) {
        if (!z) {
            return C3360cR0.e;
        }
        boolean z5 = !z2 || z3;
        if (c3360cR0 != null && c3360cR0.a) {
            return (c3360cR0.b || z5) ? c3360cR0 : new C3360cR0(true, true, false, "relocked");
        }
        if (z4) {
            return new C3360cR0(true, false, true, "in_app");
        }
        if (z2) {
            return z3 ? new C3360cR0(true, false, false, "ui_recent") : new C3360cR0(true, true, false, "locked");
        }
        return new C3360cR0(true, false, false, "unlocked");
    }
}
