package defpackage;

import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: yq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9361yq0 {
    public static final Map a;
    public static final Set b;
    public static final Set c;
    public static final LQ1 d;
    public static final LQ1 e;

    static {
        Boolean bool = Boolean.TRUE;
        a = PU0.g(new C5911ly1("android-app-banao", bool), new C5911ly1("app-icon-images", bool));
        b = Collections.singleton("termux_run");
        c = B52.i("termux_run", "termux_status", "termux_read_more", "termux_find_in_output", "termux_read_file", "termux_setup_recipe", "termux_list_recipes", "termux_install_package", "generate_image", "get_image_setup", "search_web", "read_url", "get_current_time");
        d = new LQ1("(?:/sdcard|/storage/emulated/0)/[\\w./-]*\\.apk(?![\\w])");
        e = new LQ1("(?:\\b(?:bash|sh|zsh|source)\\s+|(?:^|[\\s;&|(])\\.\\s+|\\./)(?:[\\w~./-]*/)?hunter\\.sh\\b|hunter\\.sh\\b[^|;&]*\\|\\s*(?:bash|sh|zsh)\\b");
    }

    public static String a(String str, String str2) {
        if (str.equals("termux_setup_recipe")) {
            if (AbstractC8011tn2.u(AbstractC5868ln2.s0(str2).toString().toLowerCase(Locale.ROOT).replace('_', '-').replace(' ', '-'), "hunter", false)) {
                return "Ye user se naam poochta hai aur uske type karne ka intezaar karta hai (hunter.sh). Background worker ke liye koi type nahi karega, isliye ye yahan nahi chalega. Android app ke liye playbook wala setup chalao (termux_setup_recipe name='android', ya android-setup.sh). User ne hunter.sh khud maanga ho to done, success=false, needs_user=true ke saath usse kaho ki Terminal page pe khud chalaye.";
            }
        } else if (str.equals("termux_run") && e.a(str2)) {
            return "Ye user se naam poochta hai aur uske type karne ka intezaar karta hai (hunter.sh). Background worker ke liye koi type nahi karega, isliye ye yahan nahi chalega. Android app ke liye playbook wala setup chalao (termux_setup_recipe name='android', ya android-setup.sh). User ne hunter.sh khud maanga ho to done, success=false, needs_user=true ke saath usse kaho ki Terminal page pe khud chalaye.";
        }
        return null;
    }
}
