package defpackage;

import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: uc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8227uc1 {
    public static final List a;
    public static final F91 b;

    static {
        F91 f91 = new F91("midnight", "Midnight", "The original. Calm near-black blue, one clear accent.", R.string.shell_theme_palette_midnight, R.string.shell_theme_palette_midnight_blurb, Qh3.d(4278915104L), Qh3.d(4279310375L), Qh3.d(4279573551L), Qh3.d(4279903031L), Qh3.d(4280693581L), Qh3.d(4283399423L), Qh3.d(4285442303L), Qh3.d(4294937088L), Qh3.d(4280468830L), Qh3.d(4293870660L), Qh3.d(4294507260L), Qh3.d(4287931320L), Qh3.d(4284773515L), Qh3.d(4279047204L), false);
        F91 f92 = new F91("obsidian", "Obsidian", "Neutral greys, one cold accent. The most restrained option.", R.string.shell_theme_palette_obsidian, R.string.shell_theme_palette_obsidian_blurb, Qh3.d(4278848012L), Qh3.d(4279242771L), Qh3.d(4279505944L), Qh3.d(4280032289L), Qh3.d(4281019187L), Qh3.d(4285430783L), Qh3.d(4288324607L), Qh3.d(4292911152L), Qh3.d(4282364543L), Qh3.d(4292891232L), Qh3.d(4294243574L), Qh3.d(4288453800L), Qh3.d(4285164150L), Qh3.d(4278979599L), false);
        F91 f93 = new F91("nocturne", "Nocturne", "Deep indigo with a violet accent. Warmer, still quiet.", R.string.shell_theme_palette_nocturne, R.string.shell_theme_palette_nocturne_blurb, Qh3.d(4278979096L), Qh3.d(4279373602L), Qh3.d(4279702058L), Qh3.d(4280227894L), Qh3.d(4281477710L), Qh3.d(4287323382L), Qh3.d(4289170426L), Qh3.d(4294286859L), Qh3.d(4281652121L), Qh3.d(4294472049L), Qh3.d(4294374399L), Qh3.d(4288648384L), Qh3.d(4285424528L), Qh3.d(4279110428L), false);
        F91 f94 = new F91("ember", "Ember", "Warm carbon and amber. High contrast, reads well at night.", R.string.shell_theme_palette_ember, R.string.shell_theme_palette_ember_blurb, Qh3.d(4279176459L), Qh3.d(4279636752L), Qh3.d(4279965460L), Qh3.d(4280557081L), Qh3.d(4282003498L), Qh3.d(4294942533L), Qh3.d(4294951019L), Qh3.d(4294946848L), Qh3.d(4283096704L), Qh3.d(4294071631L), Qh3.d(4294637298L), Qh3.d(4289766038L), Qh3.d(4286345061L), Qh3.d(4279373837L), false);
        F91 f95 = new F91("abyss", "Abyss", "Deep teal and cyan. Cool, clinical, very dark.", R.string.shell_theme_palette_abyss, R.string.shell_theme_palette_abyss_blurb, Qh3.d(4278587924L), Qh3.d(4278852126L), Qh3.d(4279116070L), Qh3.d(4279511857L), Qh3.d(4280303688L), Qh3.d(4281193663L), Qh3.d(4284410580L), Qh3.d(4294688548L), Qh3.d(4281652121L), Qh3.d(4294668677L), Qh3.d(4293917433L), Qh3.d(4287408556L), Qh3.d(4284447615L), Qh3.d(4278720026L), false);
        F91 f96 = new F91("rosewood", "Rosewood", "Warm plum and rose. The softest of the dark themes.", R.string.shell_theme_palette_rosewood, R.string.shell_theme_palette_rosewood_blurb, Qh3.d(4279503376L), Qh3.d(4280028951L), Qh3.d(4280423196L), Qh3.d(4281080100L), Qh3.d(4282722360L), Qh3.d(4294668677L), Qh3.d(4294812847L), Qh3.d(4294286859L), Qh3.d(4281652121L), Qh3.d(4293870660L), Qh3.d(4294833399L), Qh3.d(4290222758L), Qh3.d(4287064438L), Qh3.d(4279700498L), false);
        F91 f97 = new F91("daylight", "Daylight", "Light background. Every screen was designed dark, so expect rough edges.", R.string.shell_theme_palette_daylight, R.string.shell_theme_palette_daylight_blurb, Qh3.d(4294375418L), Qh3.d(4294967295L), Qh3.d(4294967295L), Qh3.d(4293980919L), Qh3.d(4292665834L), Qh3.d(4280640491L), Qh3.d(4282090230L), Qh3.d(4290930442L), Qh3.d(4279599165L), Qh3.d(4292617766L), Qh3.d(4279179050L), Qh3.d(4284180086L), Qh3.d(4288325044L), Qh3.d(4293915126L), true);
        long j = NH.a;
        F91 f98 = new F91("clay_navy", "Clay Navy", "Deep navy, neon blue, puffy 3D clay tiles.", R.string.shell_theme_palette_clay, R.string.shell_theme_palette_clay_blurb, j, Qh3.d(4279771210L), Qh3.d(4280759135L), Qh3.d(4281417331L), Qh3.d(4281022315L), NH.h, NH.d, Qh3.d(4294947934L), NH.e, Qh3.d(4294929290L), NH.b, NH.c, Qh3.d(4285233320L), j, false);
        long j2 = JH.a;
        F91 f99 = new F91("clay_day", "Clay Day", "Soft blue-white, blue items, puffy 3D clay tiles.", R.string.shell_theme_palette_clay_day, R.string.shell_theme_palette_clay_day_blurb, j2, Qh3.d(4292074994L), Qh3.d(4294507263L), Qh3.d(4294967295L), Qh3.d(4291022568L), JH.h, JH.d, Qh3.d(4292901632L), JH.e, Qh3.d(4292425310L), JH.b, JH.c, Qh3.d(4288325060L), j2, true);
        a = AbstractC6820pM.i(f98, f99, f91, f92, f93, f94, f95, f96, f97);
        b = f99;
    }

    public static F91 a(String str) {
        Object next;
        Iterator it = a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((F91) next).a, str));
        F91 f91 = (F91) next;
        return f91 == null ? b : f91;
    }
}
