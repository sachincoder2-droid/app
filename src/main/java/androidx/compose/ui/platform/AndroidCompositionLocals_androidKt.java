package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.getmaya.android.R;
import defpackage.A03;
import defpackage.AbstractC4242fi3;
import defpackage.AbstractC8176uQ0;
import defpackage.BO1;
import defpackage.C0426Ec;
import defpackage.C1;
import defpackage.C2860aa;
import defpackage.C6300nQ;
import defpackage.C6608oa;
import defpackage.C6854pU1;
import defpackage.C7204qm2;
import defpackage.C7540s3;
import defpackage.C7627sN;
import defpackage.C7639sQ;
import defpackage.C7789sz0;
import defpackage.C7792t;
import defpackage.C8330v00;
import defpackage.C8602w1;
import defpackage.CQ;
import defpackage.ComponentCallbacks2C1042Ka;
import defpackage.ComponentCallbacks2C1146La;
import defpackage.EQ;
import defpackage.EU;
import defpackage.GM1;
import defpackage.H53;
import defpackage.I;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC0555Fi0;
import defpackage.InterfaceC6123mk1;
import defpackage.JM1;
import defpackage.LX1;
import defpackage.MX1;
import defpackage.NX1;
import defpackage.T03;
import defpackage.U7;
import defpackage.U70;
import defpackage.UG2;
import defpackage.WR;
import defpackage.YX1;
import defpackage.ZF2;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\" \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\t²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"LGM1;", "LnN0;", "getLocalLifecycleOwner", "()LGM1;", "getLocalLifecycleOwner$annotations", "()V", "LocalLifecycleOwner", "Landroid/content/res/Configuration;", "configuration", "ui_release"}, k = 2, mv = {1, 8, 0})
public final class AndroidCompositionLocals_androidKt {
    public static final EQ a = AbstractC4242fi3.d(C7792t.c0);
    public static final C7204qm2 b = new C7204qm2(C7792t.d0);
    public static final C7204qm2 c = new C7204qm2(C7792t.e0);
    public static final C7204qm2 d = new C7204qm2(C7792t.f0);
    public static final C7204qm2 e = new C7204qm2(C7792t.g0);
    public static final C7204qm2 f = new C7204qm2(C7792t.h0);

