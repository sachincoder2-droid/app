package defpackage;

import android.content.Context;
import android.os.Build;
import java.io.File;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class AP1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AP1(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((AP1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new AP1(interfaceC4174fU, this.T, this.S);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws InterruptedException {
        C9036xd1 c9036xd1C;
        Gg3.i(obj);
        Set set = AbstractC8173uP1.a;
        String string = AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(this.S).toString(), '\"', '\'', '`')).toString();
        int length = string.length();
        Xf3 c7102qP1 = C7369rP1.a;
        if (length != 0) {
            if (AbstractC6089md1.b(string)) {
                c7102qP1 = new C7905tP1(string);
            } else if (AbstractC8011tn2.u(string, "content://", false)) {
                c7102qP1 = new C6566oP1(string);
            } else if (AbstractC6089md1.c(string)) {
                String strE = AbstractC6089md1.e(string);
                c7102qP1 = strE != null ? new C7637sP1(strE) : new C6834pP1(string);
            } else if (!AbstractC8173uP1.a(string)) {
                String string2 = AbstractC5868ln2.s0(AbstractC5868ln2.j0(string, '/', string)).toString();
                if (string2.length() != 0 && !AbstractC8173uP1.a(string2)) {
                    c7102qP1 = new C7102qP1(string2);
                }
            }
        }
        if (c7102qP1 instanceof C7905tP1) {
            StringBuilder sb = new StringBuilder("'");
            String str = ((C7905tP1) c7102qP1).a;
            return new EP1(AbstractC1329Mu.j(sb, str, "' Termux ke private folder me hai — use sirf Termux khol sakta hai, Instagram ya Facebook nahi. Pehle termux_run se video ko internal storage me copy karo (jaise: cp ", str, " /sdcard/Maya/), phir post_to_social ko us naye path ke saath dobara chalao."), "needs_input");
        }
        if (c7102qP1 instanceof C6834pP1) {
            return new EP1(NK.h(new StringBuilder("'"), ((C6834pP1) c7102qP1).a, "' phone ke internal storage ka path nahi hai — reel sirf /sdcard (internal storage) ke andar ki video se ban sakti hai. Video ko wahan copy karke uska path do."), "needs_input");
        }
        ZP1 zp1 = ZP1.i;
        int i = Build.VERSION.SDK_INT;
        Context context = this.T;
        if (i < 34 ? i < 33 ? AbstractC4986iW.d(context, "android.permission.READ_EXTERNAL_STORAGE") != 0 : AbstractC4986iW.d(context, "android.permission.READ_MEDIA_VIDEO") != 0 : !(AbstractC4986iW.d(context, "android.permission.READ_MEDIA_VIDEO") == 0 || AbstractC4986iW.d(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0)) {
            return new EP1("Gallery/files ki permission OFF hai (Maya app ki Settings → Advanced → Permissions → 'Gallery aur files' → Allow karo), phir main video dhoondh ke reel daal dungi.", "needs_permission");
        }
        C9304yd1 c9304yd1 = new C9304yd1(context);
        if (c7102qP1 instanceof C7637sP1) {
            String str2 = ((C7637sP1) c7102qP1).a;
            c9036xd1C = c9304yd1.e(str2);
            if (c9036xd1C == null) {
                return new EP1(AbstractC6079mb1.e("Is path pe koi video nahi mili: ", str2, " — naam aur folder dobara check karo (find_files ya termux_run se ls kar sakti ho). Kuch post nahi kiya."), "not_found");
            }
        } else if (c7102qP1 instanceof C6566oP1) {
            String str3 = ((C6566oP1) c7102qP1).a;
            c9036xd1C = c9304yd1.e(str3);
            if (c9036xd1C == null) {
                return new EP1(AbstractC6079mb1.e("Is path pe koi video nahi mili: ", str3, " — naam aur folder dobara check karo (find_files ya termux_run se ls kar sakti ho). Kuch post nahi kiya."), "not_found");
            }
        } else {
            boolean z = c7102qP1 instanceof C7102qP1;
            EnumC8768wd1 enumC8768wd1 = EnumC8768wd1.P;
            if (z) {
                String str4 = ((C7102qP1) c7102qP1).a;
                c9036xd1C = c9304yd1.c(str4, enumC8768wd1);
                if (c9036xd1C == null) {
                    return new EP1(AbstractC6079mb1.e("'", str4, "' naam ki koi video gallery ya storage me nahi mili. Poora path do (jaise Maya/clip.mp4) ya find_files se sahi naam dekh lo. Kuch post nahi kiya."), "not_found");
                }
            } else {
                c9036xd1C = c9304yd1.c("", enumC8768wd1);
                if (c9036xd1C == null) {
                    return new EP1("Phone me koi video mili hi nahi — reel kis se banaun? Kuch post nahi kiya.", "not_found");
                }
            }
        }
        String strD = c9036xd1C.d;
        boolean zU = AbstractC8011tn2.u(strD, "video/", false);
        String str5 = c9036xd1C.a;
        if (!zU && !AbstractC8011tn2.u(AbstractC6089md1.d(str5), "video/", false)) {
            return new EP1(AbstractC6079mb1.f("'", str5, "' video nahi hai (", strD, ") — reel sirf video se banti hai. Photo ke liye post_photo_to_social use karo."), "needs_input");
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("SOCIAL reel video found by=".concat(c7102qP1.getClass().getSimpleName().toLowerCase(Locale.ROOT)));
        if (!AbstractC8011tn2.u(strD, "video/", false)) {
            strD = AbstractC8011tn2.u(AbstractC6089md1.d(str5), "video/", false) ? AbstractC6089md1.d(str5) : "video/mp4";
        }
        return new FP1(new IP1(c9036xd1C.b, str5, strD), c7102qP1);
    }
}
