package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: kC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5443kC2 {
    public static final Map d;
    public static final YJ1 e;
    public static final Set f;
    public static final Set g;
    public static final Set h;
    public static final List i;
    public static final LinkedHashMap j;
    public static final List k;
    public static final List l;
    public final List a;
    public final boolean b;
    public final int c;

    static {
        new UF0(14);
        d = PU0.g(AbstractC5016ic3.e("whatsapp_send_voice_note", B52.g(B52.i("apni", "awaaz", "bolo", "usko"), B52.i("asks", "by", "goes", "just", "like", "line", "once", "one", "parameter", "person", "see", "short", "speaking", "their", "then", "third"))), AbstractC5016ic3.e("nearby_send", B52.i("video", "nfc", "wi", "fi", "whatsapp", "google", "drive")));
        V50 v50 = V50.O;
        e = new YJ1(2, v50, v50);
        f = B52.i("stop", "close", "cancel", "pause", "start", "open", "play", "read", "show", "list", "tell", "send", "create", "make", "write", "type", "search", "find", "delete", "remove", "erase", "undo", "extract", "add", "insert", "save", "store", "say", "speak", "apply", "run", "set", "get");
        g = B52.i("find_tool", "run_tool");
        h = B52.i("the", "a", "an", "to", "for", "of", "and", "or", "on", "off", "in", "is", "it", "my", "me", "do", "can", "with", "that", "this", "you", "your", "tool", "use", "using", "user", "please", "want", "need", "ka", "ki", "ke", "ko", "se", "pe", "par", "hai", "hain", "kya", "aur", "ya", "mera", "meri", "mere", "tum", "abhi", "bhi", "toh", "jo", "wo", "ye", "yeh", "kar", "karo", "karna", "kro");
        List<C5911ly1> listI = AbstractC6820pM.i(AbstractC5016ic3.e("shatranj", "chess start"), AbstractC5016ic3.e("chaal", "chess move"), AbstractC5016ic3.e("ghoda", "chess move knight"), AbstractC5016ic3.e("wazir", "chess move queen"), AbstractC5016ic3.e("pyada", "chess move pawn"), AbstractC5016ic3.e("haathi", "chess move rook"), AbstractC5016ic3.e("chess", "chess start move"), AbstractC5016ic3.e("saanp", "snakes start snake"), AbstractC5016ic3.e("sanp", "snakes start snake"), AbstractC5016ic3.e("seedhi", "snakes start ladder"), AbstractC5016ic3.e("sidhi", "snakes start ladder"), AbstractC5016ic3.e("snake", "snakes start"), AbstractC5016ic3.e("dice", "snakes ludo roll"), AbstractC5016ic3.e("pasa", "snakes ludo roll"), AbstractC5016ic3.e("dais", "snakes ludo roll"), AbstractC5016ic3.e("goti", "snakes status"), AbstractC5016ic3.e("ludo", "ludo"), AbstractC5016ic3.e("ludu", "ludo"), AbstractC5016ic3.e("carom", "carrom"), AbstractC5016ic3.e("kairam", "carrom"), AbstractC5016ic3.e("keram", "carrom"), AbstractC5016ic3.e("caram", "carrom"), AbstractC5016ic3.e("striker", "carrom"), AbstractC5016ic3.e("batti", "torch light flashlight"), AbstractC5016ic3.e("light", "torch brightness"), AbstractC5016ic3.e("flashlight", "torch flashlight light"), AbstractC5016ic3.e("roshni", "brightness"), AbstractC5016ic3.e("awaaz", "volume sound ringer"), AbstractC5016ic3.e("aawaz", "volume sound ringer"), AbstractC5016ic3.e("volume", "volume sound"), AbstractC5016ic3.e("gaana", "song music"), AbstractC5016ic3.e("gana", "song music"), AbstractC5016ic3.e("music", "song music"), AbstractC5016ic3.e("photo", "photo camera picture"), AbstractC5016ic3.e("tasveer", "photo camera"), AbstractC5016ic3.e("screenshot", "screenshot screen image photo picture file send share"), AbstractC5016ic3.e("dekh", "look see camera watch read scan"), AbstractC5016ic3.e("dikh", "look see camera show visible"), AbstractC5016ic3.e("scan", "scan scanner camera look see read"), AbstractC5016ic3.e("scanner", "scan scanner camera look read"), AbstractC5016ic3.e("saamne", "camera look see front"), AbstractC5016ic3.e("samne", "camera look see front"), AbstractC5016ic3.e("pehchan", "identify recognize camera look"), AbstractC5016ic3.e("chehra", "face"), AbstractC5016ic3.e("chehre", "face"), AbstractC5016ic3.e("chehara", "face"), AbstractC5016ic3.e("chehron", "face"), AbstractC5016ic3.e("shakal", "face"), AbstractC5016ic3.e("shakl", "face"), AbstractC5016ic3.e("folder", "folder"), AbstractC5016ic3.e("album", "album folder photos"), AbstractC5016ic3.e("alag", "separate copy folder"), AbstractC5016ic3.e("sabko", "everyone"), AbstractC5016ic3.e("sabhi", "everyone"), AbstractC5016ic3.e("sabhiko", "everyone"), AbstractC5016ic3.e("video", "video record camera"), AbstractC5016ic3.e("yaad", "remember memory reminder"), AbstractC5016ic3.e("yaad_dilana", "reminder"), AbstractC5016ic3.e("bhool", "forget"), AbstractC5016ic3.e("bhoolo", "forget"), AbstractC5016ic3.e("mausam", "weather"), AbstractC5016ic3.e("jagah", "location place map"), AbstractC5016ic3.e("kahan", "location map"), AbstractC5016ic3.e("raasta", "navigate map"), AbstractC5016ic3.e("call", "call dial phone"), AbstractC5016ic3.e("phone", "call phone"), AbstractC5016ic3.e("kol", "call"), AbstractC5016ic3.e("kaul", "call"), AbstractC5016ic3.e("fon", "call phone"), AbstractC5016ic3.e("vidiyo", "video"), AbstractC5016ic3.e("vidio", "video"), AbstractC5016ic3.e("vhatsep", "whatsapp"), AbstractC5016ic3.e("vhatsaip", "whatsapp"), AbstractC5016ic3.e("vhatsap", "whatsapp"), AbstractC5016ic3.e("votsaip", "whatsapp"), AbstractC5016ic3.e("votsap", "whatsapp"), AbstractC5016ic3.e("vatsap", "whatsapp"), AbstractC5016ic3.e("pisi", "pc computer"), AbstractC5016ic3.e("computer", "pc computer"), AbstractC5016ic3.e("laptop", "pc computer laptop"), AbstractC5016ic3.e("kanpyutar", "pc computer"), AbstractC5016ic3.e("kampyutar", "pc computer"), AbstractC5016ic3.e("dyuet", "duet"), AbstractC5016ic3.e("dvit", "duet"), AbstractC5016ic3.e("dwit", "duet"), AbstractC5016ic3.e("tvit", "duet"), AbstractC5016ic3.e("twit", "duet"), AbstractC5016ic3.e("dvad", "duet"), AbstractC5016ic3.e("aapas", "duet"), AbstractC5016ic3.e("apas", "duet"), AbstractC5016ic3.e("conference", "duet call pc"), AbstractC5016ic3.e("konfrens", "duet call pc"), AbstractC5016ic3.e("kanfrens", "duet call pc"), AbstractC5016ic3.e("konfarens", "duet call pc"), AbstractC5016ic3.e("kanfarens", "duet call pc"), AbstractC5016ic3.e("message", "message sms whatsapp"), AbstractC5016ic3.e("msg", "message sms"), AbstractC5016ic3.e("hatao", "delete remove"), AbstractC5016ic3.e("hata", "delete remove"), AbstractC5016ic3.e("mitao", "delete erase remove"), AbstractC5016ic3.e("mita", "delete erase remove"), AbstractC5016ic3.e("udao", "delete remove"), AbstractC5016ic3.e("delete", "delete remove message clear"), AbstractC5016ic3.e("unsend", "delete message"), AbstractC5016ic3.e("wapas", "delete undo"), AbstractC5016ic3.e("autoreply", "autoreply auto reply chatbot away"), AbstractC5016ic3.e("chatbot", "autoreply auto reply chatbot"), AbstractC5016ic3.e("support", "support summary customer"), AbstractC5016ic3.e("customer", "support summary customer"), AbstractC5016ic3.e("khudse", "auto automatic"), AbstractC5016ic3.e("apneaap", "auto automatic"), AbstractC5016ic3.e("sandesh", "message sms"), AbstractC5016ic3.e("screen", "screen read"), AbstractC5016ic3.e("battery", "battery"), AbstractC5016ic3.e("wifi", "wifi"), AbstractC5016ic3.e("bluetooth", "bluetooth"), AbstractC5016ic3.e("file", "file document"), AbstractC5016ic3.e("document", "document file"), AbstractC5016ic3.e("resume", "resume document cv"), AbstractC5016ic3.e("cv", "resume document"), AbstractC5016ic3.e("biodata", "resume document"), AbstractC5016ic3.e("badal", "change edit"), AbstractC5016ic3.e("badl", "change edit"), AbstractC5016ic3.e("sudhar", "edit fix correct"), AbstractC5016ic3.e("note", "document note"), AbstractC5016ic3.e("paisa", "stock"), AbstractC5016ic3.e("share", "stock share"), AbstractC5016ic3.e("bhav", "price quote stock market"), AbstractC5016ic3.e("daam", "price quote stock"), AbstractC5016ic3.e("keemat", "price quote stock"), AbstractC5016ic3.e("kimat", "price quote stock"), AbstractC5016ic3.e("rate", "price quote rate forex crypto"), AbstractC5016ic3.e("market", "market stock index nifty sensex"), AbstractC5016ic3.e("bazaar", "market stock index"), AbstractC5016ic3.e("bazar", "market stock index"), AbstractC5016ic3.e("nifty", "market index snapshot nifty"), AbstractC5016ic3.e("sensex", "market index snapshot sensex"), AbstractC5016ic3.e("stock", "stock market quote"), AbstractC5016ic3.e("trading", "stock market quote indicators analysis"), AbstractC5016ic3.e("chart", "chart indicators technical trend"), AbstractC5016ic3.e("rsi", "indicators technical rsi"), AbstractC5016ic3.e("crypto", "crypto bitcoin price"), AbstractC5016ic3.e("bitcoin", "crypto bitcoin price"), AbstractC5016ic3.e("dollar", "forex rate currency"), AbstractC5016ic3.e("rupee", "forex rate currency"), AbstractC5016ic3.e("watchlist", "watchlist stock add"), AbstractC5016ic3.e("portfolio", "portfolio holdings profit loss"), AbstractC5016ic3.e("holding", "portfolio holdings"), AbstractC5016ic3.e("munafa", "portfolio profit loss holdings"), AbstractC5016ic3.e("nuksan", "portfolio profit loss holdings"), AbstractC5016ic3.e("profit", "portfolio profit loss holdings"), AbstractC5016ic3.e("alert", "alert price notify watch"), AbstractC5016ic3.e("sona", "sleep"), AbstractC5016ic3.e("neend", "sleep"), AbstractC5016ic3.e("so", "sleep"), AbstractC5016ic3.e("band", "stop off close cancel"), AbstractC5016ic3.e("chalu", "start on play open"), AbstractC5016ic3.e("chalao", "start play open"), AbstractC5016ic3.e("kholo", "open"), AbstractC5016ic3.e("khol", "open"), AbstractC5016ic3.e("padho", "read"), AbstractC5016ic3.e("padh", "read"), AbstractC5016ic3.e("likho", "write type"), AbstractC5016ic3.e("likh", "write type"), AbstractC5016ic3.e("bhejo", "send"), AbstractC5016ic3.e("bhej", "send"), AbstractC5016ic3.e("dhundo", "search find"), AbstractC5016ic3.e("dhund", "search find"), AbstractC5016ic3.e("khojo", "search find"), AbstractC5016ic3.e("banao", "create make"), AbstractC5016ic3.e("bana", "create make"), AbstractC5016ic3.e("setting", "settings"), AbstractC5016ic3.e("ghar", "home smart"), AbstractC5016ic3.e("alarm", "alarm"), AbstractC5016ic3.e("timer", "timer"), AbstractC5016ic3.e("fan", "smart home fan device"), AbstractC5016ic3.e("pankha", "smart home fan device"), AbstractC5016ic3.e("pankhe", "smart home fan device"), AbstractC5016ic3.e("bulb", "smart home light bulb device"), AbstractC5016ic3.e("ac", "smart home ac device"), AbstractC5016ic3.e("tv", "smart home tv device"), AbstractC5016ic3.e("geyser", "smart home geyser device"), AbstractC5016ic3.e("plug", "smart home plug device"), AbstractC5016ic3.e("socket", "smart home plug device"), AbstractC5016ic3.e("appliance", "smart home device"), AbstractC5016ic3.e("rok", "stop pause cancel"), AbstractC5016ic3.e("roko", "stop pause cancel"), AbstractC5016ic3.e("clipboard", "clipboard copy"), AbstractC5016ic3.e("copy", "clipboard copy"), AbstractC5016ic3.e("keyboard", "keyboard keys press shortcut"), AbstractC5016ic3.e("shortcut", "keyboard keys press shortcut"), AbstractC5016ic3.e("ctrl", "keyboard keys press shortcut"), AbstractC5016ic3.e("keys", "keyboard keys press shortcut"), AbstractC5016ic3.e("email", "email compose"), AbstractC5016ic3.e("mail", "email compose"), AbstractC5016ic3.e("gaadi", "driving drive car"), AbstractC5016ic3.e("gadi", "driving drive car"), AbstractC5016ic3.e("drive", "driving"), AbstractC5016ic3.e("lock", "lock device"), AbstractC5016ic3.e("skill", "skill"), AbstractC5016ic3.e("macro", "macro task"), AbstractC5016ic3.e("chhu", "touch guard"), AbstractC5016ic3.e("chhuye", "touch guard"), AbstractC5016ic3.e("chhuega", "touch guard"), AbstractC5016ic3.e("chhuegi", "touch guard"), AbstractC5016ic3.e("chua", "touch guard"), AbstractC5016ic3.e("chue", "touch guard"), AbstractC5016ic3.e("chuega", "touch guard"), AbstractC5016ic3.e("chuye", "touch guard"), AbstractC5016ic3.e("task", "macro task agent"), AbstractC5016ic3.e("repo", "repository github repo code project"), AbstractC5016ic3.e("repository", "repository github repo project"), AbstractC5016ic3.e("git", "github git repo commit branch push"), AbstractC5016ic3.e("github", "github repo issue commit branch pull request"), AbstractC5016ic3.e("commit", "commit github push code change"), AbstractC5016ic3.e("branch", "branch github git checkout"), AbstractC5016ic3.e("push", "push commit github upload"), AbstractC5016ic3.e("pull", "pull request github pr merge review"), AbstractC5016ic3.e("pr", "pull request github merge review"), AbstractC5016ic3.e("merge", "merge pull request github branch"), AbstractC5016ic3.e("issue", "issue github bug ticket"), AbstractC5016ic3.e("bug", "issue bug github fix"), AbstractC5016ic3.e("clone", "clone download repo github local"), AbstractC5016ic3.e("build", "build actions ci github workflow"), AbstractC5016ic3.e("ci", "build actions ci github workflow"), AbstractC5016ic3.e("log", "log actions build error"), AbstractC5016ic3.e("code", "code github repo file edit"), AbstractC5016ic3.e("diff", "diff compare commit changes"), AbstractC5016ic3.e("release", "release tag github version"), AbstractC5016ic3.e("gist", "gist github snippet share"), AbstractC5016ic3.e("termux", "termux shell command terminal linux"), AbstractC5016ic3.e("terminal", "termux shell command terminal"), AbstractC5016ic3.e("shell", "termux shell command bash"), AbstractC5016ic3.e("command", "termux shell command run terminal"), AbstractC5016ic3.e("bash", "termux shell command bash script"), AbstractC5016ic3.e("linux", "termux linux ubuntu shell"), AbstractC5016ic3.e("ubuntu", "ubuntu termux proot linux"), AbstractC5016ic3.e("pkg", "termux package install pkg"), AbstractC5016ic3.e("apt", "ubuntu apt package install"), AbstractC5016ic3.e("install", "install app"), AbstractC5016ic3.e("instal", "install app"), AbstractC5016ic3.e("instol", "install app"), AbstractC5016ic3.e("inastol", "install app"), AbstractC5016ic3.e("inastal", "install app"), AbstractC5016ic3.e("uninstall", "uninstall app remove"), AbstractC5016ic3.e("uninstal", "uninstall app remove"), AbstractC5016ic3.e("aninstal", "uninstall app remove"), AbstractC5016ic3.e("hermes", "hermes agent termux install run"), AbstractC5016ic3.e("openclaw", "openclaw agent termux install gateway"), AbstractC5016ic3.e("claw", "openclaw agent termux"), AbstractC5016ic3.e("script", "script shell termux file run"), AbstractC5016ic3.e("output", "output read more scroll log termux"), AbstractC5016ic3.e("scroll", "read more output page scroll"), AbstractC5016ic3.e("research", "research deep study investigate"), AbstractC5016ic3.e("khoj", "research search find"), AbstractC5016ic3.e("padhai", "research study whiteboard"), AbstractC5016ic3.e("study", "study whiteboard teach"), AbstractC5016ic3.e("samjhao", "whiteboard teach explain"), AbstractC5016ic3.e("board", "whiteboard draw"), AbstractC5016ic3.e("whiteboard", "whiteboard draw teach"), AbstractC5016ic3.e("image", "image generate picture draw"), AbstractC5016ic3.e("banwao", "generate create make"), AbstractC5016ic3.e("drawing", "image draw generate"), AbstractC5016ic3.e("chitra", "image picture draw"), AbstractC5016ic3.e("poster", "image generate picture quote"), AbstractC5016ic3.e("wallpaper", "wallpaper set"), AbstractC5016ic3.e("wallpapers", "wallpaper set"), AbstractC5016ic3.e("walpaper", "wallpaper set"), AbstractC5016ic3.e("quote", "quote image poster text generate"), AbstractC5016ic3.e("quotes", "quote image poster text generate"), AbstractC5016ic3.e("shayari", "quote image poster text generate"), AbstractC5016ic3.e("suvichar", "quote poster story"), AbstractC5016ic3.e("bhagwan", "story quote poster"), AbstractC5016ic3.e("caption", "caption quote text social content create post"), AbstractC5016ic3.e("daily", "daily story schedule social post"), AbstractC5016ic3.e("roz", "daily story schedule social roz"), AbstractC5016ic3.e("schedule", "schedule post social later"), AbstractC5016ic3.e("idea", "idea suggest story caption social"), AbstractC5016ic3.e("suggest", "suggest idea story caption"), AbstractC5016ic3.e("translate", "translate language"), AbstractC5016ic3.e("paste", "clipboard paste write"), AbstractC5016ic3.e("recent", "recents apps open"), AbstractC5016ic3.e("recents", "recents apps open"), AbstractC5016ic3.e("talkback", "settings accessibility open"), AbstractC5016ic3.e("focus", "settings do not disturb silent"), AbstractC5016ic3.e("dnd", "settings do not disturb silent"), AbstractC5016ic3.e("disturb", "settings do not disturb silent"), AbstractC5016ic3.e("anuvad", "translate language"), AbstractC5016ic3.e("aage", "next skip"), AbstractC5016ic3.e("peeche", "previous back"), AbstractC5016ic3.e("speed", "internet speed web search"), AbstractC5016ic3.e("anuvaad", "translate language"), AbstractC5016ic3.e("matlab", "translate meaning"), AbstractC5016ic3.e("bhasha", "translate language"), AbstractC5016ic3.e("news", "news headlines"), AbstractC5016ic3.e("khabar", "news headlines"), AbstractC5016ic3.e("samachar", "news headlines"), AbstractC5016ic3.e("link", "url page read"), AbstractC5016ic3.e("url", "url page read"), AbstractC5016ic3.e("website", "url page read website"), AbstractC5016ic3.e("bhar", "fill form web"), AbstractC5016ic3.e("bharo", "fill form web"), AbstractC5016ic3.e("form", "form fill web"), AbstractC5016ic3.e("jalao", "torch light on"), AbstractC5016ic3.e("jala", "torch light on"), AbstractC5016ic3.e("bujhao", "torch light off"), AbstractC5016ic3.e("bujha", "off stop"), AbstractC5016ic3.e("lagao", "set apply start"), AbstractC5016ic3.e("laga", "set apply start"), AbstractC5016ic3.e("dikhao", "show read list"), AbstractC5016ic3.e("dikha", "show read list"), AbstractC5016ic3.e("batao", "read get tell"), AbstractC5016ic3.e("bata", "read get tell"), AbstractC5016ic3.e("batana", "announce announcement notify event trigger reminder message alerts"), AbstractC5016ic3.e("jab", "announce announcement event trigger reminder alerts"), AbstractC5016ic3.e("trigger", "event trigger announce announcement"), AbstractC5016ic3.e("chala", "start play open"), AbstractC5016ic3.e("khola", "open"), AbstractC5016ic3.e("bheja", "send"), AbstractC5016ic3.e("banaya", "create make"), AbstractC5016ic3.e("nikalo", "get read extract"), AbstractC5016ic3.e("nikal", "get read extract"), AbstractC5016ic3.e("daalo", "add write insert"), AbstractC5016ic3.e("daal", "add write insert"), AbstractC5016ic3.e("rakho", "save store remember"), AbstractC5016ic3.e("rakh", "save store remember"), AbstractC5016ic3.e("bolo", "say speak read"), AbstractC5016ic3.e("sunao", "read play say"), AbstractC5016ic3.e("mute", "silent ringer volume"), AbstractC5016ic3.e("silent", "silent ringer volume"), AbstractC5016ic3.e("unmute", "ringer volume"), AbstractC5016ic3.e("vibrate", "ringer vibrate"), AbstractC5016ic3.e("dim", "brightness"), AbstractC5016ic3.e("snap", "photo camera screenshot"), AbstractC5016ic3.e("selfie", "photo camera"), AbstractC5016ic3.e("remind", "reminder alarm"), AbstractC5016ic3.e("reminder", "reminder alarm"), AbstractC5016ic3.e("meeting", "calendar event"), AbstractC5016ic3.e("calendar", "calendar event"), AbstractC5016ic3.e("event", "calendar event trigger announcement"), AbstractC5016ic3.e("contact", "contact phone number save"), AbstractC5016ic3.e("number", "contact phone number"), AbstractC5016ic3.e("record", "record macro screen"), AbstractC5016ic3.e("post", "post social instagram facebook"), AbstractC5016ic3.e("reel", "reel instagram video post"), AbstractC5016ic3.e("reels", "reel reels instagram"), AbstractC5016ic3.e("agli", "next"), AbstractC5016ic3.e("agla", "next"), AbstractC5016ic3.e("pichhli", "previous"), AbstractC5016ic3.e("pichli", "previous"), AbstractC5016ic3.e("pichla", "previous"), AbstractC5016ic3.e("story", "story instagram post quote image poster"), AbstractC5016ic3.e("cancel", "stop cancel remove"), AbstractC5016ic3.e("airplane", "airplane flight mode"), AbstractC5016ic3.e("flight", "airplane flight mode"), AbstractC5016ic3.e("hotspot", "hotspot tethering"), AbstractC5016ic3.e("torch", "torch flashlight light"), AbstractC5016ic3.e("marketing", "marketing plan campaign business content"), AbstractC5016ic3.e("prachar", "marketing plan campaign business"), AbstractC5016ic3.e("campaign", "marketing plan campaign"), AbstractC5016ic3.e("leads", "leads lead"), AbstractC5016ic3.e("lead", "lead leads"), AbstractC5016ic3.e("badhau", "marketing plan campaign"), AbstractC5016ic3.e("badhana", "marketing plan campaign"), AbstractC5016ic3.e("badhao", "marketing plan campaign"), AbstractC5016ic3.e("grow", "marketing plan campaign"), AbstractC5016ic3.e("enquiry", "lead leads manage"), AbstractC5016ic3.e("inquiry", "lead leads manage"), AbstractC5016ic3.e("followup", "followup lead"), AbstractC5016ic3.e("followups", "followup lead"), AbstractC5016ic3.e("templates", "template message"), AbstractC5016ic3.e("grahak", "marketing customers audience business"), AbstractC5016ic3.e("customers", "marketing audience business"), AbstractC5016ic3.e("business", "business profile marketing"), AbstractC5016ic3.e("dukaan", "business profile marketing"), AbstractC5016ic3.e("dukan", "business profile marketing"), AbstractC5016ic3.e("brand", "business profile marketing"), AbstractC5016ic3.e("branding", "business profile marketing"), AbstractC5016ic3.e("carousel", "carousel content create slide"), AbstractC5016ic3.e("hashtag", "hashtags content create post"), AbstractC5016ic3.e("hashtags", "hashtags content create post"), AbstractC5016ic3.e("hook", "hook content create reel"), AbstractC5016ic3.e("repurpose", "repurpose content create"), AbstractC5016ic3.e("approve", "approved content calendar status"), AbstractC5016ic3.e("publish", "publish content post"), AbstractC5016ic3.e("keywords", "keyword research"), AbstractC5016ic3.e("competitors", "competitor research"), AbstractC5016ic3.e("competition", "competitor research"), AbstractC5016ic3.e("trends", "trend research"), AbstractC5016ic3.e("trending", "trend research"), AbstractC5016ic3.e("ranking", "seo audit keyword"), AbstractC5016ic3.e("rank", "seo audit keyword"), AbstractC5016ic3.e("hisaab", "kpi numbers dashboard"), AbstractC5016ic3.e("hisab", "kpi numbers dashboard"), AbstractC5016ic3.e("kharcha", "kpi spend numbers"), AbstractC5016ic3.e("kharch", "kpi spend numbers"), AbstractC5016ic3.e("cpl", "kpi cost lead"), AbstractC5016ic3.e("roi", "kpi numbers dashboard"), AbstractC5016ic3.e("zapier", "webhook n8n workflow"), AbstractC5016ic3.e("csv", "kpi numbers import marketing"), AbstractC5016ic3.e("export", "kpi numbers import marketing"), AbstractC5016ic3.e("sheet", "kpi numbers import marketing"), AbstractC5016ic3.e("report", "kpi numbers marketing"), AbstractC5016ic3.e("update", "version"), AbstractC5016ic3.e("apdet", "update version"), AbstractC5016ic3.e("apadet", "update version"), AbstractC5016ic3.e("version", "update version maya"), AbstractC5016ic3.e("license", "licence"), AbstractC5016ic3.e("lisens", "licence"), AbstractC5016ic3.e("laisens", "licence"), AbstractC5016ic3.e("laisans", "licence"), AbstractC5016ic3.e("subscription", "licence status"), AbstractC5016ic3.e("validity", "licence status"), AbstractC5016ic3.e("expiry", "licence status"), AbstractC5016ic3.e("premium", "licence"), AbstractC5016ic3.e("promax", "licence"), AbstractC5016ic3.e("space", "storage"), AbstractC5016ic3.e("gb", "storage"), AbstractC5016ic3.e("block", "block number"), AbstractC5016ic3.e("blok", "block number"), AbstractC5016ic3.e("spam", "block number spam"), AbstractC5016ic3.e("missed", "call history missed"), AbstractC5016ic3.e("speaker", "speaker call loudspeaker"), AbstractC5016ic3.e("loudspeaker", "speaker call"), AbstractC5016ic3.e("spikar", "speaker call"), AbstractC5016ic3.e("earpiece", "speaker call earpiece"), AbstractC5016ic3.e("aninstol", "uninstall app remove"), AbstractC5016ic3.e("volapepar", "wallpaper set"), AbstractC5016ic3.e("valapepar", "wallpaper set"), AbstractC5016ic3.e("storej", "storage"), AbstractC5016ic3.e("histri", "history call"), AbstractC5016ic3.e("stetas", "status"));
        i = listI;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C5911ly1 c5911ly1 : listI) {
            String str = (String) c5911ly1.O;
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add((String) c5911ly1.P);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(PU0.f(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC8159uM.u(AbstractC5868ln2.d0((String) it.next(), new char[]{' '}, 0, 6), arrayList2);
            }
            linkedHashMap2.put(key, AbstractC6552oM.Q(AbstractC6552oM.C(arrayList2), " ", null, null, null, 62));
        }
        j = linkedHashMap2;
        k = AbstractC6820pM.i(AbstractC5016ic3.e("chess sikha", "chess lesson"), AbstractC5016ic3.e("chess seekh", "chess lesson"), AbstractC5016ic3.e("chess kaise", "chess lesson"), AbstractC5016ic3.e("shatranj sikha", "chess lesson"), AbstractC5016ic3.e("agla lesson", "chess lesson"), AbstractC5016ic3.e("meri jagah", "play move for me"), AbstractC5016ic3.e("tu chal", "play move for me"), AbstractC5016ic3.e("tum chal", "play move for me"), AbstractC5016ic3.e("kya chalu", "play suggest chess hint"), AbstractC5016ic3.e("jagah phenk", "snakes roll"), AbstractC5016ic3.e("kaun aage", "snakes status"), AbstractC5016ic3.e("game band", "snakes quit"), AbstractC5016ic3.e("dost ko bula", "play invite friend"), AbstractC5016ic3.e("game pe bula", "play invite friend"), AbstractC5016ic3.e("khelne bula", "play invite friend"), AbstractC5016ic3.e("invite accept", "play answer invite"), AbstractC5016ic3.e("dost online", "play friends"), AbstractC5016ic3.e("ludo ke liye bula", "play invite friend"), AbstractC5016ic3.e("carrom ke liye bula", "play invite friend"), AbstractC5016ic3.e("chess ke liye bula", "play invite friend"), AbstractC5016ic3.e("online kisi se", "play find match"), AbstractC5016ic3.e("random log", "play find match"), AbstractC5016ic3.e("random match", "play find match"), AbstractC5016ic3.e("random khiladi", "play find match"), AbstractC5016ic3.e("anjaan log", "play find match"), AbstractC5016ic3.e("ludo khel", "ludo start"), AbstractC5016ic3.e("ludo laga", "ludo start"), AbstractC5016ic3.e("ludo shuru", "ludo start"), AbstractC5016ic3.e("ludo chalu", "ludo start"), AbstractC5016ic3.e("ludo ho jaye", "ludo start"), AbstractC5016ic3.e("ek ludo", "ludo start"), AbstractC5016ic3.e("loodo khel", "ludo start"), AbstractC5016ic3.e("goti chal", "ludo move chalao"), AbstractC5016ic3.e("goti nikal", "ludo move chalao"), AbstractC5016ic3.e("goti bahar", "ludo move chalao"), AbstractC5016ic3.e("goti aage", "ludo move chalao"), AbstractC5016ic3.e("goti kaat", "ludo move chalao"), AbstractC5016ic3.e("goti maar", "ludo move chalao"), AbstractC5016ic3.e("wali goti", "ludo move chalao"), AbstractC5016ic3.e("laal goti", "ludo move chalao"), AbstractC5016ic3.e("lal goti", "ludo move chalao"), AbstractC5016ic3.e("hari goti", "ludo move chalao"), AbstractC5016ic3.e("hara goti", "ludo move chalao"), AbstractC5016ic3.e("peeli goti", "ludo move chalao"), AbstractC5016ic3.e("pili goti", "ludo move chalao"), AbstractC5016ic3.e("neeli goti", "ludo move chalao"), AbstractC5016ic3.e("nili goti", "ludo move chalao"), AbstractC5016ic3.e("pehli goti", "ludo move chalao"), AbstractC5016ic3.e("pahli goti", "ludo move chalao"), AbstractC5016ic3.e("dusri goti", "ludo move chalao"), AbstractC5016ic3.e("doosri goti", "ludo move chalao"), AbstractC5016ic3.e("teesri goti", "ludo move chalao"), AbstractC5016ic3.e("tisri goti", "ludo move chalao"), AbstractC5016ic3.e("chauthi goti", "ludo move chalao"), AbstractC5016ic3.e("chothi goti", "ludo move chalao"), AbstractC5016ic3.e("nayi goti", "ludo move chalao"), AbstractC5016ic3.e("nai goti", "ludo move chalao"), AbstractC5016ic3.e("gotee chal", "ludo move chalao"), AbstractC5016ic3.e("gotee nikal", "ludo move chalao"), AbstractC5016ic3.e("lal gotee", "ludo move chalao"), AbstractC5016ic3.e("goti ghar", "ludo status"), AbstractC5016ic3.e("gotiyan kahan", "ludo status"), AbstractC5016ic3.e("ludo band", "ludo quit"), AbstractC5016ic3.e("ludo chhod", "ludo quit"), AbstractC5016ic3.e("ludo khatam", "ludo quit"), AbstractC5016ic3.e("carrom khel", "carrom start"), AbstractC5016ic3.e("carrom laga", "carrom start"), AbstractC5016ic3.e("carrom shuru", "carrom start"), AbstractC5016ic3.e("carrom ho jaye", "carrom start"), AbstractC5016ic3.e("ek carrom", "carrom start"), AbstractC5016ic3.e("kairam khel", "carrom start"), AbstractC5016ic3.e("carom khel", "carrom start"), AbstractC5016ic3.e("keram khel", "carrom start"), AbstractC5016ic3.e("caram khel", "carrom start"), AbstractC5016ic3.e("shot bata", "carrom suggest"), AbstractC5016ic3.e("achha shot", "carrom suggest"), AbstractC5016ic3.e("kahan se maar", "carrom suggest"), AbstractC5016ic3.e("jagah shot", "carrom play for me"), AbstractC5016ic3.e("shot maar de", "carrom play for me"), AbstractC5016ic3.e("shot maar do", "carrom play for me"), AbstractC5016ic3.e("tum maaro", "carrom play for me"), AbstractC5016ic3.e("queen kiski", "carrom status"), AbstractC5016ic3.e("carrom ka score", "carrom status"), AbstractC5016ic3.e("carrom score", "carrom status"), AbstractC5016ic3.e("carrom band", "carrom resign"), AbstractC5016ic3.e("carrom chhod", "carrom resign"), AbstractC5016ic3.e("jo jo hai", "everyone"), AbstractC5016ic3.e("jisme jo", "everyone"), AbstractC5016ic3.e("jo jo log", "everyone"), AbstractC5016ic3.e("sab ko", "everyone"), AbstractC5016ic3.e("sab log", "everyone"), AbstractC5016ic3.e("sabhi ko", "everyone"), AbstractC5016ic3.e("dono maya", "duet"), AbstractC5016ic3.e("donon maya", "duet"), AbstractC5016ic3.e("dono maayaa", "duet"), AbstractC5016ic3.e("donon maayaa", "duet"), AbstractC5016ic3.e("tum dono", "duet"), AbstractC5016ic3.e("tum donon", "duet"), AbstractC5016ic3.e("maya se mila", "duet"), AbstractC5016ic3.e("maya ko mila", "duet"), AbstractC5016ic3.e("maayaa se mila", "duet"), AbstractC5016ic3.e("maayaa ko mila", "duet"), AbstractC5016ic3.e("ek dusre se", "duet"), AbstractC5016ic3.e("ek doosre se", "duet"), AbstractC5016ic3.e("pee see", "pc"), AbstractC5016ic3.e("pi si", "pc"), AbstractC5016ic3.e("pc pe call", "my"), AbstractC5016ic3.e("pc par call", "my"), AbstractC5016ic3.e("pc ko call", "my"), AbstractC5016ic3.e("pc pe kol", "my"), AbstractC5016ic3.e("pc ko kol", "my"), AbstractC5016ic3.e("peesee pe kol", "my"), AbstractC5016ic3.e("peesee par kol", "my"), AbstractC5016ic3.e("peesee ko kol", "my"), AbstractC5016ic3.e("computer pe call", "my"), AbstractC5016ic3.e("computer par call", "my"), AbstractC5016ic3.e("computer ko call", "my"), AbstractC5016ic3.e("maya se baat kara", "my"), AbstractC5016ic3.e("maya se baat karva", "my"), AbstractC5016ic3.e("maya se baat karwa", "my"), AbstractC5016ic3.e("maayaa se baat kara", "my"), AbstractC5016ic3.e("god mod", "touch guard"), AbstractC5016ic3.e("phone chori", "touch guard"), AbstractC5016ic3.e("mobile chori", "touch guard"), AbstractC5016ic3.e("phone ki rakhwali", "touch guard"), AbstractC5016ic3.e("phone pe nazar", "touch guard"), AbstractC5016ic3.e("phone pe nigrani", "touch guard"), AbstractC5016ic3.e("kisne mera phone utha", "touch guard report"), AbstractC5016ic3.e("kisne phone utha", "touch guard report"), AbstractC5016ic3.e("mera phone kisne utha", "touch guard report"), AbstractC5016ic3.e("phone kisne utha", "touch guard report"), AbstractC5016ic3.e("kisne mera mobile utha", "touch guard report"), AbstractC5016ic3.e("mobile kisne utha", "touch guard report"), AbstractC5016ic3.e("kisne mera phone chhu", "touch guard report"), AbstractC5016ic3.e("mera phone kisne chhu", "touch guard report"), AbstractC5016ic3.e("phone kisne chhu", "touch guard report"), AbstractC5016ic3.e("kisne mera phone chu", "touch guard report"), AbstractC5016ic3.e("darwaze pe", "watchman mode"), AbstractC5016ic3.e("darwaze par", "watchman mode"), AbstractC5016ic3.e("darwaza dekh", "watchman mode"), AbstractC5016ic3.e("darwaze pe nazar", "watchman mode"), AbstractC5016ic3.e("koi aaye to", "watchman mode"), AbstractC5016ic3.e("koi aye to", "watchman mode"), AbstractC5016ic3.e("koi aata hai to", "watchman mode"), AbstractC5016ic3.e("koi aata to", "watchman mode"), AbstractC5016ic3.e("kaun aaya", "watchman mode"), AbstractC5016ic3.e("kaun aya", "watchman mode"), AbstractC5016ic3.e("kaun kaun aaya", "watchman mode"), AbstractC5016ic3.e("ghar ki nigrani", "watchman mode"), AbstractC5016ic3.e("ghar pe nazar", "watchman mode"), AbstractC5016ic3.e("ghar par nazar", "watchman mode"), AbstractC5016ic3.e("ghar ki rakhwali", "watchman mode"), AbstractC5016ic3.e("kamre pe nazar", "watchman mode"), AbstractC5016ic3.e("status laga", "story quote poster image"), AbstractC5016ic3.e("status daal", "story quote poster image"), AbstractC5016ic3.e("status pe", "story quote poster image"), AbstractC5016ic3.e("status par", "story quote poster image"), AbstractC5016ic3.e("status me", "story quote poster image"), AbstractC5016ic3.e("status bana", "story quote poster image"), AbstractC5016ic3.e("status ke liye", "story quote poster image"), AbstractC5016ic3.e("whatsapp status", "story quote poster image"), AbstractC5016ic3.e("mera plan", "licence status"), AbstractC5016ic3.e("meri plan", "licence status"), AbstractC5016ic3.e("plan kya", "licence status"), AbstractC5016ic3.e("kaunsa plan", "licence status"), AbstractC5016ic3.e("konsa plan", "licence status"), AbstractC5016ic3.e("plan kab", "licence status"), AbstractC5016ic3.e("pro max", "licence status"), AbstractC5016ic3.e("mera status", "licence status"), AbstractC5016ic3.e("status kya", "licence status"), AbstractC5016ic3.e("free minute", "licence status"), AbstractC5016ic3.e("minute bache", "licence status"), AbstractC5016ic3.e("minutes bache", "licence status"), AbstractC5016ic3.e("minute bacha", "licence status"), AbstractC5016ic3.e("minutes bacha", "licence status"), AbstractC5016ic3.e("phone ki memory", "storage status"), AbstractC5016ic3.e("phone memory", "storage status"), AbstractC5016ic3.e("memory full", "storage status"), AbstractC5016ic3.e("memory kitni", "storage status"), AbstractC5016ic3.e("memory bachi", "storage status"), AbstractC5016ic3.e("memory khali", "storage status"), AbstractC5016ic3.e("jagah nahi", "storage status"), AbstractC5016ic3.e("jagah kitni", "storage status"), AbstractC5016ic3.e("jagah bachi", "storage status"), AbstractC5016ic3.e("jagah khali", "storage status"), AbstractC5016ic3.e("jagah full", "storage status"), AbstractC5016ic3.e("app update", "maya check update"), AbstractC5016ic3.e("app ka update", "maya check update"), AbstractC5016ic3.e("maya update", "maya check update"), AbstractC5016ic3.e("maya ka update", "maya check update"), AbstractC5016ic3.e("update aaya", "maya check update"), AbstractC5016ic3.e("update hai kya", "maya check update"), AbstractC5016ic3.e("naya update", "maya check update"), AbstractC5016ic3.e("naya version", "maya check update"), AbstractC5016ic3.e("latest version", "maya check update"), AbstractC5016ic3.e("apni setting", "maya settings"), AbstractC5016ic3.e("teri setting", "maya settings"), AbstractC5016ic3.e("tumhari setting", "maya settings"), AbstractC5016ic3.e("maya ki setting", "maya settings"), AbstractC5016ic3.e("maya ka setting", "maya settings"), AbstractC5016ic3.e("app ki setting", "maya settings"), AbstractC5016ic3.e("app ka setting", "maya settings"), AbstractC5016ic3.e("setting badal", "maya settings change"), AbstractC5016ic3.e("setting change", "maya settings change"), AbstractC5016ic3.e("setting chalu", "maya settings"), AbstractC5016ic3.e("awaaz badal", "maya settings voice"), AbstractC5016ic3.e("aawaz badal", "maya settings voice"), AbstractC5016ic3.e("awaz badal", "maya settings voice"), AbstractC5016ic3.e("voice badal", "maya settings voice"), AbstractC5016ic3.e("voice change", "maya settings voice"), AbstractC5016ic3.e("apni awaaz", "maya settings voice"), AbstractC5016ic3.e("teri awaaz", "maya settings voice"), AbstractC5016ic3.e("tumhari awaaz", "maya settings voice"), AbstractC5016ic3.e("dusri awaaz", "maya settings voice"), AbstractC5016ic3.e("doosri awaaz", "maya settings voice"), AbstractC5016ic3.e("language badal", "maya settings language"), AbstractC5016ic3.e("bhasha badal", "maya settings language"), AbstractC5016ic3.e("language change", "maya settings language"), AbstractC5016ic3.e("theme badal", "maya settings theme"), AbstractC5016ic3.e("rang badal", "maya settings theme"), AbstractC5016ic3.e("dark mode", "maya settings theme"), AbstractC5016ic3.e("light mode", "maya settings theme"), AbstractC5016ic3.e("text bada", "maya settings theme text size"), AbstractC5016ic3.e("text chhota", "maya settings theme text size"), AbstractC5016ic3.e("battery saver", "maya settings battery saver"), AbstractC5016ic3.e("wake word", "maya settings wake word"), AbstractC5016ic3.e("hey maya band", "maya settings wake word battery saver"), AbstractC5016ic3.e("voice note bhej", "voice note whatsapp send"), AbstractC5016ic3.e("voice note send", "voice note whatsapp send"), AbstractC5016ic3.e("voice message bhej", "voice note whatsapp send"), AbstractC5016ic3.e("voice message send", "voice note whatsapp send"), AbstractC5016ic3.e("voice msg bhej", "voice note whatsapp send"), AbstractC5016ic3.e("voice me bhej", "voice note whatsapp send"), AbstractC5016ic3.e("vois not bhej", "voice note whatsapp send"), AbstractC5016ic3.e("vois maisej bhej", "voice note whatsapp send"), AbstractC5016ic3.e("awaaz me bhej", "voice note whatsapp send"), AbstractC5016ic3.e("aawaz me bhej", "voice note whatsapp send"), AbstractC5016ic3.e("awaz me bhej", "voice note whatsapp send"), AbstractC5016ic3.e("awaaz mein bhej", "voice note whatsapp send"), AbstractC5016ic3.e("aavaaj me bhej", "voice note whatsapp send"), AbstractC5016ic3.e("apni awaaz me bhej", "voice note whatsapp send"), AbstractC5016ic3.e("bol ke bhej", "voice note whatsapp send"), AbstractC5016ic3.e("bolke bhej", "voice note whatsapp send"), AbstractC5016ic3.e("bol kar bhej", "voice note whatsapp send"), AbstractC5016ic3.e("record karke bhej", "voice note whatsapp send"), AbstractC5016ic3.e("audio bhej", "voice note whatsapp send"), AbstractC5016ic3.e("audio message", "voice note whatsapp send"), AbstractC5016ic3.e("sleep timer", "maya settings sleep timer"), AbstractC5016ic3.e("typing speed", "maya settings typing"), AbstractC5016ic3.e("maya ka page", "maya settings open page"), AbstractC5016ic3.e("settings ka page", "maya settings open page"), AbstractC5016ic3.e("download app", "install app"), AbstractC5016ic3.e("download an app", "install app"), AbstractC5016ic3.e("download the app", "install app"), AbstractC5016ic3.e("download a game", "install app"), AbstractC5016ic3.e("download game", "install app"), AbstractC5016ic3.e("app download", "install app"), AbstractC5016ic3.e("game download", "install app"), AbstractC5016ic3.e("play store", "install app"), AbstractC5016ic3.e("playstore", "install app"), AbstractC5016ic3.e("ple stor", "install app"), AbstractC5016ic3.e("aip daunalod", "install app"), AbstractC5016ic3.e("gem daunalod", "install app"), AbstractC5016ic3.e("aip ko daunalod", "install app"), AbstractC5016ic3.e("gem ko daunalod", "install app"), AbstractC5016ic3.e("change voice", "maya settings voice"), AbstractC5016ic3.e("change your voice", "maya settings voice"), AbstractC5016ic3.e("change the voice", "maya settings voice"), AbstractC5016ic3.e("change my voice", "maya settings voice"), AbstractC5016ic3.e("change maya", "maya settings"), AbstractC5016ic3.e("switch voice", "maya settings voice"), AbstractC5016ic3.e("voice pitch", "maya settings voice"), AbstractC5016ic3.e("voice tone", "maya settings voice"), AbstractC5016ic3.e("male voice", "maya settings voice persona switch"), AbstractC5016ic3.e("female voice", "maya settings voice persona switch"), AbstractC5016ic3.e("voice to male", "maya settings voice persona switch"), AbstractC5016ic3.e("voice to female", "maya settings voice persona switch"), AbstractC5016ic3.e("assistant name", "maya settings assistant"), AbstractC5016ic3.e("assistant nickname", "maya settings assistant"), AbstractC5016ic3.e("assistant display name", "maya settings assistant"), AbstractC5016ic3.e("assistant ka naam", "maya settings assistant"), AbstractC5016ic3.e("your name", "maya settings assistant"), AbstractC5016ic3.e("rename assistant", "maya settings assistant"), AbstractC5016ic3.e("rename maya", "maya settings assistant"), AbstractC5016ic3.e("rename yourself", "maya settings assistant"), AbstractC5016ic3.e("tumhara naam", "maya settings assistant"), AbstractC5016ic3.e("tera naam", "maya settings assistant"), AbstractC5016ic3.e("aapka naam", "maya settings assistant"), AbstractC5016ic3.e("apna naam", "maya settings assistant"), AbstractC5016ic3.e("maya ka naam", "maya settings assistant"), AbstractC5016ic3.e("tumhara nam", "maya settings assistant"), AbstractC5016ic3.e("tera nam", "maya settings assistant"), AbstractC5016ic3.e("aapaka nam", "maya settings assistant"), AbstractC5016ic3.e("apana nam", "maya settings assistant"), AbstractC5016ic3.e("aavaj badal", "maya settings voice"), AbstractC5016ic3.e("aavaj chenj", "maya settings voice"), AbstractC5016ic3.e("awaaz change", "maya settings voice"), AbstractC5016ic3.e("vois chenj", "maya settings voice"), AbstractC5016ic3.e("vois badal", "maya settings voice"), AbstractC5016ic3.e("apanee aavaj", "maya settings voice"), AbstractC5016ic3.e("tumharee aavaj", "maya settings voice"), AbstractC5016ic3.e("teree aavaj", "maya settings voice"), AbstractC5016ic3.e("ladke ki awaaz", "maya settings voice persona switch"), AbstractC5016ic3.e("ladki ki awaaz", "maya settings voice persona switch"), AbstractC5016ic3.e("ladake kee aavaj", "maya settings voice persona switch"), AbstractC5016ic3.e("update resume", "update document"), AbstractC5016ic3.e("update the resume", "update document"), AbstractC5016ic3.e("update my resume", "update document"), AbstractC5016ic3.e("edit resume", "update document"), AbstractC5016ic3.e("edit the resume", "update document"), AbstractC5016ic3.e("edit my resume", "update document"), AbstractC5016ic3.e("change resume", "update document"), AbstractC5016ic3.e("change the resume", "update document"), AbstractC5016ic3.e("modify resume", "update document"), AbstractC5016ic3.e("add to resume", "update document"), AbstractC5016ic3.e("add to the resume", "update document"), AbstractC5016ic3.e("add to my resume", "update document"), AbstractC5016ic3.e("update cv", "update document"), AbstractC5016ic3.e("edit cv", "update document"), AbstractC5016ic3.e("update document", "update document"), AbstractC5016ic3.e("update the document", "update document"), AbstractC5016ic3.e("edit document", "update document"), AbstractC5016ic3.e("edit the document", "update document"), AbstractC5016ic3.e("modify document", "update document"), AbstractC5016ic3.e("change document", "update document"), AbstractC5016ic3.e("change the document", "update document"), AbstractC5016ic3.e("add to document", "update document"), AbstractC5016ic3.e("add to the document", "update document"), AbstractC5016ic3.e("resume update", "update document"), AbstractC5016ic3.e("resume edit", "update document"), AbstractC5016ic3.e("resume badal", "update document"), AbstractC5016ic3.e("resume sudhar", "update document"), AbstractC5016ic3.e("resume change", "update document"), AbstractC5016ic3.e("resume me add", "update document"), AbstractC5016ic3.e("resume me jod", "update document"), AbstractC5016ic3.e("resume me daal", "update document"), AbstractC5016ic3.e("cv update", "update document"), AbstractC5016ic3.e("cv me jod", "update document"), AbstractC5016ic3.e("cv me add", "update document"), AbstractC5016ic3.e("biodata me jod", "update document"), AbstractC5016ic3.e("document update", "update document"), AbstractC5016ic3.e("document edit", "update document"), AbstractC5016ic3.e("document badal", "update document"), AbstractC5016ic3.e("document sudhar", "update document"), AbstractC5016ic3.e("document me jod", "update document"), AbstractC5016ic3.e("document me add", "update document"), AbstractC5016ic3.e("document me daal", "update document"), AbstractC5016ic3.e("paas wale phone", "nearby send"), AbstractC5016ic3.e("paas wala phone", "nearby send"), AbstractC5016ic3.e("pas wale phone", "nearby send"), AbstractC5016ic3.e("tap karke bhej", "nearby send"), AbstractC5016ic3.e("tap kar ke bhej", "nearby send"), AbstractC5016ic3.e("tap to send", "nearby send"), AbstractC5016ic3.e("nfc se bhej", "nearby send"), AbstractC5016ic3.e("nfc se send", "nearby send"), AbstractC5016ic3.e("via nfc", "nearby send"), AbstractC5016ic3.e("chhua ke bhej", "nearby send"), AbstractC5016ic3.e("chhu ke bhej", "nearby send"), AbstractC5016ic3.e("chua ke bhej", "nearby send"), AbstractC5016ic3.e("chhuakar bhej", "nearby send"), AbstractC5016ic3.e("touch karke bhej", "nearby send"), AbstractC5016ic3.e("quick share", "nearby send"), AbstractC5016ic3.e("quickshare", "nearby send"), AbstractC5016ic3.e("nearby share", "nearby send"), AbstractC5016ic3.e("dusre phone me", "nearby send"), AbstractC5016ic3.e("dusre phone pe", "nearby send"), AbstractC5016ic3.e("doosre phone me", "nearby send"), AbstractC5016ic3.e("doosre phone pe", "nearby send"), AbstractC5016ic3.e("dusre mobile me", "nearby send"), AbstractC5016ic3.e("to another phone", "nearby send"), AbstractC5016ic3.e("to other phone", "nearby send"), AbstractC5016ic3.e("to the other phone", "nearby send"), AbstractC5016ic3.e("phone to phone", "nearby send"));
        l = AbstractC6820pM.i("karna", "karke", "karo", "kar", "dijiye", "dena", "diya", "deti", "dete", "raha", "rahi", "rahe", "liya", "lena", "do", "na", "ne", "ta", "ti", "te", "ya", "o", "a", "e");
    }

    public C5443kC2(JSONArray jSONArray) {
        JSONObject jSONObjectOptJSONObject;
        Set setT0;
        C3348cO0 c3348cO0 = new C3348cO0();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject2 != null) {
                String strOptString = jSONObjectOptJSONObject2.optString("name");
                if (!AbstractC8011tn2.o(strOptString) && !g.contains(strOptString)) {
                    String string = AbstractC5868ln2.s0(jSONObjectOptJSONObject2.optString("description").replace('\n', ' ')).toString();
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("parameters");
                    Set set = V50.O;
                    String strI = "";
                    if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("properties")) != null) {
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("required");
                        if (jSONArrayOptJSONArray != null) {
                            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                            YB0 it = zb0O.iterator();
                            while (it.Q) {
                                arrayList.add(jSONArrayOptJSONArray.optString(it.a()));
                            }
                            setT0 = AbstractC6552oM.t0(arrayList);
                        } else {
                            setT0 = set;
                        }
                        strI = Z42.i(Z42.d(jSONObjectOptJSONObject.keys()), ", ", new C1587Pg1(jSONObjectOptJSONObject, setT0, 1), 30);
                    }
                    Set setU = UF0.u(strOptString + " " + string);
                    Set set2 = (Set) d.get(strOptString);
                    c3348cO0.add(new C4105fC2(strOptString, string, strI, B52.e(setU, set2 != null ? set2 : set)));
                }
            }
        }
        C3348cO0 c3348cO0C = AbstractC6820pM.c(c3348cO0);
        this.a = c3348cO0C;
        this.b = true;
        this.c = 6;
        int iF = PU0.f(AbstractC7088qM.r(c3348cO0C, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF < 16 ? 16 : iF);
        ListIterator listIterator = c3348cO0C.listIterator(0);
        while (true) {
            C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
            if (!c2042Tq0.hasNext()) {
                return;
            }
            Object next = c2042Tq0.next();
            linkedHashMap.put(((C4105fC2) next).a, next);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    public static final C4909iC2 a(C5443kC2 c5443kC2, C4105fC2 c4105fC2, C7131qW2 c7131qW2) {
        Set set;
        int i2;
        int i3;
        c5443kC2.getClass();
        List listD0 = AbstractC5868ln2.d0(c4105fC2.a, new char[]{'_'}, 0, 6);
        Iterator it = ((Set) c7131qW2.P).iterator();
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        while (true) {
            boolean zHasNext = it.hasNext();
            set = c4105fC2.d;
            if (!zHasNext) {
                break;
            }
            String str = (String) it.next();
            if (listD0.contains(str)) {
                i3 = 10;
            } else if (str.length() >= 3 && !listD0.isEmpty()) {
                Iterator it2 = listD0.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (AbstractC8011tn2.u((String) it2.next(), str, false)) {
                            i3 = 6;
                        }
                    } else if (set.contains(str)) {
                        i3 = 4;
                    } else {
                        i3 = 0;
                    }
                }
            } else if (set.contains(str)) {
                i3 = 4;
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                i5++;
            }
            if (i3 >= 6) {
                z = true;
            }
            i4 += i3;
        }
        for (String str2 : (Set) c7131qW2.Q) {
            boolean zContains = f.contains(str2);
            if (listD0.contains(str2)) {
                i2 = zContains ? 3 : 6;
            } else {
                if (str2.length() >= 3 && !listD0.isEmpty()) {
                    Iterator it3 = listD0.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (AbstractC8011tn2.u((String) it3.next(), str2, false)) {
                            }
                        }
                    }
                }
                i2 = set.contains(str2) ? 1 : 0;
            }
            if (i2 >= 6) {
                z = true;
            }
            i4 += i2;
        }
        return new C4909iC2(i4, i5, z);
    }

    public static C4373gC2 b(C5443kC2 c5443kC2, String str) {
        c5443kC2.getClass();
        List listF = c5443kC2.f(str, 8, c5443kC2.b);
        if (!listF.isEmpty()) {
            Iterator it = listF.iterator();
            while (it.hasNext()) {
                if (((C4641hC2) it.next()).c) {
                    ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listF, 10));
                    Iterator it2 = listF.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((C4641hC2) it2.next()).a);
                    }
                    return new C4373gC2(arrayList, false);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listF, 10));
        Iterator it3 = listF.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((C4641hC2) it3.next()).a);
        }
        ArrayList arrayListC0 = AbstractC6552oM.c0(c5443kC2.e(8, str), arrayList2);
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayListC0) {
            if (hashSet.add(((C4105fC2) obj).a)) {
                arrayList3.add(obj);
            }
        }
        List listL0 = AbstractC6552oM.l0(arrayList3, 8);
        return new C4373gC2(listL0, !listL0.isEmpty());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006b  */
    public static Set g(Set set, YJ1 yj1, boolean z) {
        String str;
        if (!(!((Set) yj1.P).isEmpty())) {
            return set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (AbstractC4774hi.a.contains(str2) || AbstractC4774hi.e.contains(str2)) {
                str = null;
            } else {
                C3208br2 c3208br2 = AbstractC4774hi.f;
                if (((Map) c3208br2.getValue()).containsKey(AbstractC4774hi.a(str2))) {
                    String strA = AbstractC4774hi.a(str2);
                    str = ((Set) AbstractC4774hi.d.getValue()).contains(strA) ? "messenger" : (String) ((Map) c3208br2.getValue()).get(strA);
                } else {
                    str = null;
                }
            }
            if (str != null) {
                str2 = str;
            }
            linkedHashSet.add(str2);
        }
        return B52.g(linkedHashSet, z ? (Set) yj1.Q : V50.O);
    }

    public final ArrayList c(int i2, YJ1 yj1, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0) {
        List<C4105fC2> list = this.a;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        for (C4105fC2 c4105fC2 : list) {
            C4909iC2 c4909iC2 = (C4909iC2) interfaceC0139Bi0.k(c4105fC2);
            if ((!((Set) yj1.P).isEmpty()) && c4909iC2.a > 0) {
                Set set = AbstractC4774hi.a;
                int iC = AbstractC0094Ax.C(AbstractC4774hi.d(c4105fC2.a, yj1));
                if (iC != 0 && iC != 1) {
                    if (iC != 2) {
                        if (iC != 3) {
                            throw new C6288nN();
                        }
                        c4909iC2 = new C4909iC2(0, 0, false);
                    } else if (z) {
                        c4909iC2 = new C4909iC2(c4909iC2.a + this.c, c4909iC2.b, c4909iC2.c);
                    }
                }
            }
            arrayList.add(new C5911ly1(c4105fC2, c4909iC2));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((C4909iC2) ((C5911ly1) obj).P).a > 0) {
                arrayList2.add(obj);
            }
        }
        List<C5911ly1> listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList2, new C4861i22(new C4861i22(new C4861i22(new O92(13), 7), 5), 6)), i2);
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(listL0, 10));
        for (C5911ly1 c5911ly1 : listL0) {
            C4105fC2 c4105fC3 = (C4105fC2) c5911ly1.O;
            C4909iC2 c4909iC3 = (C4909iC2) c5911ly1.P;
            arrayList3.add(new C4641hC2(c4105fC3, c4909iC3.a, c4909iC3.c));
        }
        return arrayList3;
    }

    public final ArrayList d(int i2, String str) {
        List<C4641hC2> listF = f(str, i2, this.b);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listF, 10));
        for (C4641hC2 c4641hC2 : listF) {
            arrayList.add(new C5911ly1(c4641hC2.a, Integer.valueOf(c4641hC2.b)));
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((C4105fC2) ((C5911ly1) it.next()).O);
        }
        return arrayList2;
    }

    public final List e(int i2, String str) {
        YJ1 yj1C = this.b ? AbstractC4774hi.c(str) : e;
        Set setG = g(UF0.u(str), yj1C, true);
        Q50 q50 = Q50.O;
        LinkedHashSet linkedHashSetG = B52.g(setG, (Set) UF0.p(setG, q50).Q);
        ArrayList arrayList = new ArrayList();
        Iterator it = setG.iterator();
        while (it.hasNext()) {
            AbstractC8159uM.u(UF0.r((String) it.next()), arrayList);
        }
        LinkedHashSet linkedHashSetG2 = B52.g(B52.g(linkedHashSetG, arrayList), UF0.k(str));
        if (linkedHashSetG2.isEmpty()) {
            return q50;
        }
        ArrayList arrayListC = c(i2, yj1C, true, new C2080Tz2(5, this, linkedHashSetG2));
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayListC, 10));
        Iterator it2 = arrayListC.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C4641hC2) it2.next()).a);
        }
        return arrayList2;
    }

    public final List f(String str, int i2, boolean z) {
        YJ1 yj1C = z ? AbstractC4774hi.c(str) : e;
        C7131qW2 c7131qW2P = UF0.p(g(UF0.u(str), yj1C, true), UF0.k(str));
        return (((Set) c7131qW2P.P).isEmpty() && ((Set) c7131qW2P.Q).isEmpty()) ? Q50.O : c(i2, yj1C, true, new C5175jC2(this, c7131qW2P, 1));
    }
}
