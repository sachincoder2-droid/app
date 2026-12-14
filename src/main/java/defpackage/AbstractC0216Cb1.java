package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Cb1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0216Cb1 {
    public static final List a;
    public static final List b;
    public static final Set c;
    public static final Set d;
    public static final List e;
    public static final List f;
    public static final Set g;
    public static final Set h;
    public static final Set i;
    public static final Set j;
    public static final List k;
    public static final Set l;
    public static final Set m;
    public static final Set n;
    public static final List o;
    public static final List p;
    public static final List q;

    static {
        List listI = AbstractC6820pM.i("voice", "awaaz", "aawaz", "awaz", "aawaaz", "avaaz", "aavaz", "aavaaz", "speaking voice", "bolne ki awaaz");
        C5009ib1 c5009ib1 = C5009ib1.b;
        C7954tb1 c7954tb1 = new C7954tb1("voice", "Maya ki awaaz (voice)", listI, 2, c5009ib1, 2, "settings_voice_engine", 128);
        C7954tb1 c7954tb2 = new C7954tb1("language", "baat-cheet ki bhasha (language)", AbstractC6820pM.i("language", "bhasha", "bhaasha", "zuban", "zubaan", "lang", "conversation language"), 2, c5009ib1, 2, "settings_maya", 128);
        C7954tb1 c7954tb3 = new C7954tb1("default_persona", "har baar shuru hone wala persona", AbstractC6820pM.i("default persona", "persona", "starting persona", "default character"), 2, c5009ib1, 2, "settings_maya", 128);
        C7954tb1 c7954tb4 = new C7954tb1("assistant_name", "assistant ka naam", AbstractC6820pM.i("assistant name", "assistant ka naam", "tumhara naam", "tera naam", "maya ka naam", "aapka naam", "your name"), 3, c5009ib1, 2, "settings_maya", 128);
        C7954tb1 c7954tb5 = new C7954tb1("call_announce", "call aane pe naam batana", AbstractC6820pM.i("call announce", "call announcement", "call announcer", "caller name", "call batana", "call aane pe batana"), 1, c5009ib1, 1, "settings_maya", 128);
        C7954tb1 c7954tb6 = new C7954tb1("call_speaker", "call uthane pe loudspeaker", AbstractC6820pM.i("call speaker", "loudspeaker", "speaker pe call", "call loudspeaker"), 1, c5009ib1, 1, "settings_maya", 128);
        C7954tb1 c7954tb7 = new C7954tb1("memory_auto_save", "baaton se khud yaad rakhna (memory auto-save)", AbstractC6820pM.i("memory auto save", "auto save", "memory autosave", "khud yaad rakhna", "apne aap yaad rakhna", "memory save"), 1, new C5811lb1(false, true), 1, "settings_maya", 128);
        C7954tb1 c7954tb8 = new C7954tb1("auto_update", "update khud download karna", AbstractC6820pM.i("auto update", "auto download", "update download", "automatic update"), 1, c5009ib1, 1, "settings_maya", 128);
        C7954tb1 c7954tb9 = new C7954tb1("floating_orb", "doosre apps ke upar orb", AbstractC6820pM.i("floating orb", "orb", "bubble", "floating bubble", "overlay"), 1, c5009ib1, 1, "settings_behaviour", 128);
        C7954tb1 c7954tb10 = new C7954tb1("edge_glow", "screen ke kinare ki glow", AbstractC6820pM.i("edge glow", "glow", "border light", "neon frame", "edge light"), 1, c5009ib1, 1, "settings_behaviour", 128);
        C7954tb1 c7954tb11 = new C7954tb1("echo_guard", "bolte waqt mic band (echo guard)", AbstractC6820pM.i("echo guard", "echo"), 1, c5009ib1, 2, "settings_behaviour", 128);
        C7954tb1 c7954tb12 = new C7954tb1("recording_mode", "screen recording mode (media pe awaaz)", AbstractC6820pM.i("recording mode", "screen recording mode", "media mode", "recording"), 1, c5009ib1, 2, "settings_behaviour", 128);
        C7954tb1 c7954tb13 = new C7954tb1("start_on_boot", "phone restart pe khud chalu hona", AbstractC6820pM.i("start on boot", "boot", "restart pe chalu", "phone on hone pe"), 1, c5009ib1, 3, "settings_behaviour", 128);
        C7954tb1 c7954tb14 = new C7954tb1("realistic_typing", "insaan jaisi typing", AbstractC6820pM.i("realistic typing", "human typing", "insaan jaisi typing", "typing effect", "slow typing effect"), 1, c5009ib1, 1, "settings_typing", 128);
        C7954tb1 c7954tb15 = new C7954tb1("typing_speed", "typing ki speed", AbstractC6820pM.i("typing speed", "type speed", "typing ki speed"), 2, c5009ib1, 1, "settings_typing", 128);
        C7954tb1 c7954tb16 = new C7954tb1("battery_saver", "battery saver", AbstractC6820pM.i("battery saver", "battery save", "power saver", "battery bachao", "battery saving"), 1, c5009ib1, 1, "settings_battery", Boolean.TRUE);
        C7954tb1 c7954tb17 = new C7954tb1("battery_saver_wake_word", "battery saver me bhi 'Hey Maya' sunna", AbstractC6820pM.i("battery saver wake word", "saver wake word", "battery saver me hey maya", "keep hey maya"), 1, new C5811lb1(true, true), 1, "settings_battery", 128);
        C7954tb1 c7954tb18 = new C7954tb1("voice_guardian", "Voice Guardian (awaaz pehchan)", AbstractC6820pM.i("voice guardian", "guardian", "awaaz pehchan", "awaaz pehchanna", "voice recognition"), 1, new C5811lb1(true), 1, "settings_guardian", 128);
        C7954tb1 c7954tb19 = new C7954tb1("conversation_mode", "Maya Soul / conversation mode", AbstractC6820pM.i("conversation mode", "maya soul", "more emotions", "emotion mode", "soul mode"), 1, new C5811lb1(false), 2, "settings_voice_engine", 128);
        C7954tb1 c7954tb20 = new C7954tb1("voice_engine", "voice engine (Normal / Maya Mind / Advanced Agentic)", AbstractC6820pM.i("voice engine", "agentic", "advanced agentic", "engine", "stt", "kaan", "deepgram", "hunter stt", "tts", "maya mind", "mind mode", "maya swift", "normal engine", "awaaz engine", "normal awaaz engine"), 2, new C4741hb1(), 2, "settings_voice_engine", 128);
        C7954tb1 c7954tb21 = new C7954tb1("auto_unlock", "lock pe khud unlock prompt (auto unlock)", AbstractC6820pM.i("auto unlock", "autounlock", "khud unlock", "phone khud kholna", "wake screen", "screen jagana", "unlock prompt"), 1, new C5811lb1(false, true), 1, "settings_screen_lock", 128);
        C7954tb1 c7954tb22 = new C7954tb1("theme", "app ka theme / rang", AbstractC6820pM.i("theme", "colour", "color", "rang", "palette", "dark mode", "light mode"), 2, c5009ib1, 1, "settings_theme", 128);
        C7954tb1 c7954tb23 = new C7954tb1("text_size", "app me text ka size", AbstractC6820pM.i("text size", "font size", "text bada", "text chhota", "akshar", "letters size"), 2, c5009ib1, 1, "settings_theme", 128);
        C7954tb1 c7954tb24 = new C7954tb1("user_name", "user ka naam", AbstractC6820pM.i("user name", "mera naam", "my name", "meri naam"), 3, new C5275jb1("set_user_name"), 0, "settings_personal", 160);
        C7954tb1 c7954tb25 = new C7954tb1("driving_mode", "driving mode", AbstractC6820pM.i("driving mode", "driving", "gaadi mode"), 1, new C5275jb1("set_driving_mode"), 0, "settings_maya", 160);
        C7954tb1 c7954tb26 = new C7954tb1("touch_guard", "touch guard / god mode", AbstractC6820pM.i("touch guard", "god mode"), 1, new C5275jb1("set_touch_guard"), 0, "settings_touch_guard", 160);
        C7954tb1 c7954tb27 = new C7954tb1("name_only", "sirf naam lene pe sunna", AbstractC6820pM.i("name only", "naam wala mode", "naam lene pe", "naam lene par", "sirf naam", "naam se bulana", "alexa mode", "name mode"), 1, new C5275jb1("listen_mode"), 0, "settings_behaviour", 160);
        C7954tb1 c7954tb28 = new C7954tb1("listen_mode", "sirf boss ki awaaz sunna", AbstractC6820pM.i("listen mode", "sirf meri suno", "owner only", "sabki suno"), 2, new C5275jb1("set_listen_mode"), 0, "settings_guardian", 160);
        C7954tb1 c7954tb29 = new C7954tb1("country_code", "country code", AbstractC6820pM.i("country code", "dial code", "desh ka code"), 2, new C5275jb1("set_country_code"), 0, "settings_sos", 160);
        C7954tb1 c7954tb30 = new C7954tb1("music", "favourite gaana / music app", AbstractC6820pM.i("favourite song", "favorite song", "music app", "default music", "pasandida gaana"), 3, new C5275jb1("set_music_preferences"), 0, "settings_maya", 160);
        C7954tb1 c7954tb31 = new C7954tb1("message_alerts", "message aane pe batana", AbstractC6820pM.i("message alerts", "message alert", "message batana", "notification alerts"), 1, new C5275jb1("set_message_alerts"), 0, "settings_autoreply", 160);
        C7954tb1 c7954tb32 = new C7954tb1("call_sim", "call kis SIM se", AbstractC6820pM.i("call sim", "sim", "sim card"), 2, new C5275jb1("set_call_sim"), 0, (String) null, 224);
        C7954tb1 c7954tb33 = new C7954tb1("whatsapp_autoreply", "WhatsApp auto-reply", AbstractC6820pM.i("auto reply", "autoreply", "whatsapp auto reply"), 3, new C5275jb1("set_whatsapp_autoreply"), 0, "settings_autoreply", 160);
        C7954tb1 c7954tb34 = new C7954tb1("volume", "phone ka volume", AbstractC6820pM.i("volume", "dheere bolo", "awaaz kam", "awaaz tez", "loud"), 2, new C5275jb1("set_volume"), 0, (String) null, 224);
        C7954tb1 c7954tb35 = new C7954tb1("persona_now", "abhi persona badalna", AbstractC6820pM.i("switch persona", "persona badlo", "venom ko bulao", "friday ko bulao", "jarvis ko bulao"), 2, new C5275jb1("switch_persona"), 0, (String) null, 224);
        C7954tb1 c7954tb36 = new C7954tb1("reels_auto_scroll", "reels auto scroll", AbstractC6820pM.i("reels auto scroll", "auto scroll", "reels"), 1, new C5275jb1("instagram_reels"), 0, "settings_maya", 160);
        C7954tb1 c7954tb37 = new C7954tb1("daily_story", "roz ki story / auto post", AbstractC6820pM.i("daily story", "auto post", "autopost"), 1, new C5275jb1("set_daily_story"), 0, "settings_social", 160);
        C7954tb1 c7954tb38 = new C7954tb1("sos_contacts", "SOS contacts", AbstractC6820pM.i("sos", "sos contacts", "emergency contacts"), 3, new C5275jb1("add_favorite"), 0, "settings_sos", 160);
        C7954tb1 c7954tb39 = new C7954tb1("event_triggers", "phone events pe batana (charging, battery, headphone...)", AbstractC6820pM.i("event trigger", "event triggers", "phone events", "event announcement", "charging wali baat", "charging batana"), 1, new C5275jb1("set_event_trigger"), 0, "event_triggers", 160);
        C7954tb1 c7954tb40 = new C7954tb1("guard_mode", "guard mode (anjaan awaaz pe phone lock)", AbstractC6820pM.i("guard mode", "away mode"), 1, new C5275jb1("arm_guard"), 0, "settings_guardian", 160);
        List listI2 = AbstractC6820pM.i("girlfriend mode", "girlfriend", "gf mode", "romantic", "intimacy", "intense", "adult", "18 plus", "r rated", "secret settings", "nakhre", "jealous");
        C5009ib1 c5009ib2 = C5009ib1.c;
        a = AbstractC6820pM.i(c7954tb1, c7954tb2, c7954tb3, c7954tb4, c7954tb5, c7954tb6, c7954tb7, c7954tb8, c7954tb9, c7954tb10, c7954tb11, c7954tb12, c7954tb13, c7954tb14, c7954tb15, c7954tb16, c7954tb17, c7954tb18, c7954tb19, c7954tb20, c7954tb21, c7954tb22, c7954tb23, c7954tb24, c7954tb25, c7954tb26, c7954tb27, c7954tb28, c7954tb29, c7954tb30, c7954tb31, c7954tb32, c7954tb33, c7954tb34, c7954tb35, c7954tb36, c7954tb37, c7954tb38, c7954tb39, c7954tb40, new C7954tb1("girlfriend_mode", "girlfriend mode / Secret settings", listI2, 1, c5009ib2, 0, "settings_secret", 160), new C7954tb1("user_gender", "user ka gender", AbstractC6820pM.i("gender", "ladka hu", "ladki hu", "male", "female"), 2, c5009ib2, 0, "settings_personal", 160), new C7954tb1("api_keys", "API keys", AbstractC6820pM.i("api key", "gemini key", "key", "keys", "token"), 3, c5009ib2, 0, "settings_personal", 160), new C7954tb1("image_providers", "image providers", AbstractC6820pM.i("image provider", "image providers", "image key", "photo provider"), 2, c5009ib2, 0, "settings_optional", 160), new C7954tb1("face_lock", "face lock", AbstractC6820pM.i("face lock", "chehra lock", "face unlock"), 1, c5009ib2, 0, "settings_face_lock", 160), new C7954tb1("app_lock", "App Lock (Maya app pe lock)", AbstractC6820pM.i("app lock", "applock", "apps lock", "app ka lock"), 1, c5009ib2, 0, "settings_app_lock", 160), new C7954tb1("screen_lock", "pattern / PIN se phone kholna", AbstractC6820pM.i("pattern", "pin", "password", "screen lock", "unlock pattern", "lock credentials"), 3, c5009ib2, 0, "settings_lock_credentials", 160), new C7954tb1("wake_word", "'Hey Maya' wake word", AbstractC6820pM.i("wake word", "hey maya", "hotword", "wakeword"), 1, new C5543kb1("'Hey Maya' hamesha on rehta hai, iska alag switch nahi hai. Band sirf tab hota hai jab Battery saver on ho aur usme 'Hey Maya sunte raho' (battery_saver_wake_word) off ho."), 0, "settings_battery", 160), new C7954tb1("proactive", "khud se baat shuru karna (proactive)", AbstractC6820pM.i("proactive", "khud se baat", "check in"), 1, new C5543kb1("Proactive Maya ab sabke liye band hai aur iska switch hata diya gaya hai."), 0, (String) null, 224), new C7954tb1("earpiece_mode", "earpiece mode", AbstractC6820pM.i("earpiece", "earpiece mode", "kaan wala speaker"), 1, new C5543kb1("Earpiece mode ab app me nahi hai — awaaz speaker pe hi aati hai (headset lagao to usme)."), 0, (String) null, 224), new C7954tb1("incognito", "incognito memory", AbstractC6820pM.i("incognito", "kuch yaad mat rakhna"), 1, new C5543kb1("Incognito ab app me nahi hai. Khud se yaad rakhna band karna ho to memory_auto_save off karo."), 0, (String) null, 224), new C7954tb1("call_ringtone", "call pe ringtone", AbstractC6820pM.i("ringtone", "call ringtone"), 1, new C5543kb1("Call aane pe ringtone hamesha bajti hai, Maya ki announcement ke level pe — ye fixed hai."), 0, (String) null, 224), new C7954tb1("auto_start", "band karne ke baad 'Hey Maya' wapas", AbstractC6820pM.i("auto start", "autostart"), 1, new C5543kb1("Auto start hamesha on hai: notification ka 'Band karo' Maya ko poori tarah band karta hai."), 0, (String) null, 224));
        b = AbstractC6820pM.i("sleep_timer", "sleep timer", "idle sleep", "auto sleep", "standby timer", "sone ka time", "so jane ka time");
        c = B52.i("on", "true", "yes", "haan", "han", "chalu", "chaalu", "enable", "enabled", "start", "1", "lagao", "laga", "jalao", "activate", "active");
        d = B52.i("off", "false", "no", "nahi", "nahin", "mat", "band", "bandh", "disable", "disabled", "stop", "0", "hatao", "hata", "bujhao", "deactivate", "inactive");
        e = AbstractC6820pM.i("chalu karo", "on karo", "on kar do");
        f = AbstractC6820pM.i("band karo", "band kar do", "off karo");
        g = B52.i("list", "all", "list all", "show all");
        h = B52.i("get", "read", "show", "check", "status", "current", "view");
        i = B52.i("set", "change", "update", "switch", "toggle", "edit", "modify", "save");
        j = B52.i("open", "show page", "page", "open page", "goto", "go to", "navigate", "open settings", "open screen", "open setting", "open settings page");
        k = AbstractC6820pM.i(new C6347nb1("normal", AbstractC6820pM.i("normal", "Normal (Maya Swift)", "swift", "maya swift", "default", "normal engine", "normal awaaz", "normal mode")), new C6347nb1("mind", AbstractC6820pM.i("mind", "Maya Mind", "maya mind", "mind mode")), new C6347nb1("soul", AbstractC6820pM.i("soul", "Maya Soul", "maya soul", "conversation mode", "emotion mode")), new C6347nb1("agentic", AbstractC6820pM.i("agentic", "Advanced Agentic", "advanced agentic", "advanced")));
        l = B52.i("male", "man", "boy", "ladka", "ladke", "ladaka", "ladake", "mard", "mardana", "aadmi", "aadami", "purush", "masculine", "gents");
        m = B52.i("female", "woman", "girl", "ladki", "ladaki", "ladakee", "aurat", "mahila", "feminine", "lady", "ladies");
        n = B52.i("next", "another", "other", "different", "new", "change", "changed", "random", "any", "else", "agli", "agla", "dusri", "doosri", "doosaree", "dusra", "doosra", "doosara", "alag", "nayi", "nai", "naya", "naee", "badal", "badlo", "badalo", "badlna", "badalna");
        o = AbstractC6820pM.i("koi aur", "koi bhi", "kuch aur", "aur koi", "koee aur");
        p = AbstractC6820pM.i(AbstractC5016ic3.e(B52.i("sweet", "meethi", "mithi", "meethee", "pyaari", "pyari", "pyara", "pyaara", "cute", "komal", "naram", "gentle", "kyoot"), AbstractC6820pM.i("Gentle", "Warm", "Soft", "Friendly", "Smooth")), AbstractC5016ic3.e(B52.i("soft", "dheemi", "dheema", "halki", "halka", "patli", "patla"), AbstractC6820pM.i("Gentle", "Soft", "Breathy", "Smooth")), AbstractC5016ic3.e(B52.i("bhaari", "bhari", "bharee", "moti", "mota", "deep", "gehri", "gehra", "heavy", "mature", "badi", "bass"), AbstractC6820pM.i("Mature", "Gravelly", "Firm", "Knowledgeable")), AbstractC5016ic3.e(B52.i("young", "youthful", "bachchi", "bachi", "bachcha", "chhoti", "choti", "kid", "child", "teen"), AbstractC6820pM.i("Youthful", "Bright", "Lively", "Excitable")), AbstractC5016ic3.e(B52.i("energetic", "khush", "happy", "upbeat", "masti", "lively", "josh", "excited"), AbstractC6820pM.i("Upbeat", "Lively", "Excitable", "Bright")), AbstractC5016ic3.e(B52.i("serious", "strict", "professional", "firm", "sakht", "formal"), AbstractC6820pM.i("Firm", "Informative", "Even")), AbstractC5016ic3.e(B52.i("calm", "shaant", "shant", "relaxed", "chill", "easy", "aaram"), AbstractC6820pM.i("Easy-going", "Even", "Smooth", "Casual")), AbstractC5016ic3.e(B52.i("warm", "friendly", "dostana"), AbstractC6820pM.i("Warm", "Friendly")), AbstractC5016ic3.e(B52.i("clear", "saaf"), AbstractC6820pM.h("Clear")));
        q = AbstractC6820pM.i(new C6615ob1("settings_maya", "Settings → Maya", AbstractC6820pM.i("maya settings", "maya page", "assistant settings", "language settings")), new C6615ob1("settings_personal", "Settings → Personal", AbstractC6820pM.i("personal", "profile", "personal settings", "gemini key", "api key")), new C6615ob1("settings_secret", "Settings → Secret", AbstractC6820pM.i("secret", "secret settings", "girlfriend", "romantic")), new C6615ob1("settings_appearance", "Settings → Appearance", AbstractC6820pM.i("appearance", "look", "character", "avatar", "wallpaper character")), new C6615ob1("settings_behaviour", "Settings → Behaviour", AbstractC6820pM.i("behaviour", "behavior", "echo guard", "recording mode", "start on boot")), new C6615ob1("settings_typing", "Settings → Typing", AbstractC6820pM.i("typing", "typing settings")), new C6615ob1("settings_theme", "Settings → Theme", AbstractC6820pM.i("theme", "rang", "colour", "color", "font", "text size")), new C6615ob1("settings_battery", "Settings → Battery saver", AbstractC6820pM.i("battery saver", "battery", "power saver")), new C6615ob1("settings_voice_engine", "Settings → Voice engine", AbstractC6820pM.i("voice engine", "engine", "agentic", "advanced agentic", "maya soul", "voice settings", "awaaz settings")), new C6615ob1("settings_guardian", "Settings → Voice Guardian", AbstractC6820pM.i("voice guardian", "guardian", "awaaz pehchan")), new C6615ob1("settings_face_lock", "Settings → Face lock", AbstractC6820pM.h("face lock")), new C6615ob1("settings_app_lock", "Settings → App Lock", AbstractC6820pM.i("app lock", "applock", "apps lock")), new C6615ob1("settings_faces", "Settings → Faces", AbstractC6820pM.i("faces", "chehre", "chehra", "face")), new C6615ob1("settings_sos", "Settings → SOS", AbstractC6820pM.i("sos", "emergency")), new C6615ob1("settings_touch_guard", "Settings → Touch Guard", AbstractC6820pM.i("touch guard", "god mode")), new C6615ob1("permissions", "Settings → Permissions", AbstractC6820pM.i("permissions", "permission", "anumati")), new C6615ob1("settings_accessibility", "Settings → Accessibility", AbstractC6820pM.h("accessibility")), new C6615ob1("settings_backup", "Settings → Backup", AbstractC6820pM.h("backup")), new C6615ob1("settings_connectors", "Settings → Connectors", AbstractC6820pM.i("connectors", "connector", "accounts")), new C6615ob1("settings_skills", "Settings → Skills", AbstractC6820pM.i("skills", "skill")), new C6615ob1("settings_email", "Settings → Email", AbstractC6820pM.i("email", "mail")), new C6615ob1("settings_whatsapp_groups", "Settings → WhatsApp groups & reports", AbstractC6820pM.i("whatsapp groups", "reports", "report", "groups")), new C6615ob1("settings_autoreply", "Settings → Messages & WhatsApp", AbstractC6820pM.i("messages", "message", "auto reply", "message alerts")), new C6615ob1("event_triggers", "Settings → Event triggers", AbstractC6820pM.i("event triggers", "events", "triggers")), new C6615ob1("settings_social", "Settings → Social", AbstractC6820pM.i("social", "instagram", "facebook", "auto post")), new C6615ob1("settings_optional", "Settings → Optional keys", AbstractC6820pM.i("optional", "optional keys", "image providers", "search keys")), new C6615ob1("settings_subagents", "Settings → Sub-agents", AbstractC6820pM.i("sub agents", "subagents", "helper models")), new C6615ob1("settings_screen_lock", "Settings → Screen lock", AbstractC6820pM.i("screen lock", "lock screen")), new C6615ob1("settings_lock_credentials", "Settings → Unlock pattern/PIN", AbstractC6820pM.i("pattern", "pin", "unlock pattern")), new C6615ob1("advanced", "Settings → Advanced", AbstractC6820pM.h("advanced")), new C6615ob1("about", "About", AbstractC6820pM.i("about", "version")), new C6615ob1("privacy", "Privacy policy", AbstractC6820pM.i("privacy", "privacy policy")), new C6615ob1("license", "Licence / plan", AbstractC6820pM.i("license", "licence", "plan", "upgrade", "subscription")), new C6615ob1("notices", "Notices", AbstractC6820pM.i("notices", "notice", "notifications")), new C6615ob1("settings", "Settings", AbstractC6820pM.i("settings", "setting", "settings page")), new C6615ob1("home", "Home", AbstractC6820pM.i("home", "home screen")), new C6615ob1("chat", "Chat", AbstractC6820pM.i("chat", "chats", "baatein")), new C6615ob1("yaadein", "Yaadein (memories)", AbstractC6820pM.i("memories", "memory", "yaadein", "yaadon")), new C6615ob1("my_pictures", "Meri photos", AbstractC6820pM.i("my pictures", "meri photos", "pictures", "photos", "images")), new C6615ob1("documents", "Documents", AbstractC6820pM.i("documents", "document", "docs")), new C6615ob1("code_projects", "Code projects", AbstractC6820pM.i("code", "projects", "websites")), new C6615ob1("maya_rules", "Maya ke rules", AbstractC6820pM.i("rules", "niyam")), new C6615ob1("pc_hub", "PC", AbstractC6820pM.i("pc", "computer", "laptop")), new C6615ob1("markets", "Markets", AbstractC6820pM.i("markets", "market", "stocks")), new C6615ob1("marketing", "Marketing", AbstractC6820pM.i("marketing", "business")), new C6615ob1("vibes", "Vibes", AbstractC6820pM.i("vibes", "vibe")));
    }

    public static boolean a(C7954tb1 c7954tb1) {
        C5009ib1 c5009ib1 = C5009ib1.b;
        G03 g03 = c7954tb1.e;
        return AbstractC2894ag3.b(g03, c5009ib1) || (g03 instanceof C5811lb1) || (g03 instanceof C4741hb1);
    }

    public static C7954tb1 b(String str) {
        Object next;
        String strD = d(str);
        C7954tb1 c7954tb1 = null;
        if (strD.length() == 0) {
            return null;
        }
        List<C7954tb1> list = a;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(d(((C7954tb1) next).a), strD));
        C7954tb1 c7954tb2 = (C7954tb1) next;
        if (c7954tb2 != null) {
            return c7954tb2;
        }
        int length = 0;
        for (C7954tb1 c7954tb3 : list) {
            List listSingletonList = Collections.singletonList(d(c7954tb3.a));
            List list2 = c7954tb3.c;
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(d((String) it2.next()));
            }
            for (String str2 : AbstractC6552oM.c0(arrayList, listSingletonList)) {
                if (str2.length() > length && g(strD, str2)) {
                    length = str2.length();
                    c7954tb1 = c7954tb3;
                }
            }
        }
        return c7954tb1;
    }

    public static C6615ob1 c(String str) {
        Object next;
        String str2;
        String strD = d(str);
        Object obj = null;
        if (strD.length() == 0) {
            return null;
        }
        List<C6615ob1> list = q;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(d(((C6615ob1) next).a), strD));
        C6615ob1 c6615ob1 = (C6615ob1) next;
        if (c6615ob1 != null) {
            return c6615ob1;
        }
        int length = 0;
        C6615ob1 c6615ob2 = null;
        for (C6615ob1 c6615ob3 : list) {
            List list2 = c6615ob3.c;
            ArrayList<String> arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(d((String) it2.next()));
            }
            for (String str3 : arrayList) {
                if (str3.length() > length && g(strD, str3)) {
                    length = str3.length();
                    c6615ob2 = c6615ob3;
                }
            }
        }
        if (c6615ob2 != null) {
            return c6615ob2;
        }
        C7954tb1 c7954tb1B = b(str);
        if (c7954tb1B == null || (str2 = c7954tb1B.g) == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (AbstractC2894ag3.b(((C6615ob1) obj2).a, str2)) {
                obj = obj2;
                break;
            }
        }
        return (C6615ob1) obj;
    }

    public static String d(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        boolean z = true;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = lowerCase.charAt(i2);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
                z = false;
            } else if (!z) {
                sb.append(' ');
                z = true;
            }
        }
        return AbstractC6494o8.l(sb);
    }

    public static ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : a) {
            if (a((C7954tb1) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static N03 f(C7954tb1 c7954tb1, Boolean bool, boolean z) {
        return (z && bool != null && AbstractC2894ag3.b(c7954tb1.h, bool)) ? C8222ub1.e : C8222ub1.d;
    }

    public static boolean g(String str, String str2) {
        return str2.length() > 0 && AbstractC6494o8.q(" ", str2, " ", AbstractC6079mb1.e(" ", str, " "), false);
    }

    public static C6347nb1 h(String str, List list) {
        if (list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (AbstractC2894ag3.b(((C6347nb1) it.next()).a, str)) {
                return (C6347nb1) list.get((i2 + 1) % list.size());
            }
            i2++;
        }
        i2 = -1;
        return (C6347nb1) list.get((i2 + 1) % list.size());
    }

    public static C6347nb1 i(String str, List list, List list2) {
        C6347nb1 c6347nb1;
        Iterator it = list2.iterator();
        do {
            c6347nb1 = null;
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            String strD = d((String) it.next());
            for (Object obj2 : list) {
                C6347nb1 c6347nb2 = (C6347nb1) obj2;
                if (!AbstractC2894ag3.b(c6347nb2.a, str)) {
                    List list3 = c6347nb2.b;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC2894ag3.b(d((String) it2.next()), strD)) {
                                obj = obj2;
                                break;
                            }
                        }
                    }
                }
            }
            c6347nb1 = (C6347nb1) obj;
        } while (c6347nb1 == null);
        return c6347nb1;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:? A[LOOP:0: B:47:0x00a6->B:61:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[LOOP:2: B:25:0x005b->B:67:?, LOOP_END, SYNTHETIC] */
    public static Boolean j(String str) {
        boolean z;
        List list;
        Iterator it;
        List list2;
        Iterator it2;
        boolean z2 = false;
        if (str == null) {
            str = "";
        }
        String strD = d(str);
        if (strD.length() == 0) {
            return null;
        }
        Set setT0 = AbstractC6552oM.t0(AbstractC5868ln2.d0(strD, new char[]{' '}, 0, 6));
        boolean z3 = setT0 instanceof Collection;
        if (z3 && setT0.isEmpty()) {
            list2 = e;
            if (list2 instanceof Collection) {
                it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (g(strD, (String) it2.next())) {
                            z = true;
                        }
                    }
                }
            } else {
                it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (g(strD, (String) it2.next())) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        } else {
            Iterator it3 = setT0.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    list2 = e;
                    if ((list2 instanceof Collection) || !list2.isEmpty()) {
                        it2 = list2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (g(strD, (String) it2.next())) {
                                }
                            }
                        }
                    }
                    z = false;
                } else if (c.contains((String) it3.next())) {
                }
                z = true;
            }
        }
        if (!z3 || !setT0.isEmpty()) {
            Iterator it4 = setT0.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    list = f;
                    if ((list instanceof Collection) || !list.isEmpty()) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (g(strD, (String) it.next())) {
                            }
                        }
                    }
                } else if (d.contains((String) it4.next())) {
                }
                z2 = true;
                break;
            }
        }
        list = f;
        if (list instanceof Collection) {
            it = list.iterator();
            while (it.hasNext()) {
                if (g(strD, (String) it.next())) {
                    z2 = true;
                    break;
                }
            }
        } else {
            it = list.iterator();
            while (it.hasNext()) {
                if (g(strD, (String) it.next())) {
                    z2 = true;
                    break;
                }
            }
        }
        if (z && !z2) {
            return Boolean.TRUE;
        }
        if (!z2 || z) {
            return null;
        }
        return Boolean.FALSE;
    }

    public static AbstractC7686sb1 k(String str, List list) {
        if (str == null) {
            str = "";
        }
        String strD = d(str);
        int length = strD.length();
        C6883pb1 c6883pb1 = C6883pb1.a;
        if (length == 0 || list.isEmpty()) {
            return c6883pb1;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C6347nb1 c6347nb1 = (C6347nb1) obj;
            if (!AbstractC2894ag3.b(d(c6347nb1.a), strD)) {
                List list2 = c6347nb1.b;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (AbstractC2894ag3.b(d((String) it.next()), strD)) {
                        }
                    }
                }
            }
            arrayList.add(obj);
        }
        if (arrayList.size() == 1) {
            return new C7151qb1((C6347nb1) arrayList.get(0));
        }
        if (arrayList.size() > 1) {
            return new C7418rb1(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            C6347nb1 c6347nb2 = (C6347nb1) obj2;
            ArrayList arrayListC0 = AbstractC6552oM.c0(c6347nb2.b, Collections.singletonList(c6347nb2.a));
            ArrayList<String> arrayList3 = new ArrayList(AbstractC7088qM.r(arrayListC0, 10));
            Iterator it2 = arrayListC0.iterator();
            while (it2.hasNext()) {
                arrayList3.add(d((String) it2.next()));
            }
            if (!arrayList3.isEmpty()) {
                for (String str2 : arrayList3) {
                    if (str2.length() >= 3 && (g(strD, str2) || (strD.length() >= 3 && g(str2, strD)))) {
                        arrayList2.add(obj2);
                        break;
                    }
                }
            }
        }
        int size = arrayList2.size();
        if (size != 0) {
            return size != 1 ? new C7418rb1(arrayList2) : new C7151qb1((C6347nb1) arrayList2.get(0));
        }
        return c6883pb1;
    }

    public static N03 l(C7954tb1 c7954tb1, Boolean bool, boolean z, boolean z2, String str) {
        C5009ib1 c5009ib1 = C5009ib1.c;
        G03 g03 = c7954tb1.e;
        if (AbstractC2894ag3.b(g03, c5009ib1)) {
            return C8222ub1.f;
        }
        if (g03 instanceof C5543kb1) {
            return new C9026xb1(((C5543kb1) g03).b);
        }
        if (g03 instanceof C5275jb1) {
            return new C8758wb1(((C5275jb1) g03).b);
        }
        if (g03 instanceof C5811lb1) {
            C5811lb1 c5811lb1 = (C5811lb1) g03;
            if (AbstractC2894ag3.b(bool, Boolean.valueOf(c5811lb1.b))) {
                return f(c7954tb1, bool, z);
            }
            boolean z3 = c5811lb1.c;
            return (z3 && z2 && bool != null) ? f(c7954tb1, bool, z) : new C9294yb1(z3);
        }
        if (!(g03 instanceof C4741hb1)) {
            if (AbstractC2894ag3.b(g03, C5009ib1.b)) {
                return f(c7954tb1, bool, z);
            }
            throw new C6288nN();
        }
        if (str != null) {
            String strD = d(str);
            ((C4741hb1) g03).getClass();
            if (AbstractC2894ag3.b(strD, d("normal"))) {
                return C8222ub1.d;
            }
        }
        ((C4741hb1) g03).getClass();
        return new C8490vb1();
    }

    public static C0008Ab1 m(String str) {
        Object next;
        Map map = AbstractC6392nk2.a;
        if (str == null) {
            str = "";
        }
        Set setT0 = AbstractC6552oM.t0(AbstractC5868ln2.d0(d(AbstractC6392nk2.i(str)), new char[]{' '}, 0, 6));
        Iterator it = p.iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Set set = (Set) ((C5911ly1) next).O;
            Set set2 = setT0;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    if (set.contains((String) it2.next())) {
                        break loop0;
                    }
                }
            }
        }
        C5911ly1 c5911ly1 = (C5911ly1) next;
        if (c5911ly1 != null) {
            return new C0008Ab1((List) c5911ly1.P);
        }
        return null;
    }
}
