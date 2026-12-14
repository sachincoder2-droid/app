package defpackage;

import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: iW2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4989iW2 {
    public static final Map a = PU0.g(new C5911ly1("unlock_phone", new C3917eW2(6457, 16382)), new C5911ly1("whatsapp_send_message", new C3917eW2(3741, 13227)), new C5911ly1("tap_text", new C3917eW2(3163, 6038)), new C5911ly1("youtube_search_and_play", new C3917eW2(3156, 11258)), new C5911ly1("play_song", new C3917eW2(2932, 7760)), new C5911ly1("type_text", new C3917eW2(2777, 6177)), new C5911ly1("play_favorite_song", new C3917eW2(2634, 7661)), new C5911ly1("whatsapp_write_message", new C3917eW2(2307, 8713)), new C5911ly1("search_web", new C3917eW2(1874, 4927)), new C5911ly1("tap_element", new C3917eW2(1489, 3824)), new C5911ly1("open_app", new C3917eW2(1413, 5518)), new C5911ly1("termux_run", new C3917eW2(1413, 10635)), new C5911ly1("open_app_by_name", new C3917eW2(1382, 5571)), new C5911ly1("open_settings", new C3917eW2(1350, 4133)), new C5911ly1("whatsapp_read_messages", new C3917eW2(1028, 12144)), new C5911ly1("scroll_screen", new C3917eW2(885, 5166)), new C5911ly1("look_through_camera", new C3917eW2(813, 4287)), new C5911ly1("media_play_pause", new C3917eW2(662, 3642)), new C5911ly1("read_screen_elements", new C3917eW2(564, 3616)), new C5911ly1("find_contact", new C3917eW2(277, 3201)), new C5911ly1("make_call", new C3917eW2(253, 3232)), new C5911ly1("read_screen_text", new C3917eW2(126, 3043)), new C5911ly1("set_torch", new C3917eW2(121, 3046)), new C5911ly1("start_screen_share", new C3917eW2(59, 3032)), new C5911ly1("set_touch_guard", new C3917eW2(54, 3047)), new C5911ly1("read_notifications", new C3917eW2(47, 3028)), new C5911ly1("lock_device", new C3917eW2(43, 3042)), new C5911ly1("set_user_name", new C3917eW2(41, 1736)), new C5911ly1("run_mission", new C3917eW2(33, 3035)), new C5911ly1("update_website", new C3917eW2(26, 1765)), new C5911ly1("remember_fact", new C3917eW2(23, 3020)), new C5911ly1("get_current_time", new C3917eW2(21, 3023)), new C5911ly1("go_home", new C3917eW2(20, 3029)), new C5911ly1("get_battery_status", new C3917eW2(18, 3022)), new C5911ly1("draw_on_whiteboard", new C3917eW2(16, 2534)), new C5911ly1("recall_memory", new C3917eW2(14, 2843)), new C5911ly1("coding_status", new C3917eW2(12, 3005)), new C5911ly1("switch_persona", new C3917eW2(12, 3020)), new C5911ly1("go_back", new C3917eW2(11, 850)), new C5911ly1("use_skill", new C3917eW2(11, 3018)));
    public static final Set b = B52.i("wait", "wait_for_screen_text", "whose_voice", "go_to_sleep", "find_tool", "run_tool", "coding_status", "mission_status", "agent_status", "termux_status");
    public static final Map c = PU0.g(new C5911ly1(EnumC4185fW2.O, AbstractC6820pM.i(new C4453gW2("Ek sec, WhatsApp khol rahi hu.", "एक सेक। व्हाट्सऐप खोल रही हूँ।"), new C4453gW2("Haan, abhi karti hu.", "हाँ अभी करती हूँ।"), new C4453gW2("Ruko zara, message likh rahi hu.", "रुको ज़रा। मैसेज लिख रही हूँ।"), new C4453gW2("Ek second, WhatsApp pe dekhti hu.", "एक सेकंड। व्हाट्सऐप पे देखती हूँ।"))), new C5911ly1(EnumC4185fW2.P, AbstractC6820pM.i(new C4453gW2("Ek sec, dekhti hu.", "एक सेक। देखती हूँ।"), new C4453gW2("Ruko zara, padh rahi hu.", "रुको ज़रा। पढ़ रही हूँ।"), new C4453gW2("Haan, abhi dekhti hu.", "हाँ अभी देखती हूँ।"))), new C5911ly1(EnumC4185fW2.Q, AbstractC6820pM.i(new C4453gW2("Ek sec, YouTube pe dhoondh rahi hu.", "एक सेक। यूट्यूब पे ढूँढ रही हूँ।"), new C4453gW2("Haan, YouTube khol rahi hu.", "हाँ यूट्यूब खोल रही हूँ।"), new C4453gW2("Ruko zara, laga rahi hu.", "रुको ज़रा। लगा रही हूँ।"))), new C5911ly1(EnumC4185fW2.R, AbstractC6820pM.i(new C4453gW2("Haan, gaana laga rahi hu.", "हाँ गाना लगा रही हूँ।"), new C4453gW2("Ek sec, gaana dhoondh rahi hu.", "एक सेक। गाना ढूँढ रही हूँ।"), new C4453gW2("Ruko zara, lagati hu.", "रुको ज़रा। लगाती हूँ।"))), new C5911ly1(EnumC4185fW2.S, AbstractC6820pM.i(new C4453gW2("Ek sec, khol rahi hu.", "एक सेक। खोल रही हूँ।"), new C4453gW2("Haan, abhi kholti hu.", "हाँ अभी खोलती हूँ।"), new C4453gW2("Ruko zara, kholti hu.", "रुको ज़रा। खोलती हूँ।"))), new C5911ly1(EnumC4185fW2.T, AbstractC6820pM.i(new C4453gW2("Ek sec, likh rahi hu.", "एक सेक। लिख रही हूँ।"), new C4453gW2("Haan, type karti hu.", "हाँ टाइप करती हूँ।"), new C4453gW2("Ruko zara, likhti hu.", "रुको ज़रा। लिखती हूँ।"))), new C5911ly1(EnumC4185fW2.U, AbstractC6820pM.i(new C4453gW2("Ek sec.", "एक सेक।"), new C4453gW2("Haan, ruko zara.", "हाँ रुको ज़रा।"), new C4453gW2("Bas ek second.", "बस एक सेकंड।"))), new C5911ly1(EnumC4185fW2.V, AbstractC6820pM.i(new C4453gW2("Ek sec, phone unlock kar rahi hu.", "एक सेक। फ़ोन अनलॉक कर रही हूँ।"), new C4453gW2("Ruko zara, phone khol rahi hu.", "रुको ज़रा। फ़ोन खोल रही हूँ।"))), new C5911ly1(EnumC4185fW2.W, AbstractC6820pM.i(new C4453gW2("Ek sec, dekhti hu.", "एक सेक। देखती हूँ।"), new C4453gW2("Ruko, dhoondh rahi hu.", "रुको। ढूँढ रही हूँ।"), new C4453gW2("Haan, pata karti hu.", "हाँ पता करती हूँ।"))), new C5911ly1(EnumC4185fW2.X, AbstractC6820pM.i(new C4453gW2("Ek sec, chala rahi hu.", "एक सेक। चला रही हूँ।"), new C4453gW2("Haan, terminal pe karti hu.", "हाँ टर्मिनल पे करती हूँ।"), new C4453gW2("Ruko zara, karti hu.", "रुको ज़रा। करती हूँ।"))), new C5911ly1(EnumC4185fW2.Y, AbstractC6820pM.i(new C4453gW2("Ek sec.", "एक सेक।"), new C4453gW2("Haan, abhi karti hu.", "हाँ अभी करती हूँ।"), new C4453gW2("Ruko zara, dekhti hu.", "रुको ज़रा। देखती हूँ।"), new C4453gW2("Bas ek second.", "बस एक सेकंड।"))));

    public static C0991Jn0 a(C4721hW2 c4721hW2) {
        int i;
        Object next;
        EnumC4185fW2 enumC4185fW2;
        Iterator it = c4721hW2.a.iterator();
        while (true) {
            i = 3;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String lowerCase = ((String) next).toLowerCase(Locale.ROOT);
            if (!b.contains(lowerCase)) {
                C3917eW2 c3917eW2 = (C3917eW2) a.get(lowerCase);
                if (c3917eW2 != null) {
                    if (c3917eW2.a >= 1300 || c3917eW2.b >= 10000) {
                        break;
                    }
                } else if (AbstractC5711lC2.b(lowerCase) == 3) {
                    break;
                }
            }
        }
        String str = (String) next;
        if (str == null) {
            return new C0991Jn0(2, (String) null, (EnumC4185fW2) null);
        }
        String lowerCase2 = str.toLowerCase(Locale.ROOT);
        if (lowerCase2.equals("whatsapp_read_messages") || lowerCase2.equals("read_notifications")) {
            enumC4185fW2 = EnumC4185fW2.P;
        } else if (AbstractC8011tn2.u(lowerCase2, "whatsapp_", false) || AbstractC8011tn2.u(lowerCase2, "telegram_", false) || lowerCase2.equals("send_sms")) {
            enumC4185fW2 = EnumC4185fW2.O;
        } else if (AbstractC8011tn2.u(lowerCase2, "youtube", false) || AbstractC5868ln2.x(lowerCase2, "youtube", false)) {
            enumC4185fW2 = EnumC4185fW2.Q;
        } else if (AbstractC8011tn2.u(lowerCase2, "play_", false) || AbstractC5868ln2.x(lowerCase2, "music", false) || AbstractC5868ln2.x(lowerCase2, "spotify", false) || AbstractC5868ln2.x(lowerCase2, "song", false)) {
            enumC4185fW2 = EnumC4185fW2.R;
        } else if (AbstractC8011tn2.u(lowerCase2, "open_app", false) || lowerCase2.equals("open_settings")) {
            enumC4185fW2 = EnumC4185fW2.S;
        } else if (lowerCase2.equals("type_text") || lowerCase2.equals("fill_form")) {
            enumC4185fW2 = EnumC4185fW2.T;
        } else if (AbstractC8011tn2.u(lowerCase2, "tap_", false) || AbstractC8011tn2.u(lowerCase2, "scroll", false) || AbstractC8011tn2.u(lowerCase2, "swipe", false)) {
            enumC4185fW2 = EnumC4185fW2.U;
        } else if (lowerCase2.equals("unlock_phone")) {
            enumC4185fW2 = EnumC4185fW2.V;
        } else if (lowerCase2.equals("search_web") || AbstractC5868ln2.x(lowerCase2, "research", false) || AbstractC5868ln2.x(lowerCase2, "search", false)) {
            enumC4185fW2 = EnumC4185fW2.W;
        } else {
            enumC4185fW2 = AbstractC8011tn2.u(lowerCase2, "termux_", false) ? EnumC4185fW2.X : EnumC4185fW2.Y;
        }
        if (!c4721hW2.j) {
            if (!c4721hW2.c) {
                i = 4;
            } else if (c4721hW2.b) {
                i = 5;
            } else if (c4721hW2.d) {
                i = 6;
            } else if (c4721hW2.e) {
                i = 7;
            } else {
                long j = c4721hW2.f;
                if (0 <= j && j < 1500) {
                    i = 8;
                } else if (c4721hW2.g) {
                    i = 9;
                } else {
                    long j2 = c4721hW2.h;
                    if (0 > j2 || j2 >= 20000) {
                        long j3 = c4721hW2.i;
                        i = (0 > j3 || j3 >= 8000) ? 1 : 11;
                    } else {
                        i = 10;
                    }
                }
            }
        }
        return new C0991Jn0(i, str, enumC4185fW2);
    }
}
