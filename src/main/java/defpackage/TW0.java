package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class TW0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TW0(C5359ju1 c5359ju1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1) {
        super(0);
        this.P = 12;
        this.Q = c5359ju1;
        this.S = interfaceC0035Ai0;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object value;
        ArrayList arrayList;
        String strN;
        C8824wq c8824wq;
        Object nu1;
        switch (this.P) {
            case 0:
                GD0 gd0 = MayaForegroundService.T5;
                GD0.E((Context) this.Q, AbstractC6079mb1.e("content calendar me \"", ((XS) this.R).b(), "\" wala poora likho"));
                ((InterfaceC0035Ai0) this.S).a();
                return UG2.a;
            case 1:
                AbstractC5030if3.f((WU) this.Q, null, 0, new C4723hX0((C5991mF2) this.R, (C4385gF2) this.S, null), 3);
                return UG2.a;
            case 2:
                AbstractC5030if3.f((WU) this.R, null, 0, new C8480vZ0((C5398k30) this.S, null), 3);
                C2713a11 c2713a11 = C2713a11.a;
                C2713a11.k((Context) this.Q, null);
                return UG2.a;
            case 3:
                ((C8682wI2) this.Q).g("offer put off via=dialog");
                ((C8322uy1) this.R).i(((C4665hI2) this.S).a);
                return UG2.a;
            case 4:
                C1172Lg1 c1172Lg1 = (C1172Lg1) this.R;
                C5911ly1[] c5911ly1Arr = {new C5911ly1("report", c1172Lg1.b), new C5911ly1("lang", (String) this.S), new C5911ly1("outcome", c1172Lg1.a == WD0.O ? "poora ho gaya" : "beech me ruk gaya")};
                GD0 gd1 = MayaForegroundService.T5;
                ((MayaForegroundService) this.Q).getClass();
                return MayaForegroundService.I2("serviceMissionReport", c5911ly1Arr);
            case 5:
                C0853Ie2 c0853Ie2 = (C0853Ie2) this.R;
                String str = ((C5286jd2) this.S).a;
                C5286jd2 c5286jd2E = c0853Ie2.b.e(str);
                if (c5286jd2E != null && (strN = C0853Ie2.n(c5286jd2E)) != null) {
                    C0378Dq c0378DqT = c0853Ie2.t();
                    String strA = B01.a(strN);
                    if (strA != null && (c8824wq = (C8824wq) c0378DqT.e.get(strA)) != null) {
                        c8824wq.c();
                    }
                }
                MH1 mh1 = c0853Ie2.b;
                synchronized (mh1.c) {
                    List listF = mh1.f();
                    if (AbstractC8159uM.w(listF, new C7419rb2(str, 6), true)) {
                        mh1.j(listF);
                    }
                    break;
                }
                String lowerCase = str.toLowerCase(Locale.ROOT);
                c0853Ie2.n.remove(lowerCase);
                c0853Ie2.o.remove(lowerCase);
                c0853Ie2.s.remove(lowerCase);
                c0853Ie2.t.remove(lowerCase);
                c0853Ie2.p.remove(lowerCase);
                c0853Ie2.q.remove(lowerCase);
                c0853Ie2.r.remove(lowerCase);
                c0853Ie2.u.remove(lowerCase);
                c0853Ie2.I();
                c0853Ie2.u().i();
                C2544Yl2 c2544Yl2 = c0853Ie2.g;
                do {
                    value = c2544Yl2.getValue();
                    List<C4045f00> list = (List) value;
                    arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                    for (C4045f00 c4045f00A : list) {
                        if (AbstractC8011tn2.n(c4045f00A.a.a, str)) {
                            c4045f00A = C4045f00.a(c4045f00A, false);
                        }
                        arrayList.add(c4045f00A);
                    }
                } while (!c2544Yl2.h(value, arrayList));
                Context context = (Context) this.Q;
                AbstractC6190n03.h(context, AbstractC8765wc3.h(context, R.string.toolsui_home_removed, ((C5286jd2) this.S).b()));
                return UG2.a;
            case 6:
                EnumC9337yk0 enumC9337yk0 = EnumC9337yk0.R;
                return new C9069xk0((String) this.Q, "gemini-3.8-flash-lite-tts", (String) this.R, (String) this.S);
            case 7:
                C6343na2 c6343na2 = (C6343na2) this.Q;
                if (((Boolean) ((InterfaceC0139Bi0) c6343na2.c.d).k(EnumC6611oa2.O)).booleanValue()) {
                    AbstractC5030if3.f((WU) this.R, null, 0, new C0344Dh1(c6343na2, null), 3).U(new C0448Eh1(c6343na2, (InterfaceC0035Ai0) this.S, 0));
                }
                return UG2.a;
            case 8:
                if (((Boolean) ((InterfaceC0139Bi0) ((C6343na2) this.Q).c.d).k(EnumC6611oa2.P)).booleanValue()) {
                    AbstractC5030if3.f((WU) this.R, null, 0, new C0760Hh1((C6343na2) this.S, null), 3);
                }
                return Boolean.TRUE;
            case 9:
                QU1 qu1 = AbstractC0472En1.u0;
                ((AbstractC0472En1) this.Q).T0((InterfaceC3024bA) this.R, (C1091Km0) this.S);
                return UG2.a;
            case 10:
                String str2 = ((C5068io1) this.S).a;
                ((C8014to1) this.Q).getClass();
                AccessibilityNodeInfo accessibilityNodeInfoF = C8014to1.f((MayaAccessibilityService) this.R, str2);
                if (accessibilityNodeInfoF == null) {
                    return null;
                }
                CharSequence text = accessibilityNodeInfoF.getText();
                if (text == null || AbstractC8011tn2.o(text)) {
                    return accessibilityNodeInfoF;
                }
                return null;
            case 11:
                AbstractC5030if3.f((WU) this.Q, null, 0, new C7215qp1((EH0) this.R, (C6801pH0) this.S, null), 3);
                return UG2.a;
            case 12:
                if (((C5359ju1) this.Q) != null) {
                    ((InterfaceC6123mk1) this.R).setValue(null);
                } else {
                    ((InterfaceC0035Ai0) this.S).a();
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                C2231Vl1 c2231Vl1 = ((C5970mA1) this.Q).a;
                String strE = AbstractC6079mb1.e("/files/", ((C0843Ic0) this.R).a, "/data");
                C8716wR0 c8716wR0 = (C8716wR0) this.S;
                StringBuilder sbA = AbstractC2868ab2.a(c8716wR0.O, "bytes=", "-");
                sbA.append(c8716wR0.P);
                return U73.b(c2231Vl1, "GET", strE, null, null, Collections.singletonMap("Range", sbA.toString()), 12);
            case TYPE_ENUM_VALUE:
                AbstractC5030if3.f((WU) this.Q, null, 0, new XA1((HA1) this.R, (C9185yA1) this.S, null), 3);
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                C3626dQ2 c3626dQ2 = C3626dQ2.a;
                Context context2 = (Context) this.Q;
                EnumC4161fQ2 enumC4161fQ2 = (EnumC4161fQ2) this.R;
                c3626dQ2.d(context2, enumC4161fQ2, C3626dQ2.a(context2, enumC4161fQ2), "permissions");
                C8322uy1 c8322uy1 = (C8322uy1) this.S;
                Za3.f(c8322uy1.h() + 1, c8322uy1);
                return UG2.a;
            case 16:
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("AVATAR home videoFailed -> orb char=" + ((C3724dn) this.Q).a + " clips=" + ((Set) this.R).size());
                ((InterfaceC6123mk1) this.S).setValue(Boolean.TRUE);
                return UG2.a;
            case TYPE_SINT32_VALUE:
                return ((C4106fD) this.Q).b.b(((X2) this.S).i.d, ((C1622Pp0) this.R).a());
            case TYPE_SINT64_VALUE:
                MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) this.Q;
                boolean z = AbstractC2894ag3.b(mayaAccessibilityService.k(), (String) this.R) && mayaAccessibilityService.i(new C5705lB0(mayaAccessibilityService, 4)).size() >= 3;
                C5230jQ1 c5230jQ1 = (C5230jQ1) this.S;
                int i = z ? c5230jQ1.O + 1 : 0;
                c5230jQ1.O = i;
                if (i >= 3) {
                    return Boolean.TRUE;
                }
                return null;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((ZP1) this.Q).getClass();
                if (ZP1.p((MayaAccessibilityService) this.R, (C8977xP1) this.S)) {
                    return Boolean.TRUE;
                }
                return null;
            case 20:
                ((InterfaceC6123mk1) this.S).setValue(Boolean.FALSE);
                ((Context) this.Q).getSharedPreferences("maya_ring_ui", 0).edit().putBoolean("fsi_card_done", true).apply();
                Context context3 = (Context) this.R;
                Uri uri = Uri.parse("package:" + context3.getPackageName());
                C3348cO0 c3348cO0 = new C3348cO0();
                if (Build.VERSION.SDK_INT >= 34) {
                    c3348cO0.add(new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT", uri));
                }
                c3348cO0.add(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", uri));
                ListIterator listIterator = AbstractC6820pM.c(c3348cO0).listIterator(0);
                do {
                    C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                    boolean zHasNext = c2042Tq0.hasNext();
                    Object obj = UG2.a;
                    if (zHasNext) {
                        try {
                            context3.startActivity(((Intent) c2042Tq0.next()).addFlags(268435456));
                            nu1 = obj;
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                    }
                    return obj;
                } while (!(!(nu1 instanceof NU1)));
                return obj;
            case 21:
                AbstractC5030if3.f((WU) this.Q, null, 0, new AY1((InterfaceC6123mk1) ((InterfaceC2232Vl2) this.R), (InterfaceC6123mk1) this.S, null), 3);
                return UG2.a;
            case 22:
                ((InterfaceC6123mk1) this.S).setValue(null);
                AbstractC5650l0 abstractC5650l0 = ((C2628Zg2) this.Q).h().c;
                if (true ^ abstractC5650l0.isEmpty()) {
                    ((InterfaceC0139Bi0) this.R).k(abstractC5650l0);
                }
                return UG2.a;
            case 23:
                ((InterfaceC6123mk1) this.S).setValue(Q50.O);
                AbstractC5030if3.f((WU) this.R, AbstractC5651l00.b, 0, new C4087f82((Context) this.Q, null), 2);
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
                String str3 = (String) interfaceC6123mk1.getValue();
                C7273r30 c7273r30 = (C7273r30) this.Q;
                c7273r30.c(str3);
                interfaceC6123mk1.setValue(c7273r30.d());
                ((InterfaceC6123mk1) this.S).setValue(Boolean.TRUE);
                return UG2.a;
            case 25:
                if (((EnumC6721p) this.R) == EnumC6721p.R) {
                    ((InterfaceC6123mk1) this.S).setValue("ACCESSIBILITY");
                }
                C3775e c3775e = C3775e.a;
                C3775e.j((Context) this.Q);
                return UG2.a;
            case 26:
                if (((AtomicBoolean) this.R).compareAndSet(false, true)) {
                    C3639dU c3639dU = AbstractC1698Qi0.a;
                    Context context4 = (Context) this.Q;
                    AbstractC1698Qi0.b(context4, "KEYGUIDE skipped from=wizard");
                    C2544Yl2 c2544Yl3 = C9106xt1.a;
                    C9106xt1.a(context4, EnumC9642zt1.Q, 0, null, 12);
                    ((InterfaceC0035Ai0) this.S).a();
                }
                return UG2.a;
            case 27:
                String str4 = ((C6352nc1) this.R).e;
                Context context5 = (Context) this.Q;
                if (!AbstractC1984Tb2.k(context5, str4)) {
                    AbstractC1984Tb2.g(context5, (String) this.S);
                }
                return UG2.a;
            case 28:
                String str5 = ((C4206fb2) ((InterfaceC5276jb2) this.R)).a.e;
                Context context6 = (Context) this.Q;
                if (!AbstractC1984Tb2.k(context6, str5)) {
                    AbstractC1984Tb2.g(context6, (String) this.S);
                }
                return UG2.a;
            default:
                String str6 = ((C2608Zb2) this.R).a;
                C5281jc2 c5281jc2 = (C5281jc2) this.Q;
                c5281jc2.o(str6);
                ((InterfaceC6123mk1) this.S).setValue(c5281jc2.a());
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TW0(Object obj, Context context, Object obj2, int i) {
        super(0);
        this.P = i;
        this.R = obj;
        this.Q = context;
        this.S = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TW0(Object obj, Object obj2, Context context, int i) {
        super(0);
        this.P = i;
        this.R = obj;
        this.S = obj2;
        this.Q = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TW0(Object obj, Object obj2, Object obj3, int i) {
        super(0);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
    }
}
