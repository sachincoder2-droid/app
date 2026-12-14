package defpackage;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Canvas;
import android.hardware.biometrics.BiometricPrompt;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.DragEvent;
import androidx.compose.ui.focus.b;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class A1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A1(InterfaceC0035Ai0 interfaceC0035Ai0, Context context, InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(1);
        this.P = 11;
        this.S = interfaceC0035Ai0;
        this.R = context;
        this.Q = interfaceC0139Bi0;
    }

    private final Object c(Object obj) {
        QU1 qu1 = (QU1) obj;
        ((C8590vy1) this.R).h();
        float f = 1.0f;
        if (AbstractC4911iD0.b((InterfaceC6123mk1) this.S)) {
            C7180qh0 c7180qh0 = (C7180qh0) this.Q;
            float f2 = (c7180qh0.a - c7180qh0.b) / 1.6f;
            if (f2 < 0.0f) {
                f2 = 0.0f;
            } else if (f2 > 1.0f) {
                f2 = 1.0f;
            }
            f = 1.0f - f2;
        }
        qu1.b(f);
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:431:0x0942  */
    /* JADX WARN: Code duplicated, block: B:466:0x0a01  */
    /* JADX WARN: Code duplicated, block: B:469:0x0a14  */
    /* JADX WARN: Code duplicated, block: B:477:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:480:0x0a52  */
    /* JADX WARN: Code duplicated, block: B:484:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:570:0x0a28 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:572:0x0a0e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:574:0x0a61 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:575:0x0a5f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:576:? A[LOOP:10: B:478:0x0a4c->B:576:?, LOOP_END, SYNTHETIC] */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        SD0 sd0;
        boolean z;
        LinkedHashMap linkedHashMap;
        Set setKeySet;
        Iterator it;
        Integer num;
        Intent intent;
        Uri data;
        Object nu1;
        Object nu2;
        Object nu3;
        Object nu4;
        Object nu5;
        List list;
        Object nu6;
        EnumC2167Uv1 enumC2167Uv1;
        Object nu7;
        List list2;
        boolean zBooleanValue;
        int i;
        int i2;
        int i3;
        int i4;
        Iterator it2;
        int i5;
        int i6;
        C2650Zm0 c2650Zm0;
        int i7;
        C2650Zm0 c2650Zm1;
        int i8;
        int i9 = 7;
        int i10 = 4;
        int i11 = 2;
        EnumC2606Zb0 enumC2606Zb0 = null;
        C6758p70 c6758p70 = null;
        be2 = null;
        BE2 be2 = null;
        Object obj2 = null;
        Activity activity = null;
        switch (this.P) {
            case 0:
                int i12 = 0;
                C9138y1 c9138y1 = new C9138y1((InterfaceC0139Bi0) this.Q, i12);
                InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) this.R;
                interfaceC6289nN0.f().a(c9138y1);
                return new C9406z1((InterfaceC0035Ai0) this.S, interfaceC6289nN0, c9138y1, i12);
            case 1:
                String str = (String) obj;
                if (!((C4696hQ1) this.R).O && ((sd0 = (SD0) this.S) == null || sd0.c())) {
                    ((InterfaceC0139Bi0) this.Q).k(str);
                }
                return UG2.a;
            case 2:
                InterfaceC3024bA interfaceC3024bAT = ((InterfaceC2990b30) obj).H().t();
                AbstractC1465Oc abstractC1465Oc = (AbstractC1465Oc) this.R;
                if (abstractC1465Oc.getView().getVisibility() != 8) {
                    abstractC1465Oc.l0 = true;
                    InterfaceC1443Nw1 interfaceC1443Nw1 = ((HI0) this.Q).W;
                    C6608oa c6608oa = interfaceC1443Nw1 instanceof C6608oa ? (C6608oa) interfaceC1443Nw1 : null;
                    if (c6608oa != null) {
                        Canvas canvas = R9.a;
                        Canvas canvas2 = ((Q9) interfaceC3024bAT).a;
                        c6608oa.getAndroidViewsHandler$ui_release().getClass();
                        ((AbstractC1465Oc) this.S).draw(canvas2);
                    }
                    abstractC1465Oc.l0 = false;
                }
                return UG2.a;
            case 3:
                return new C9406z1((C2628Zg2) this.R, this.Q, (C5819ld) this.S, 1);
            case 4:
                C0068Aq1 c0068Aq1 = (C0068Aq1) this.Q;
                InterfaceC6289nN0 interfaceC6289nN1 = (InterfaceC6289nN0) this.R;
                C5601ko c5601ko = (C5601ko) this.S;
                c0068Aq1.a(interfaceC6289nN1, c5601ko);
                return new P2(c5601ko, i10);
            case 5:
                C6775pA2 c6775pA2 = (C6775pA2) obj;
                ((InterfaceC6123mk1) this.R).setValue(c6775pA2);
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.S;
                boolean z2 = !AbstractC2894ag3.b((String) interfaceC6123mk1.getValue(), c6775pA2.a.O);
                C0950Jd c0950Jd = c6775pA2.a;
                interfaceC6123mk1.setValue(c0950Jd.O);
                if (z2) {
                    ((InterfaceC0139Bi0) this.Q).k(c0950Jd.O);
                }
                return UG2.a;
            case 6:
                C1625Pq c1625Pq = new C1625Pq(0, (InterfaceC6123mk1) this.Q, (C8322uy1) this.S);
                InterfaceC6289nN0 interfaceC6289nN2 = (InterfaceC6289nN0) this.R;
                interfaceC6289nN2.f().a(c1625Pq);
                return new C4317g1(interfaceC6289nN2, c1625Pq, 1);
            case 7:
                Map map = (Map) obj;
                Collection collectionValues = map.values();
                boolean z3 = collectionValues instanceof Collection;
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.Q;
                if (z3 && collectionValues.isEmpty()) {
                    interfaceC6123mk2.setValue(Boolean.FALSE);
                } else {
                    Iterator it3 = collectionValues.iterator();
                    while (it3.hasNext()) {
                        if (!((Boolean) it3.next()).booleanValue()) {
                            for (Context baseContext = (Context) this.R; baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                                if (baseContext instanceof Activity) {
                                    activity = (Activity) baseContext;
                                    if (activity != null) {
                                        linkedHashMap = new LinkedHashMap();
                                        for (Map.Entry entry : map.entrySet()) {
                                            if (!((Boolean) entry.getValue()).booleanValue()) {
                                                linkedHashMap.put(entry.getKey(), entry.getValue());
                                            }
                                        }
                                        setKeySet = linkedHashMap.keySet();
                                        if ((setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                                            it = setKeySet.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    if (AbstractC4986iW.m(activity, (String) it.next())) {
                                                        z = false;
                                                    }
                                                }
                                            }
                                        }
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    interfaceC6123mk2.setValue(Boolean.valueOf(z));
                                }
                            }
                            if (activity != null) {
                                linkedHashMap = new LinkedHashMap();
                                while (r0.hasNext()) {
                                    if (!((Boolean) entry.getValue()).booleanValue()) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                setKeySet = linkedHashMap.keySet();
                                if (setKeySet instanceof Collection) {
                                    it = setKeySet.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (AbstractC4986iW.m(activity, (String) it.next())) {
                                                z = false;
                                            }
                                        }
                                    }
                                } else {
                                    it = setKeySet.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (AbstractC4986iW.m(activity, (String) it.next())) {
                                                z = false;
                                            }
                                        }
                                    }
                                }
                                z = true;
                            } else {
                                z = false;
                            }
                            interfaceC6123mk2.setValue(Boolean.valueOf(z));
                        }
                    }
                    interfaceC6123mk2.setValue(Boolean.FALSE);
                }
                AbstractC6494o8.o(1, (C8322uy1) this.S);
                return UG2.a;
            case 8:
                C2659Zo1 c2659Zo1 = AbstractC2261Vt.l;
                Object obj3 = this.R;
                if (obj3 != c2659Zo1) {
                    InterfaceC0139Bi0 interfaceC0139Bi0 = ((C2053Tt) this.Q).P;
                    PU pu = ((H22) ((I22) this.S)).O;
                    C6288nN c6288nNJ = AbstractC4088f83.j(interfaceC0139Bi0, obj3, null);
                    if (c6288nNJ != null) {
                        AbstractC6327nW2.d(pu, c6288nNJ);
                    }
                }
                return UG2.a;
            case 9:
                int iFloatValue = (int) ((Number) ((C2505Yc) obj).d()).floatValue();
                C5230jQ1 c5230jQ1 = (C5230jQ1) this.R;
                if (iFloatValue != c5230jQ1.O) {
                    if (((Set) this.Q).contains(Integer.valueOf(iFloatValue))) {
                        c5230jQ1.O = iFloatValue;
                        ((C3046bF1) ((InterfaceC2142Up0) this.S)).a(9);
                    }
                }
                return UG2.a;
            case 10:
                int iIntValue = ((Number) obj).intValue();
                ((InterfaceC6123mk1) this.Q).setValue(null);
                for (Object obj4 : (List) this.R) {
                    if (((((Number) obj4).intValue() >> 12) & 7) == iIntValue) {
                        obj2 = obj4;
                        num = (Integer) obj2;
                        if (num != null) {
                            ((InterfaceC0139Bi0) ((InterfaceC2232Vl2) this.S).getValue()).k(Integer.valueOf(num.intValue()));
                        }
                        return UG2.a;
                    }
                }
                num = (Integer) obj2;
                if (num != null) {
                    ((InterfaceC0139Bi0) ((InterfaceC2232Vl2) this.S).getValue()).k(Integer.valueOf(num.intValue()));
                }
                return UG2.a;
            case 11:
                G2 g2 = (G2) obj;
                if (g2.O == -1 && (intent = g2.P) != null && (data = intent.getData()) != null) {
                    Context context = (Context) this.R;
                    InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) this.Q;
                    try {
                        Cursor cursorQuery = context.getContentResolver().query(data, new String[]{"display_name", "data1"}, null, null, null);
                        if (cursorQuery != null) {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    String string = cursorQuery.getString(0);
                                    String string2 = string != null ? AbstractC5868ln2.s0(string).toString() : null;
                                    String str2 = "";
                                    if (string2 == null) {
                                        string2 = "";
                                    }
                                    String string3 = cursorQuery.getString(1);
                                    String string4 = string3 != null ? AbstractC5868ln2.s0(string3).toString() : null;
                                    if (string4 != null) {
                                        str2 = string4;
                                    }
                                    if (str2.length() > 0) {
                                        interfaceC0139Bi1.k(Collections.singletonList(new C9465zD1(string2, AbstractC6384ni3.c(str2))));
                                    }
                                }
                                AbstractC8254uh3.a(cursorQuery, null);
                                break;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC8254uh3.a(cursorQuery, th);
                                    throw th2;
                                }
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    ((InterfaceC0035Ai0) this.S).a();
                }
                return UG2.a;
            case 12:
                float fFloatValue = ((Number) obj).floatValue();
                WS ws = (WS) this.R;
                float f = ws.d0 ? 1.0f : -1.0f;
                C9141y12 c9141y12 = ws.c0;
                long jD = c9141y12.d(c9141y12.g(f * fFloatValue));
                C9141y12 c9141y13 = ((C8337v12) this.S).a;
                float f2 = c9141y12.f(c9141y12.d(C9141y12.a(c9141y13, c9141y13.h, jD, 1))) * f;
                if (Math.abs(f2) < Math.abs(fFloatValue)) {
                    CancellationException cancellationException = new CancellationException("Scroll animation cancelled because scroll was not consumed (" + f2 + " < " + fFloatValue + ')');
                    cancellationException.initCause(null);
                    ((SD0) this.Q).g(cancellationException);
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                C3875eM0 c3875eM0 = (C3875eM0) this.R;
                HA2 ha2D = c3875eM0.d();
                if (ha2D != null) {
                    InterfaceC3024bA interfaceC3024bAT2 = interfaceC2990b30.H().t();
                    long j = ((SA2) c3875eM0.x.getValue()).a;
                    long j2 = ((SA2) c3875eM0.y.getValue()).a;
                    long j3 = c3875eM0.w;
                    boolean zB = SA2.b(j);
                    InterfaceC2247Vp1 interfaceC2247Vp1 = (InterfaceC2247Vp1) this.S;
                    GA2 ga2 = ha2D.a;
                    C0734Hb c0734Hb = c3875eM0.v;
                    if (!zB) {
                        c0734Hb.i(j3);
                        int iD = interfaceC2247Vp1.d(SA2.e(j));
                        int iD2 = interfaceC2247Vp1.d(SA2.d(j));
                        if (iD != iD2) {
                            interfaceC3024bAT2.i(ga2.k(iD, iD2), c0734Hb);
                        }
                    } else if (SA2.b(j2)) {
                        C6775pA2 c6775pA3 = (C6775pA2) this.Q;
                        if (!SA2.b(c6775pA3.b)) {
                            c0734Hb.i(j3);
                            long j4 = c6775pA3.b;
                            int iD3 = interfaceC2247Vp1.d(SA2.e(j4));
                            int iD4 = interfaceC2247Vp1.d(SA2.d(j4));
                            if (iD3 != iD4) {
                                interfaceC3024bAT2.i(ga2.k(iD3, iD4), c0734Hb);
                            }
                        }
                    } else {
                        long jC = ga2.a.b.c();
                        C8427vM c8427vM = jC != 16 ? new C8427vM(jC) : null;
                        long j5 = c8427vM != null ? c8427vM.a : C8427vM.b;
                        c0734Hb.i(C8427vM.b(C8427vM.d(j5) * 0.2f, j5));
                        int iD5 = interfaceC2247Vp1.d(SA2.e(j2));
                        int iD6 = interfaceC2247Vp1.d(SA2.d(j2));
                        if (iD5 != iD6) {
                            interfaceC3024bAT2.i(ga2.k(iD5, iD6), c0734Hb);
                        }
                    }
                    boolean zD = ga2.d();
                    FA2 fa2 = ga2.a;
                    boolean z4 = zD && !Ma3.m(fa2.f, 3);
                    if (z4) {
                        long j6 = ga2.c;
                        C6298nP1 c6298nP1B = Mf3.b(0L, AbstractC4986iW.a((int) (j6 >> 32), (int) (j6 & 4294967295L)));
                        interfaceC3024bAT2.o();
                        InterfaceC3024bA.n(interfaceC3024bAT2, c6298nP1B);
                    }
                    C7192qj2 c7192qj2 = fa2.b.a;
                    C0521Ez2 c0521Ez2 = c7192qj2.m;
                    InterfaceC7578sA2 interfaceC7578sA2 = c7192qj2.a;
                    if (c0521Ez2 == null) {
                        c0521Ez2 = C0521Ez2.b;
                    }
                    C0521Ez2 c0521Ez3 = c0521Ez2;
                    B92 b92 = c7192qj2.n;
                    if (b92 == null) {
                        b92 = B92.d;
                    }
                    B92 b93 = b92;
                    AbstractC3525d30 abstractC3525d30 = c7192qj2.p;
                    if (abstractC3525d30 == null) {
                        abstractC3525d30 = C6892pd0.a;
                    }
                    AbstractC3525d30 abstractC3525d31 = abstractC3525d30;
                    try {
                        AbstractC8032tt abstractC8032ttB = interfaceC7578sA2.b();
                        C7310rA2 c7310rA2 = C7310rA2.a;
                        if (abstractC8032ttB != null) {
                            ga2.b.i(interfaceC3024bAT2, abstractC8032ttB, interfaceC7578sA2 != c7310rA2 ? interfaceC7578sA2.c() : 1.0f, b93, c0521Ez3, abstractC3525d31, 3);
                        } else {
                            C7994tj1.h(ga2.b, interfaceC3024bAT2, interfaceC7578sA2 != c7310rA2 ? interfaceC7578sA2.a() : C8427vM.b, b93, c0521Ez3, abstractC3525d31, 0, 32);
                        }
                    } finally {
                        if (z4) {
                            interfaceC3024bAT2.k();
                        }
                    }
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                String name = ((File) this.Q).getName();
                C5230jQ1 c5230jQ2 = (C5230jQ1) this.S;
                int i13 = c5230jQ2.O;
                c5230jQ2.O = i13 + 1;
                ((List) this.R).add(new C3643dV(name, i13, (ZW) obj));
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                String str3 = (String) obj;
                Context context2 = (Context) this.R;
                Object systemService = context2.getSystemService("keyguard");
                KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
                boolean z5 = keyguardManager != null && keyguardManager.isDeviceSecure();
                EnumC7943tZ enumC7943tZ = EnumC7943tZ.R;
                UG2 ug2 = UG2.a;
                InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) this.Q;
                if (z5) {
                    int i14 = Build.VERSION.SDK_INT;
                    if (i14 >= 29) {
                        try {
                            R0.s();
                            BiometricPrompt.Builder subtitle = R0.g(context2).setTitle(str3).setSubtitle(AbstractC8765wc3.h(context2, R.string.settings_safety_lock_credential_subtitle, new Object[0]));
                            if (i14 >= 30) {
                                subtitle.setAllowedAuthenticators(33023);
                            } else {
                                subtitle.setDeviceCredentialAllowed(true);
                            }
                            subtitle.build().authenticate(new CancellationSignal(), context2.getMainExecutor(), new C8211uZ((InterfaceC6123mk1) interfaceC2232Vl2, 0));
                            nu1 = ug2;
                        } catch (Throwable th3) {
                            nu1 = new NU1(th3);
                        }
                        if (OU1.a(nu1) != null) {
                            ((InterfaceC0139Bi0) interfaceC2232Vl2.getValue()).k(enumC7943tZ);
                        }
                    } else {
                        Object systemService2 = context2.getSystemService("keyguard");
                        KeyguardManager keyguardManager2 = systemService2 instanceof KeyguardManager ? (KeyguardManager) systemService2 : null;
                        Intent intentCreateConfirmDeviceCredentialIntent = keyguardManager2 != null ? keyguardManager2.createConfirmDeviceCredentialIntent(str3, AbstractC8765wc3.h(context2, R.string.settings_safety_lock_credential_subtitle, new Object[0])) : null;
                        if (intentCreateConfirmDeviceCredentialIntent == null) {
                            ((InterfaceC0139Bi0) interfaceC2232Vl2.getValue()).k(enumC7943tZ);
                        } else {
                            try {
                                ((BU0) this.S).f(intentCreateConfirmDeviceCredentialIntent);
                                nu2 = ug2;
                            } catch (Throwable th4) {
                                nu2 = new NU1(th4);
                            }
                            if (OU1.a(nu2) != null) {
                                ((InterfaceC0139Bi0) interfaceC2232Vl2.getValue()).k(enumC7943tZ);
                            }
                        }
                    }
                } else {
                    ((InterfaceC0139Bi0) interfaceC2232Vl2.getValue()).k(enumC7943tZ);
                }
                return ug2;
            case 16:
                C2628Zg2 c2628Zg2 = (C2628Zg2) this.R;
                C1192Ll1 c1192Ll1 = (C1192Ll1) this.Q;
                c2628Zg2.add(c1192Ll1);
                return new C9406z1((VZ) this.S, c1192Ll1, c2628Zg2, i11);
            case TYPE_SINT32_VALUE:
                InterfaceC3047bF2 interfaceC3047bF2 = (InterfaceC3047bF2) obj;
                C4859i20 c4859i20 = (C4859i20) interfaceC3047bF2;
                if (((ViewOnDragListenerC4323g20) ((C6608oa) S03.i((C4859i20) this.Q)).getDragAndDropManager()).b.contains(c4859i20)) {
                    DragEvent dragEvent = (DragEvent) ((LW1) this.S).P;
                    if (AbstractC9162y53.b(c4859i20, R73.a(dragEvent.getX(), dragEvent.getY()))) {
                        ((C5766lQ1) this.R).O = interfaceC3047bF2;
                        return EnumC2779aF2.Q;
                    }
                }
                return EnumC2779aF2.O;
            case TYPE_SINT64_VALUE:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                boolean zU = ((InterfaceC3145bd1) this.R).u();
                M20 m20 = (M20) this.Q;
                float fD = zU ? m20.b0.f().d(((RY) m20.b0.h).getValue()) : m20.b0.s();
                EnumC1855Rv1 enumC1855Rv1 = m20.d0;
                AbstractC4112fE1.d(abstractC4112fE1, (AbstractC4380gE1) this.S, AbstractC7404rY0.l(enumC1855Rv1 == EnumC1855Rv1.P ? fD : 0.0f), AbstractC7404rY0.l(enumC1855Rv1 == EnumC1855Rv1.O ? fD : 0.0f));
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new C1954Su0((Context) this.R, (InterfaceC7594sE2) obj, (InterfaceC0139Bi0) this.Q, (List) this.S);
            case 20:
                QU1 qu1 = (QU1) obj;
                InterfaceC2232Vl2 interfaceC2232Vl3 = (InterfaceC2232Vl2) this.R;
                qu1.b(interfaceC2232Vl3 != null ? ((Number) interfaceC2232Vl3.getValue()).floatValue() : 1.0f);
                InterfaceC2232Vl2 interfaceC2232Vl4 = (InterfaceC2232Vl2) this.Q;
                qu1.i(interfaceC2232Vl4 != null ? ((Number) interfaceC2232Vl4.getValue()).floatValue() : 1.0f);
                qu1.l(interfaceC2232Vl4 != null ? ((Number) interfaceC2232Vl4.getValue()).floatValue() : 1.0f);
                InterfaceC2232Vl2 interfaceC2232Vl5 = (InterfaceC2232Vl2) this.S;
                qu1.s(interfaceC2232Vl5 != null ? ((BE2) interfaceC2232Vl5.getValue()).a : BE2.b);
                return UG2.a;
            case 21:
                int iOrdinal = ((Z60) obj).ordinal();
                C4616h70 c4616h70 = (C4616h70) this.Q;
                B80 b80 = (B80) this.S;
                if (iOrdinal == 0) {
                    C5530kY1 c5530kY1 = c4616h70.a.d;
                    if (c5530kY1 != null) {
                        be2 = new BE2(c5530kY1.b);
                    } else {
                        C5530kY1 c5530kY2 = b80.a.d;
                        if (c5530kY2 != null) {
                            be2 = new BE2(c5530kY2.b);
                        }
                    }
                } else if (iOrdinal == 1) {
                    be2 = (BE2) this.R;
                } else {
                    if (iOrdinal != 2) {
                        throw new C6288nN();
                    }
                    C5530kY1 c5530kY3 = b80.a.d;
                    if (c5530kY3 != null) {
                        be2 = new BE2(c5530kY3.b);
                    } else {
                        C5530kY1 c5530kY4 = c4616h70.a.d;
                        if (c5530kY4 != null) {
                            be2 = new BE2(c5530kY4.b);
                        }
                    }
                }
                return new BE2(be2 != null ? be2.a : BE2.b);
            case 22:
                String string5 = AbstractC5868ln2.s0((String) obj).toString();
                if (string5.length() != 0) {
                    try {
                        nu3 = new JSONObject(string5);
                    } catch (Throwable th5) {
                        nu3 = new NU1(th5);
                    }
                    boolean z6 = nu3 instanceof NU1;
                    Object obj5 = nu3;
                    if (z6) {
                        obj5 = null;
                    }
                    JSONObject jSONObject = (JSONObject) obj5;
                    if (jSONObject != null) {
                        if (jSONObject.has("patch")) {
                            ((ArrayList) this.Q).add(jSONObject);
                        } else {
                            ((C9169y70) this.R).getClass();
                            long jOptLong = jSONObject.optLong("id", 0L);
                            if (jOptLong != 0) {
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ctx");
                                if (jSONObjectOptJSONObject == null) {
                                    jSONObjectOptJSONObject = new JSONObject();
                                }
                                JSONObject jSONObject2 = jSONObjectOptJSONObject;
                                long jOptLong2 = jSONObject.optLong("at", jOptLong);
                                String strOptString = jSONObject.optString("kind");
                                EnumC7293r70 enumC7293r70 = EnumC7293r70.Q;
                                try {
                                    nu4 = EnumC7293r70.valueOf(strOptString);
                                } catch (Throwable th6) {
                                    nu4 = new NU1(th6);
                                }
                                Object obj6 = enumC7293r70;
                                if (!(nu4 instanceof NU1)) {
                                    obj6 = nu4;
                                }
                                EnumC7293r70 enumC7293r71 = (EnumC7293r70) ((Enum) obj6);
                                String strOptString2 = jSONObject.optString("summary");
                                String strOptString3 = jSONObject.optString("actor");
                                S2 s2 = S2.Q;
                                try {
                                    nu5 = S2.valueOf(strOptString3);
                                } catch (Throwable th7) {
                                    nu5 = new NU1(th7);
                                }
                                Object obj7 = s2;
                                if (!(nu5 instanceof NU1)) {
                                    obj7 = nu5;
                                }
                                S2 s3 = (S2) ((Enum) obj7);
                                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tools");
                                Q50 q50 = Q50.O;
                                if (jSONArrayOptJSONArray == null) {
                                    list = q50;
                                } else {
                                    ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                                    ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                                    Iterator it4 = zb0O.iterator();
                                    while (((YB0) it4).hasNext()) {
                                        arrayList.add(jSONArrayOptJSONArray.optString(((TB0) it4).a()));
                                    }
                                    list = arrayList;
                                }
                                int iOptInt = jSONObject2.optInt("h");
                                int iOptInt2 = jSONObject2.optInt("d");
                                boolean zOptBoolean = jSONObject2.optBoolean("we");
                                boolean zOptBoolean2 = jSONObject2.optBoolean("chg");
                                String strOptString4 = jSONObject2.optString("net", "none");
                                boolean zOptBoolean3 = jSONObject2.optBoolean("hp");
                                boolean zOptBoolean4 = jSONObject2.optBoolean("scr");
                                String strOptString5 = jSONObject2.optString("fg");
                                String str4 = strOptString5.length() > 0 ? strOptString5 : null;
                                String strOptString6 = jSONObject2.optString("reg", "solo");
                                String strOptString7 = jSONObject2.optString("loc");
                                C7026q70 c7026q70 = new C7026q70(iOptInt, iOptInt2, zOptBoolean, zOptBoolean2, strOptString4, zOptBoolean3, zOptBoolean4, str4, strOptString6, strOptString7.length() > 0 ? strOptString7 : null);
                                String strOptString8 = jSONObject.optString("outcome");
                                if (strOptString8.length() <= 0) {
                                    strOptString8 = null;
                                }
                                if (strOptString8 != null) {
                                    try {
                                        nu6 = EnumC2167Uv1.valueOf(strOptString8);
                                    } catch (Throwable th8) {
                                        nu6 = new NU1(th8);
                                    }
                                    boolean z7 = nu6 instanceof NU1;
                                    Object obj8 = nu6;
                                    if (z7) {
                                        obj8 = null;
                                    }
                                    enumC2167Uv1 = (EnumC2167Uv1) obj8;
                                } else {
                                    enumC2167Uv1 = null;
                                }
                                String strOptString9 = jSONObject.optString("fail");
                                if (strOptString9.length() <= 0) {
                                    strOptString9 = null;
                                }
                                if (strOptString9 != null) {
                                    try {
                                        nu7 = EnumC2606Zb0.valueOf(strOptString9);
                                    } catch (Throwable th9) {
                                        nu7 = new NU1(th9);
                                    }
                                    enumC2606Zb0 = (EnumC2606Zb0) (nu7 instanceof NU1 ? null : nu7);
                                }
                                EnumC2606Zb0 enumC2606Zb1 = enumC2606Zb0;
                                boolean zOptBoolean5 = jSONObject.optBoolean("consumed");
                                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("links");
                                if (jSONArrayOptJSONArray2 == null) {
                                    list2 = q50;
                                } else {
                                    ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
                                    ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(zb0O2, 10));
                                    Iterator it5 = zb0O2.iterator();
                                    while (((YB0) it5).hasNext()) {
                                        arrayList2.add(Long.valueOf(jSONArrayOptJSONArray2.optLong(((TB0) it5).a())));
                                    }
                                    list2 = arrayList2;
                                }
                                c6758p70 = new C6758p70(jOptLong, jOptLong2, enumC7293r71, strOptString2, s3, list, c7026q70, enumC2167Uv1, enumC2606Zb1, zOptBoolean5, list2);
                            }
                            if (c6758p70 != null) {
                                ((LinkedHashMap) this.S).put(Long.valueOf(c6758p70.a), c6758p70);
                            }
                        }
                    }
                    break;
                }
                return UG2.a;
            case 23:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue2 = bool.booleanValue();
                C3166bh2 c3166bh2 = (C3166bh2) this.R;
                D70 d70 = (D70) this.Q;
                c3166bh2.put(d70, bool);
                ((V70) this.S).a.edit().putBoolean(d70.O, zBooleanValue2).apply();
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C0751Hf0 c0751Hf0 = (C0751Hf0) obj;
                if (AbstractC2894ag3.b(c0751Hf0, (C0751Hf0) this.R)) {
                    zBooleanValue = false;
                } else {
                    if (AbstractC2894ag3.b(c0751Hf0, ((b) this.S).f)) {
                        throw new IllegalStateException("Focus search landed at the root.".toString());
                    }
                    zBooleanValue = ((Boolean) ((InterfaceC0139Bi0) this.Q).k(c0751Hf0)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 25:
                C6009mK0 c6009mK0 = (C6009mK0) obj;
                List list3 = (List) this.R;
                int size = list3.size();
                ArrayList arrayList3 = (ArrayList) list3;
                c6009mK0.j(size, new C2393Xa(18, arrayList3), new C2393Xa(19, arrayList3), new JN(new C6674oo0(arrayList3, (InterfaceC0139Bi0) this.Q, 1), true, -632812321));
                C6009mK0.i(c6009mK0, "gz_add", new JN(new C9416z3(i9, (TZ0) ((InterfaceC0035Ai0) this.S)), true, 1782351051), 2);
                return UG2.a;
            case 26:
                float[] fArr = (float[]) obj;
                C1954Su0 c1954Su0 = (C1954Su0) this.S;
                int i15 = c1954Su0.P;
                C2650Zm0 c2650Zm2 = new C2650Zm0(c1954Su0, i10);
                int i16 = i15 + 1;
                AU2 au2 = (AU2) this.Q;
                int i17 = au2.c;
                if (i17 == 0) {
                    i = 0;
                } else if (i15 <= 0 || (i2 = au2.g) <= 0 || fArr.length == 0 || fArr.length % i16 != 0) {
                    i = i17;
                } else {
                    int length = fArr.length / i16;
                    Iterator it6 = au2.a.iterator();
                    int i18 = 0;
                    int i19 = 0;
                    while (it6.hasNext()) {
                        C9534zU2 c9534zU2 = (C9534zU2) it6.next();
                        boolean z8 = c9534zU2.c;
                        int i20 = c9534zU2.b;
                        if (z8) {
                            C2650Zm0 c2650Zm3 = c2650Zm2;
                            long j7 = length;
                            long j8 = i2;
                            int i21 = (int) ((((long) i19) * j7) / j8);
                            i5 = i19;
                            i6 = i20;
                            int i22 = (int) ((((((long) (i19 + i20)) * j7) + j8) - 1) / j8);
                            if (i22 > length) {
                                i22 = length;
                            }
                            if (i21 > 0) {
                                int i23 = (i21 - 1) * i16;
                                i7 = 0;
                                for (int i24 = 1; i24 < i16; i24++) {
                                    if (fArr[i23 + i24] > fArr[i23 + i7]) {
                                        i7 = i24;
                                    }
                                }
                            } else {
                                i7 = -1;
                            }
                            double d = 0.0d;
                            int i25 = 0;
                            int i26 = 0;
                            while (i21 < i22) {
                                int i27 = i21 * i16;
                                int i28 = i22;
                                Iterator it7 = it6;
                                int i29 = 0;
                                for (int i30 = 1; i30 < i16; i30++) {
                                    if (fArr[i27 + i30] > fArr[i27 + i29]) {
                                        i29 = i30;
                                    }
                                }
                                if (i29 == i15 || i29 == i7) {
                                    c2650Zm1 = c2650Zm3;
                                } else {
                                    c2650Zm1 = c2650Zm3;
                                    int iIntValue2 = ((Number) c2650Zm1.k(Integer.valueOf(i29))).intValue();
                                    if (iIntValue2 >= 0) {
                                        double dExp = Math.exp(fArr[i27 + i29]) + d;
                                        i8 = 1;
                                        i25++;
                                        i26 += iIntValue2;
                                        d = dExp;
                                    }
                                    i21 += i8;
                                    i16 = i16;
                                    i7 = i29;
                                    c2650Zm3 = c2650Zm1;
                                    i22 = i28;
                                    it6 = it7;
                                    i15 = i15;
                                }
                                i8 = 1;
                                i21 += i8;
                                i16 = i16;
                                i7 = i29;
                                c2650Zm3 = c2650Zm1;
                                i22 = i28;
                                it6 = it7;
                                i15 = i15;
                            }
                            i4 = i15;
                            it2 = it6;
                            c2650Zm0 = c2650Zm3;
                            i3 = i16;
                            float f3 = i25 == 0 ? 0.0f : (float) (d / ((double) i25));
                            if (i26 <= 0 || f3 < 0.55f || (i26 <= 3 && f3 < 0.75f)) {
                                i18++;
                            }
                        } else {
                            i3 = i16;
                            i4 = i15;
                            it2 = it6;
                            i5 = i19;
                            i6 = i20;
                            c2650Zm0 = c2650Zm2;
                        }
                        i19 = i5 + i6;
                        i16 = i3;
                        c2650Zm2 = c2650Zm0;
                        it6 = it2;
                        i15 = i4;
                    }
                    i = i18;
                }
                ((C5230jQ1) this.R).O = i;
                return UG2.a;
            case 27:
                C1750Qv0 c1750Qv0 = (C1750Qv0) this.R;
                HashMap map2 = c1750Qv0.D;
                C9113xv0 c9113xv0 = (C9113xv0) this.Q;
                VX vx = (VX) this.S;
                synchronized (map2) {
                    if (c1750Qv0.D.get(c9113xv0) == vx) {
                        c1750Qv0.D.remove(c9113xv0);
                    }
                    break;
                }
                return UG2.a;
            case 28:
                return c(obj);
            default:
                C1625Pq c1625Pq2 = new C1625Pq(i11, (C7180qh0) this.Q, (C6517oD0) this.S);
                InterfaceC6289nN0 interfaceC6289nN3 = (InterfaceC6289nN0) this.R;
                interfaceC6289nN3.f().a(c1625Pq2);
                return new C4317g1(interfaceC6289nN3, c1625Pq2, i10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A1(Context context, List list) {
        super(1);
        this.P = 19;
        C6724p01 c6724p01 = C6724p01.p0;
        this.R = context;
        this.Q = c6724p01;
        this.S = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A1(Object obj, Object obj2, InterfaceC0139Bi0 interfaceC0139Bi0, int i) {
        super(1);
        this.P = i;
        this.R = obj;
        this.S = obj2;
        this.Q = interfaceC0139Bi0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A1(Object obj, Object obj2, Object obj3, int i) {
        super(1);
        this.P = i;
        this.R = obj;
        this.Q = obj2;
        this.S = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A1(Object obj, Object obj2, Object obj3, int i, boolean z) {
        super(1);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
    }
}
