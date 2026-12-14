package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class D5 {
    public static final Set a = B52.i("wait", "find_tool", "run_tool", "go_to_sleep", "done");
    public static final List b = AbstractC6820pM.i(new C5911ly1(Collections.singletonList("research"), C5.RESEARCH), new C5911ly1(AbstractC6820pM.i("stock", "crypto", "forex", "market_", "portfolio", "watchlist", "price_alert", "holding"), C5.MONEY), new C5911ly1(Collections.singletonList("delegate_task"), C5.HELPER), new C5911ly1(Collections.singletonList("mission"), C5.MISSION), new C5911ly1(AbstractC6820pM.i("generate_image", "edit_photo", "quote_image", "draw_on_whiteboard", "poster"), C5.IMAGES), new C5911ly1(AbstractC6820pM.i("website", "huntercode"), C5.WEBSITE), new C5911ly1(AbstractC6820pM.i("github", "gitlab", "code", "coding", "termux", "project", "n8n", "linear_"), C5.CODING), new C5911ly1(Collections.singletonList("reel"), C5.REELS), new C5911ly1(AbstractC6820pM.i("marketing", "content", "social", "post_", "story", "video_script", "lead", "seo", "kpi"), C5.CREATIVE), new C5911ly1(AbstractC6820pM.i("analysis", "analyze", "stats"), C5.ANALYSIS), new C5911ly1(AbstractC6820pM.i("email", "report", "drive_", "notion", "document", "todoist", "file"), C5.OFFICE), new C5911ly1(AbstractC6820pM.i("song", "music", "spotify", "youtube", "media_", "now_playing", "commentary"), C5.MUSIC), new C5911ly1(AbstractC6820pM.i("whatsapp", "sms", "telegram", "message", "call", "share_"), C5.MESSAGES), new C5911ly1(AbstractC6820pM.i("guard", "sos", "lock", "face", "voice", "enroll", "whose_", "watchman"), C5.GUARD), new C5911ly1(AbstractC6820pM.i("navigate", "map", "location", "nearby", "travel"), C5.TRAVEL), new C5911ly1(AbstractC6820pM.i("camera", "photo", "record_video", "screenshot", "look_"), C5.LOOK), new C5911ly1(AbstractC6820pM.i("tap_", "swipe", "type_text", "scroll", "open_app", "macro", "screen", "agent_task", "guide_task", "undo_last_step"), C5.PHONE), new C5911ly1(AbstractC6820pM.i("search", "read_url", "read_page", "news", "find_", "translate"), C5.SEARCH), new C5911ly1(AbstractC6820pM.i("whiteboard", "study", "quiz"), C5.STUDY), new C5911ly1(AbstractC6820pM.i("memory", "remember", "recall", "note", "fact", "episodes", "procedure"), C5.MEMORY), new C5911ly1(AbstractC6820pM.i("weather", "forecast"), C5.FORECAST), new C5911ly1(AbstractC6820pM.i("reminder", "alarm", "timer", "trigger", "schedule", "backup"), C5.BACKGROUND), new C5911ly1(AbstractC6820pM.i("smart_home", "my_pc", "pc_"), C5.HOME_PC), new C5911ly1(AbstractC6820pM.i("review", "rate_", "support_summary", "verify"), C5.REVIEW), new C5911ly1(Collections.singletonList("skill"), C5.SKILL));

    public static C5 a(String str) {
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0 || a.contains(lowerCase)) {
            return null;
        }
        for (C5911ly1 c5911ly1 : b) {
            List list = (List) c5911ly1.O;
            C5 c5 = (C5) c5911ly1.P;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                        return c5;
                    }
                }
            }
        }
        return C5.WORKING;
    }
}
