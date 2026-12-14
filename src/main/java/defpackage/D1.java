package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class D1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D1(int i, Object obj, Object obj2) {
        super(0);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0243  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [fU] */
    /* JADX WARN: Type inference failed for: r3v27 */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        AccessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0 accessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0;
        C6477o42 c6477o42;
        HI0 hi0;
        C0950Jd c0950JdG;
        Object nu1;
        Long l = 0;
        switch (this.P) {
            case 0:
                AO0 ao0 = (AO0) this.Q;
                ao0.getClass();
                AccessibilityManager accessibilityManager = (AccessibilityManager) this.R;
                accessibilityManager.removeAccessibilityStateChangeListener(ao0);
                AccessibilityManagerTouchExplorationStateChangeListenerC9508zO0 accessibilityManagerTouchExplorationStateChangeListenerC9508zO0 = ao0.P;
                if (accessibilityManagerTouchExplorationStateChangeListenerC9508zO0 != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(accessibilityManagerTouchExplorationStateChangeListenerC9508zO0);
                }
                if (Build.VERSION.SDK_INT >= 33 && (accessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0 = ao0.Q) != null) {
                    AbstractC8972xO0.b(accessibilityManager, AbstractC8861wz0.f(accessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0));
                }
                return UG2.a;
            case 1:
                return Boolean.valueOf(super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) this.R));
            case 2:
                C6608oa c6608oa = (C6608oa) this.Q;
                C2089Uc androidViewsHandler$ui_release = c6608oa.getAndroidViewsHandler$ui_release();
                AbstractC1465Oc abstractC1465Oc = (AbstractC1465Oc) this.R;
                androidViewsHandler$ui_release.removeViewInLayout(abstractC1465Oc);
                ZF2.c(c6608oa.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder()).remove(c6608oa.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(abstractC1465Oc));
                abstractC1465Oc.setImportantForAccessibility(0);
                return UG2.a;
            case 3:
                R02 r02 = (R02) this.Q;
                K02 k02 = r02.S;
                K02 k03 = r02.T;
                Float f = r02.Q;
                Float f2 = r02.R;
                float fFloatValue = (k02 == null || f == null) ? 0.0f : ((Number) k02.a.a()).floatValue() - f.floatValue();
                float fFloatValue2 = (k03 == null || f2 == null) ? 0.0f : ((Number) k03.a.a()).floatValue() - f2.floatValue();
                if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                    int i = r02.O;
                    C0106Ba c0106Ba = (C0106Ba) this.R;
                    int iZ = c0106Ba.z(i);
                    C7013q42 c7013q42 = (C7013q42) c0106Ba.o().f(c0106Ba.n);
                    if (c7013q42 != null) {
                        try {
                            C2979b1 c2979b1 = c0106Ba.o;
                            if (c2979b1 != null) {
                                c2979b1.a.setBoundsInScreen(c0106Ba.f(c7013q42));
                            }
                            break;
                        } catch (IllegalStateException unused) {
                        }
                    }
                    c0106Ba.d.invalidate();
                    C7013q42 c7013q43 = (C7013q42) c0106Ba.o().f(iZ);
                    if (c7013q43 != null && (c6477o42 = c7013q43.a) != null && (hi0 = c6477o42.c) != null) {
                        if (k02 != null) {
                            c0106Ba.q.i(iZ, k02);
                        }
                        if (k03 != null) {
                            c0106Ba.r.i(iZ, k03);
                        }
                        c0106Ba.v(hi0);
                    }
                }
                if (k02 != null) {
                    r02.Q = (Float) k02.a.a();
                }
                if (k03 != null) {
                    r02.R = (Float) k03.a.a();
                }
                return UG2.a;
            case 4:
                ((InterfaceC8659wD) this.Q).s(this.R);
                return UG2.a;
            case 5:
                Iterator it = ((C0958Jf) this.Q).c.iterator();
                while (it.hasNext()) {
                    AccessibilityNodeInfo accessibilityNodeInfoO = ((MayaAccessibilityService) this.R).o((String) it.next());
                    if (accessibilityNodeInfoO != null) {
                        return accessibilityNodeInfoO;
                    }
                }
                return null;
            case 6:
                ((InterfaceC6123mk1) this.R).setValue(Boolean.FALSE);
                AbstractC6494o8.p(((C5303jh) this.Q).a, "home_card_gone", true);
                return UG2.a;
            case 7:
                C5303jh c5303jh = (C5303jh) this.Q;
                AbstractC6494o8.p(c5303jh.a, "on", true);
                C1381Nh.O.f("setup");
                C2544Yl2 c2544Yl2 = C1381Nh.T;
                c2544Yl2.j(null, Integer.valueOf(((Number) c2544Yl2.getValue()).intValue() + 1));
                File file = AbstractC3806e6.a;
                SharedPreferences sharedPreferences = c5303jh.a;
                boolean z = sharedPreferences.getBoolean("fingerprint", false);
                boolean z2 = sharedPreferences.getBoolean("voice_unlock", false);
                boolean z3 = sharedPreferences.getBoolean("face_unlock", false);
                String str = c5303jh.a().O;
                EnumC0338Dg enumC0338DgB = c5303jh.b();
                StringBuilder sbD = AbstractC2868ab2.d("APPLOCK set up finger=", " voice=", " face=", z, z2);
                sbD.append(z3);
                sbD.append(" relock=");
                sbD.append(str);
                sbD.append(" vmode=");
                AbstractC0094Ax.y(sbD, enumC0338DgB.O);
                ((InterfaceC0035Ai0) this.R).a();
                return UG2.a;
            case 8:
                ((InterfaceC0139Bi0) this.Q).k((EnumC0627Ga0) this.R);
                return UG2.a;
            case 9:
                ((InterfaceC0139Bi0) this.Q).k((EnumC0338Dg) this.R);
                return UG2.a;
            case 10:
                C6775pA2 c6775pA2 = (C6775pA2) this.Q;
                long j = c6775pA2.b;
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
                if (!SA2.a(j, ((C6775pA2) interfaceC6123mk1.getValue()).b)) {
                    interfaceC6123mk1.setValue(c6775pA2);
                } else if (!AbstractC2894ag3.b(c6775pA2.c, ((C6775pA2) interfaceC6123mk1.getValue()).c)) {
                    interfaceC6123mk1.setValue(c6775pA2);
                }
                return UG2.a;
            case 11:
                LA2 la2 = (LA2) this.Q;
                if (la2 != null) {
                    C2628Zg2 c2628Zg2 = la2.d;
                    if (c2628Zg2.isEmpty()) {
                        c0950JdG = la2.c;
                    } else {
                        C0742Hd c0742Hd = new C0742Hd();
                        c0742Hd.b(la2.a);
                        C0417Dz2 c0417Dz2 = new C0417Dz2(c0742Hd);
                        int size = c2628Zg2.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((InterfaceC0139Bi0) c2628Zg2.get(i2)).k(c0417Dz2);
                        }
                        c0950JdG = c0742Hd.g();
                    }
                    la2.c = c0950JdG;
                    if (c0950JdG != null) {
                        return c0950JdG;
                    }
                }
                return (C0950Jd) this.R;
            case 12:
                UG2 ug2 = UG2.a;
                try {
                    ((BU0) this.Q).f(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"));
                    nu1 = ug2;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (OU1.a(nu1) != null) {
                    AbstractC6494o8.o(1, (C8322uy1) this.R);
                }
                return ug2;
            case TYPE_UINT32_VALUE:
                BrowserActivity browserActivity = (BrowserActivity) this.Q;
                C2628Zg2 c2628Zg3 = browserActivity.j0;
                C3747dt c3747dt = (C3747dt) this.R;
                int iIndexOf = c2628Zg3.indexOf(c3747dt);
                if (iIndexOf >= 0) {
                    boolean zV = browserActivity.v(c3747dt);
                    c2628Zg3.remove(iIndexOf);
                    BrowserActivity.s(c3747dt);
                    if (zV) {
                        int iF = AbstractC6820pM.f(c2628Zg3);
                        if (iIndexOf > iF) {
                            iIndexOf = iF;
                        }
                        C3747dt c3747dt2 = (C3747dt) AbstractC6552oM.L(iIndexOf, c2628Zg3);
                        if (c3747dt2 != null) {
                            browserActivity.x(c3747dt2);
                        } else {
                            browserActivity.q("https://www.google.com/", false);
                        }
                    }
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                ((C2161Uu) this.Q).d0.k((C2369Wu) this.R);
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                ((C8322uy1) this.R).i(((C4781hj1) this.Q).a);
                return UG2.a;
            case 16:
                C9203yF c9203yF = C9203yF.a;
                C9203yF.i(new C4883i7((CI) this.Q, (DI) this.R, l, 4));
                return UG2.a;
            case TYPE_SINT32_VALUE:
                C9203yF c9203yF2 = C9203yF.a;
                C9203yF.b(Long.valueOf(((ME) this.Q).g));
                ((InterfaceC0035Ai0) this.R).a();
                return UG2.a;
            case TYPE_SINT64_VALUE:
                C9203yF c9203yF3 = C9203yF.a;
                ME me = ((PE) this.Q).o;
                C9203yF.b(me != null ? Long.valueOf(me.g) : 0);
                ((InterfaceC0035Ai0) this.R).a();
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((InterfaceC0139Bi0) this.Q).k(this.R);
                return UG2.a;
            case 20:
                C2713a11 c2713a11 = C2713a11.a;
                C2713a11.k((Context) this.Q, AbstractC6079mb1.e("https://sites.maya.invalid/", ((C3064bK) this.R).a, "/"));
                return UG2.a;
            case 21:
                String str2 = ((C8715wR) this.Q).i;
                if (str2 != null) {
                    AbstractC3702dh3.b((Context) this.R, str2);
                }
                return UG2.a;
            case 22:
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.R;
                EnumC4162fR enumC4162fR = (EnumC4162fR) interfaceC6123mk2.getValue();
                EnumC4162fR enumC4162fR2 = (EnumC4162fR) this.Q;
                interfaceC6123mk2.setValue(enumC4162fR != enumC4162fR2 ? enumC4162fR2 : null);
                return UG2.a;
            case 23:
                AbstractC4434gS abstractC4434gS = ((AbstractC3631dS) this.Q).a;
                C3096bS c3096bS = (C3096bS) this.R;
                synchronized (abstractC4434gS.c) {
                    if (abstractC4434gS.d.remove(c3096bS) && abstractC4434gS.d.isEmpty()) {
                        abstractC4434gS.d();
                    }
                    break;
                }
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((C3875eM0) this.Q).u.k(new C8325uz0(((C8593vz0) this.R).e));
                return Boolean.TRUE;
            case 25:
                ((VZ) this.Q).e((C1192Ll1) this.R, false);
                return UG2.a;
            case 26:
                ((InterfaceC6123mk1) this.R).setValue((File) this.Q);
                return UG2.a;
            case 27:
                C8124uD0 c8124uD0 = (C8124uD0) this.Q;
                if (!AbstractC8011tn2.o(c8124uD0.f)) {
                    ((InterfaceC6123mk1) this.R).setValue(c8124uD0.f);
                }
                return UG2.a;
            case 28:
                ((InterfaceC0139Bi0) this.Q).k(((C1404Nm2) this.R).a);
                return UG2.a;
            default:
                ((InterfaceC6123mk1) this.R).setValue(null);
                VQ0 vq0 = (VQ0) this.Q;
                synchronized (vq0.a) {
                    C1755Qw1 c1755Qw1 = vq0.b;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    c1755Qw1.i.clear();
                    c1755Qw1.d = EnumC1651Pw1.O;
                    c1755Qw1.e = 1;
                    c1755Qw1.f = 0.0f;
                    c1755Qw1.g = "";
                    c1755Qw1.h = 0;
                    c1755Qw1.j = jElapsedRealtime;
                    vq0.a();
                }
                return UG2.a;
        }
    }
}
