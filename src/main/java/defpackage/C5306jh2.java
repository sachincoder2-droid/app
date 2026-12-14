package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: jh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5306jh2 {
    public static final Map a = PU0.g(new C5911ly1("open_profile", "open_profile"), new C5911ly1("profile", "open_profile"), new C5911ly1("open_user", "open_profile"), new C5911ly1("user", "open_profile"), new C5911ly1("visit", "open_profile"), new C5911ly1("view_profile", "open_profile"), new C5911ly1("show_profile", "open_profile"), new C5911ly1("go_to_profile", "open_profile"), new C5911ly1("open_account", "open_profile"), new C5911ly1("search_user", "search_user"), new C5911ly1("search", "search_user"), new C5911ly1("find", "search_user"), new C5911ly1("find_user", "search_user"), new C5911ly1("search_account", "search_user"), new C5911ly1("search_users", "search_user"), new C5911ly1("lookup", "search_user"), new C5911ly1("search_profile", "search_user"), new C5911ly1("find_account", "search_user"), new C5911ly1("find_profile", "search_user"), new C5911ly1("follow", "follow"), new C5911ly1("follow_user", "follow"), new C5911ly1("follow_account", "follow"), new C5911ly1("message", "message"), new C5911ly1("dm", "message"), new C5911ly1("send_message", "message"), new C5911ly1("send_dm", "message"), new C5911ly1("direct_message", "message"), new C5911ly1("msg", "message"), new C5911ly1("send_msg", "message"), new C5911ly1("chat", "message"), new C5911ly1("send", "message"), new C5911ly1("like", "like"), new C5911ly1("like_post", "like"), new C5911ly1("comment", "comment"), new C5911ly1("add_comment", "comment"), new C5911ly1("post_comment", "comment"));
    public static final Map b = PU0.g(new C5911ly1("reels", "open"), new C5911ly1("reel", "open"), new C5911ly1("open_reels", "open"), new C5911ly1("watch_reels", "open"), new C5911ly1("reels_open", "open"), new C5911ly1("open_reel", "open"), new C5911ly1("next_reel", "next"), new C5911ly1("next", "next"), new C5911ly1("previous_reel", "previous"), new C5911ly1("like_reel", "like"), new C5911ly1("comment_reel", "comment"), new C5911ly1("auto_scroll", "auto_scroll_on"));
    public static final Map c = PU0.g(new C5911ly1("open_reels", "open_reels"), new C5911ly1("reels", "open_reels"), new C5911ly1("reel", "open_reels"), new C5911ly1("watch_reels", "open_reels"), new C5911ly1("open_reel", "open_reels"), new C5911ly1("reels_open", "open_reels"), new C5911ly1("next", "next"), new C5911ly1("next_reel", "next"), new C5911ly1("next_post", "next"), new C5911ly1("next_video", "next"), new C5911ly1("scroll", "next"), new C5911ly1("scroll_down", "next"), new C5911ly1("down", "next"), new C5911ly1("agla", "next"), new C5911ly1("agli", "next"), new C5911ly1("like", "like"), new C5911ly1("like_post", "like"), new C5911ly1("like_reel", "like"), new C5911ly1("like_video", "like"));
    public static final Set d = B52.i("message", "messages", "messenger", "dm", "send_message", "chat", "msg", "inbox", "send_msg");
    public static final LQ1 e = new LQ1("[\\s\\-.]+");
    public static final List f = AbstractC6820pM.i("un", "dislike", "disable", "delete", "del", "remove", "cancel", "stop", "block", "report", "hide", "mute", "restrict", "clear", "archive", "undo", "revoke", "withdraw", "reject", "decline");
    public static final List g = AbstractC6820pM.i("follower", "following", "likes", "liked", "liker", "count", "number", "total", "who", "read", "inbox", "stat", "insight", "views", "viewer", "seen", "reach", "analytic", "list", "history", "notification");
    public static final Set h = B52.i("open_profile", "profile", "search_user", "search", "follow", "message", "dm", "like", "comment");
    public static final List i = AbstractC6820pM.i(new C5911ly1("reel", "reels"), new C5911ly1("search", "search_user"), new C5911ly1("find", "search_user"), new C5911ly1("profile", "open_profile"));
    public static final Set j = B52.i("open_reels", "reels", "next", "like");

    public static ArrayList a(String str) {
        List listD0 = AbstractC5868ln2.d0(str, new char[]{'_'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static boolean b(String str) {
        ArrayList<String> arrayListA = a(str);
        if (arrayListA.isEmpty()) {
            return false;
        }
        for (String str2 : arrayListA) {
            List list = g;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC8011tn2.u(str2, (String) it.next(), false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static int c(boolean z, boolean z2, EnumC3968eh2 enumC3968eh2, boolean z3) {
        if (!z) {
            return 1;
        }
        if (!z2) {
            return 2;
        }
        if (enumC3968eh2 == EnumC3968eh2.Q || enumC3968eh2 == EnumC3968eh2.R || enumC3968eh2 == null) {
            return 3;
        }
        return !z3 ? 4 : 5;
    }

    public static String d(int i2, String str, String str2, List list, String str3, int i3) {
        if ((i3 & 4) != 0) {
            str2 = "";
        }
        if ((i3 & 8) != 0) {
            list = Q50.O;
        }
        if ((i3 & 16) != 0) {
            str3 = null;
        }
        int iC = AbstractC0094Ax.C(i2);
        if (iC == 0) {
            return "";
        }
        if (iC == 1) {
            return str3 != null ? AbstractC1329Mu.j(AbstractC0094Ax.n("Is phone pe ", str, " nahi, ", str3, " hai - ye tool sirf asli "), str, " app pe chalta hai. 'Install nahi hai' mat bolna: open_app_by_name(name='", str3, "') karo, phir read_screen_elements + tap_element se kaam karo.") : str.concat(" is phone pe install nahi hai (ya band/disable kiya hua hai). User ko yahi batao; install karna ho to install_app.");
        }
        if (iC == 2) {
            return AbstractC7055qD2.k(str, " phone pe hai, par screen pe nahi aaya - phone ne kholne nahi diya. 'Install nahi hai' mat bolna. Phone lock ho to unlock karne ko kaho, warna user khud ", str, " khol de aur phir dobara bole.");
        }
        if (iC != 3) {
            if (iC == 4) {
                return "";
            }
            throw new C6288nN();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        String strQ = AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList, 12), " | ", null, null, C0653Gg2.S, 30);
        String strE = strQ.length() > 0 ? AbstractC6079mb1.e("Screen pe abhi ye dikh raha hai: ", strQ, ". ") : "";
        StringBuilder sbC = AbstractC2868ab2.c(str, " khula hai, par '", str2, "' is screen pe nahi mila - shayad ", str);
        AbstractC0707Gu0.p(sbC, " me koi aur screen khuli hai (DM, story, comments, settings). ", strE, "go_back se ek-do baar pichhe jao ya read_screen_elements + tap_element se aage badho, phir ye tool dobara. '", str);
        sbC.append(" install nahi hai' bilkul mat bolna - wo khula hai.");
        return sbC.toString();
    }

    public static boolean e(String str) {
        ArrayList<String> arrayListA = a(str);
        if (arrayListA.isEmpty()) {
            return false;
        }
        for (String str2 : arrayListA) {
            List list = f;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC8011tn2.u(str2, (String) it.next(), false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static C4504gh2 f(String str, String str2, String str3, String str4, String str5) {
        if (!AbstractC2894ag3.b(str, "search_user")) {
            return new C4504gh2(str, str2, str3, str4, str5);
        }
        if (str3.length() == 0) {
            str3 = str2;
        }
        return new C4504gh2(str, str2, str3.length() == 0 ? str4 : str3, str4, str5);
    }
}