    public static final void a(C6608oa c6608oa, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i) {
        LinkedHashMap linkedHashMap;
        boolean z;
        int i2 = 4;
        c7639sQ.d0(1396852028);
        int i3 = (i & 6) == 0 ? (c7639sQ.i(c6608oa) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= c7639sQ.i(interfaceC0555Fi0) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = c6608oa.getContext();
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = T03.h(new Configuration(context.getResources().getConfiguration()), H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == obj) {
                objQ2 = new C7540s3(interfaceC6123mk1, i2);
                c7639sQ.l0(objQ2);
            }
            c6608oa.setConfigurationChangeObserver((InterfaceC0139Bi0) objQ2);
            Object objQ3 = c7639sQ.Q();
            if (objQ3 == obj) {
                objQ3 = new C0426Ec(context);
                c7639sQ.l0(objQ3);
            }
            C0426Ec c0426Ec = (C0426Ec) objQ3;
            C2860aa viewTreeOwners = c6608oa.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objQ4 = c7639sQ.Q();
            YX1 yx1 = viewTreeOwners.b;
            if (objQ4 == obj) {
                View view = (View) c6608oa.getParent();
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                String strValueOf = tag instanceof String ? (String) tag : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view.getId());
                }
                String str = LX1.class.getSimpleName() + ':' + strValueOf;
                U70 u70B = yx1.b();
                Bundle bundleA = u70B.a(str);
                if (bundleA != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str2 : bundleA.keySet()) {
                        linkedHashMap.put(str2, bundleA.getParcelableArrayList(str2));
                    }
                } else {
                    linkedHashMap = null;
                }
                WR wr = WR.l0;
                C7204qm2 c7204qm2 = NX1.a;
                MX1 mx1 = new MX1(linkedHashMap, wr);
                try {
                    u70B.e(str, new C7627sN(mx1, 1));
                    z = true;
                } catch (IllegalArgumentException unused) {
                    z = false;
                }
                Object c8330v00 = new C8330v00(mx1, new EU(z, u70B, str, 1));
                c7639sQ.l0(c8330v00);
                objQ4 = c8330v00;
            }
            Object obj2 = (C8330v00) objQ4;
            UG2 ug2 = UG2.a;
            boolean zI = c7639sQ.i(obj2);
            Object objQ5 = c7639sQ.Q();
            if (zI || objQ5 == obj) {
                objQ5 = new I(obj2, 6);
                c7639sQ.l0(objQ5);
            }
            A03.a(ug2, (InterfaceC0139Bi0) objQ5, c7639sQ);
            Configuration configuration = (Configuration) interfaceC6123mk1.getValue();
            Object objQ6 = c7639sQ.Q();
            if (objQ6 == obj) {
                objQ6 = new C7789sz0();
                c7639sQ.l0(objQ6);
            }
            C7789sz0 c7789sz0 = (C7789sz0) objQ6;
            Object objQ7 = c7639sQ.Q();
            Object obj3 = objQ7;
            if (objQ7 == obj) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                c7639sQ.l0(configuration2);
                obj3 = configuration2;
            }
            Configuration configuration3 = (Configuration) obj3;
            Object objQ8 = c7639sQ.Q();
            if (objQ8 == obj) {
                objQ8 = new ComponentCallbacks2C1042Ka(configuration3, c7789sz0);
                c7639sQ.l0(objQ8);
            }
            ComponentCallbacks2C1042Ka componentCallbacks2C1042Ka = (ComponentCallbacks2C1042Ka) objQ8;
            boolean zI2 = c7639sQ.i(context);
            Object objQ9 = c7639sQ.Q();
            if (zI2 || objQ9 == obj) {
                objQ9 = new C1(4, context, componentCallbacks2C1042Ka);
                c7639sQ.l0(objQ9);
            }
            A03.a(c7789sz0, (InterfaceC0139Bi0) objQ9, c7639sQ);
            Object objQ10 = c7639sQ.Q();
            if (objQ10 == obj) {
                objQ10 = new C6854pU1();
                c7639sQ.l0(objQ10);
            }
            C6854pU1 c6854pU1 = (C6854pU1) objQ10;
            Object objQ11 = c7639sQ.Q();
            if (objQ11 == obj) {
                objQ11 = new ComponentCallbacks2C1146La(c6854pU1);
                c7639sQ.l0(objQ11);
            }
            ComponentCallbacks2C1146La componentCallbacks2C1146La = (ComponentCallbacks2C1146La) objQ11;
            boolean zI3 = c7639sQ.i(context);
            Object objQ12 = c7639sQ.Q();
            if (zI3 || objQ12 == obj) {
                objQ12 = new C1(5, context, componentCallbacks2C1146La);
                c7639sQ.l0(objQ12);
            }
            A03.a(c6854pU1, (InterfaceC0139Bi0) objQ12, c7639sQ);
            GM1 gm1 = CQ.t;
            AbstractC4242fi3.b(new JM1[]{a.a((Configuration) interfaceC6123mk1.getValue()), b.a(context), AbstractC8176uQ0.a.a(viewTreeOwners.a), e.a(yx1), NX1.a.a(obj2), f.a(c6608oa.getView()), c.a(c7789sz0), d.a(c6854pU1), gm1.a(Boolean.valueOf(((Boolean) c7639sQ.l(gm1)).booleanValue() | c6608oa.getScrollCaptureInProgress$ui_release()))}, ZF2.m(1471621628, c7639sQ, new U7(c6608oa, c0426Ec, interfaceC0555Fi0, 2)), c7639sQ, 56);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(c6608oa, interfaceC0555Fi0, i, 3);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final C7204qm2 c() {
        return b;
    }

    public static final GM1 getLocalLifecycleOwner() {
        return AbstractC8176uQ0.a;
    }
}
