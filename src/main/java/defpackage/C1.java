package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputConnection;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class C1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1(int i, Object obj, Object obj2) {
        super(1);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws Exception {
        AccessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0 accessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0;
        InputConnection inputConnection;
        String strConcat;
        Object nu1;
        Bitmap bitmapCreateBitmap;
        Object value;
        Object value2;
        Object value3;
        CA ca;
        ArrayList arrayList;
        Object nu2;
        Bitmap bitmapCreateBitmap2;
        int i = 6;
        int i2 = 4;
        boolean z = true;
        boolean z2 = true;
        switch (this.P) {
            case 0:
                if (((EnumC3077bN0) obj) == EnumC3077bN0.ON_RESUME) {
                    AO0 ao0 = (AO0) this.Q;
                    ao0.getClass();
                    AccessibilityManager accessibilityManager = (AccessibilityManager) this.R;
                    ao0.O.setValue(Boolean.valueOf(accessibilityManager.isEnabled()));
                    accessibilityManager.addAccessibilityStateChangeListener(ao0);
                    AccessibilityManagerTouchExplorationStateChangeListenerC9508zO0 accessibilityManagerTouchExplorationStateChangeListenerC9508zO0 = ao0.P;
                    if (accessibilityManagerTouchExplorationStateChangeListenerC9508zO0 != null) {
                        accessibilityManagerTouchExplorationStateChangeListenerC9508zO0.a.setValue(Boolean.valueOf(accessibilityManager.isTouchExplorationEnabled()));
                        accessibilityManager.addTouchExplorationStateChangeListener(accessibilityManagerTouchExplorationStateChangeListenerC9508zO0);
                    }
                    if (Build.VERSION.SDK_INT >= 33 && (accessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0 = ao0.Q) != null) {
                        accessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0.a.setValue(Boolean.valueOf(AO0.c(accessibilityManager)));
                        AbstractC8972xO0.a(accessibilityManager, AbstractC8861wz0.f(accessibilityManagerAccessibilityServicesStateChangeListenerC9240yO0));
                    }
                }
                return UG2.a;
            case 1:
                AbstractC5030if3.f((WU) this.Q, null, 0, new C7813t4(null, (Context) this.R, ((Boolean) obj).booleanValue()), 3);
                return UG2.a;
            case 2:
                return ((H7) this.Q).m0(((F6) this.R).c, (String) obj);
            case 3:
                ((SD0) this.Q).g(null);
                ((C5181jE0) ((InterfaceC4414gN) this.R)).g(null);
                return UG2.a;
            case 4:
                Context context = (Context) this.Q;
                Context applicationContext = context.getApplicationContext();
                ComponentCallbacks2C1042Ka componentCallbacks2C1042Ka = (ComponentCallbacks2C1042Ka) this.R;
                applicationContext.registerComponentCallbacks(componentCallbacks2C1042Ka);
                return new C0938Ja(0, context, componentCallbacks2C1042Ka);
            case 5:
                Context context2 = (Context) this.Q;
                Context applicationContext2 = context2.getApplicationContext();
                ComponentCallbacks2C1146La componentCallbacks2C1146La = (ComponentCallbacks2C1146La) this.R;
                applicationContext2.registerComponentCallbacks(componentCallbacks2C1146La);
                return new C0938Ja(z ? 1 : 0, context2, componentCallbacks2C1146La);
            case 6:
                return new SA0((InterfaceC7062qF1) this.Q, new C8864x((C2189Vb) this.R, i2));
            case 7:
                SA0 sa0 = (SA0) this.Q;
                synchronized (sa0.c) {
                    try {
                        sa0.e = true;
                        C8266uk1 c8266uk1 = sa0.d;
                        int i3 = c8266uk1.Q;
                        if (i3 > 0) {
                            Object[] objArr = c8266uk1.O;
                            int i4 = 0;
                            do {
                                InputConnectionC5875lp1 inputConnectionC5875lp1 = (InputConnectionC5875lp1) ((WeakReference) objArr[i4]).get();
                                if (inputConnectionC5875lp1 != null && (inputConnection = inputConnectionC5875lp1.b) != null) {
                                    inputConnectionC5875lp1.a(inputConnection);
                                    inputConnectionC5875lp1.b = null;
                                }
                                i4++;
                            } while (i4 < i3);
                        }
                        sa0.d.h();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ((C2189Vb) this.R).P.a.g();
                return UG2.a;
            case 8:
                HJ1 hj1 = (HJ1) this.Q;
                hj1.setPositionProvider((JJ1) this.R);
                hj1.n();
                return new C2501Yb(0);
            case 9:
                C0114Bc c0114Bc = (C0114Bc) this.Q;
                Choreographer.FrameCallback frameCallback = (Choreographer.FrameCallback) this.R;
                synchronized (c0114Bc.R) {
                    c0114Bc.T.remove(frameCallback);
                }
                return UG2.a;
            case 10:
                ((Choreographer) ((C0322Dc) this.Q).P).removeFrameCallback((Choreographer.FrameCallback) this.R);
                return UG2.a;
            case 11:
                ((HI0) this.Q).b0(((InterfaceC3170bi1) obj).k((InterfaceC3170bi1) this.R));
                return UG2.a;
            case 12:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                float fH = ((GT) this.R).c.h();
                abstractC4112fE1.getClass();
                long jA = Kf3.a(0, 0);
                AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) this.Q;
                AbstractC4112fE1.a(abstractC4112fE1, abstractC4380gE1);
                abstractC4380gE1.p0(WB0.c(jA, abstractC4380gE1.S), fH, null);
                return UG2.a;
            case TYPE_UINT32_VALUE:
                KE2 ke2 = (KE2) obj;
                C5819ld c5819ld = (C5819ld) this.Q;
                InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) c5819ld.d.e(ke2.a());
                long j = interfaceC2232Vl2 != null ? ((C3568dC0) interfaceC2232Vl2.getValue()).a : 0L;
                InterfaceC2232Vl2 interfaceC2232Vl3 = (InterfaceC2232Vl2) c5819ld.d.e(ke2.c());
                long j2 = interfaceC2232Vl3 != null ? ((C3568dC0) interfaceC2232Vl3.getValue()).a : 0L;
                C2400Xb2 c2400Xb2 = (C2400Xb2) ((C5551kd) this.R).c.getValue();
                if (c2400Xb2 != null) {
                    InterfaceC1262Md0 interfaceC1262Md0 = (InterfaceC1262Md0) c2400Xb2.b.j(new C3568dC0(j), new C3568dC0(j2));
                    if (interfaceC1262Md0 != null) {
                        return interfaceC1262Md0;
                    }
                }
                return Ea3.f(0.0f, 0.0f, null, 7);
            case TYPE_ENUM_VALUE:
                boolean z3 = !((Boolean) ((InterfaceC0139Bi0) this.Q).k((String) obj)).booleanValue();
                Boolean boolValueOf = Boolean.valueOf(z3);
                if (z3) {
                    ((C5230jQ1) this.R).O++;
                }
                return boolValueOf;
            case TYPE_SFIXED32_VALUE:
                AbstractC4112fE1.i((AbstractC4112fE1) obj, (AbstractC4380gE1) this.Q, 0, 0, ((C1210Lq) this.R).b0, 4);
                return UG2.a;
            case 16:
                JI0 ji0 = (JI0) obj;
                ji0.b();
                InterfaceC2990b30.k(ji0, ((C2479Xv1) this.Q).a, (AbstractC8032tt) this.R, 0.0f, null, 60);
                return UG2.a;
            case TYPE_SINT32_VALUE:
                JI0 ji1 = (JI0) obj;
                ji1.b();
                InterfaceC2990b30.k(ji1, (InterfaceC0620Fy1) this.Q, (AbstractC8032tt) this.R, 0.0f, null, 60);
                return UG2.a;
            case TYPE_SINT64_VALUE:
                ((C0282Cs) this.Q).a.n((TS) this.R);
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C1841Rs c1841Rs = (C1841Rs) this.Q;
                Object obj2 = c1841Rs.P;
                C1737Qs c1737Qs = (C1737Qs) this.R;
                synchronized (obj2) {
                    c1841Rs.R.remove(c1737Qs);
                    if (c1841Rs.R.isEmpty()) {
                        c1841Rs.T.set(0);
                    }
                    break;
                }
                return UG2.a;
            case 20:
                BrowserActivity browserActivity = (BrowserActivity) this.Q;
                AbstractC5650l0 abstractC5650l0 = browserActivity.j0.h().c;
                ((C6009mK0) obj).j(abstractC5650l0.d(), new C2393Xa(i2, abstractC5650l0), new C2393Xa(5, abstractC5650l0), new JN(new C4283ft(abstractC5650l0, browserActivity, (InterfaceC0035Ai0) this.R, 0), true, -632812321));
                return UG2.a;
            case 21:
                String str = (String) obj;
                return AbstractC6079mb1.f("- ", str, " (", AbstractC1329Mu.f(new File(((ML) this.Q).e.d(((C3064bK) this.R).a), str).length(), XJ.c(str) ? " chars" : " bytes, code nahi"), ")");
            case 22:
                KeyEvent keyEvent = ((C7596sF0) obj).a;
                if (((C3875eM0) this.Q).a() == EnumC6410np0.P && keyEvent.getKeyCode() == 4 && Bg3.b(AbstractC7864tF0.h(keyEvent), 1)) {
                    ((C4901iA2) this.R).g(null);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 23:
                N7 n7 = (N7) this.Q;
                AbstractC4763hf3.a(n7, (C9489zJ1) obj);
                C7204qm2 c7204qm2 = CQ.q;
                H20 h20 = (H20) this.R;
                float fA = ((JL2) AbstractC3974ei3.a(h20, c7204qm2)).a();
                long jA2 = AbstractC4495gf3.a(fA, fA);
                if (C5475kK2.b(jA2) <= 0.0f || C5475kK2.c(jA2) <= 0.0f) {
                    Cf3.d("maximumVelocity should be a positive value. You specified=" + ((Object) C5475kK2.g(jA2)));
                    throw null;
                }
                float fB = C5475kK2.b(jA2);
                D50 d50 = (D50) n7.Q;
                float fB2 = d50.b(fB);
                float fC = C5475kK2.c(jA2);
                D50 d51 = (D50) n7.O;
                long jA3 = AbstractC4495gf3.a(fB2, d51.b(fC));
                AbstractC0450Ei.y((C6056mW[]) d50.e, null);
                d50.d = 0;
                AbstractC0450Ei.y((C6056mW[]) d51.e, null);
                d51.d = 0;
                n7.P = 0L;
                InterfaceC8659wD interfaceC8659wD = h20.h0;
                if (interfaceC8659wD != null) {
                    N20 n20 = O20.a;
                    interfaceC8659wD.s(new C5929m20(AbstractC4495gf3.a(Float.isNaN(C5475kK2.b(jA3)) ? 0.0f : C5475kK2.b(jA3), Float.isNaN(C5475kK2.c(jA3)) ? 0.0f : C5475kK2.c(jA3))));
                }
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                long j3 = ((C5393k20) obj).a;
                S20 s20 = (S20) this.R;
                long j4 = s20.q0 ? C1935Sp1.j(-1.0f, j3) : C1935Sp1.j(1.0f, j3);
                EnumC1855Rv1 enumC1855Rv1 = s20.m0;
                N20 n21 = O20.a;
                ((F9) this.Q).a(enumC1855Rv1 == EnumC1855Rv1.O ? C1935Sp1.f(j4) : C1935Sp1.e(j4));
                return UG2.a;
            case 25:
                return new C5719lE2((String) this.Q, (List) this.R, (InterfaceC7594sE2) obj);
            case 26:
                InterfaceC9154y40 interfaceC9154y40 = (InterfaceC9154y40) obj;
                String str2 = ((InterfaceC9154y40) this.Q) == interfaceC9154y40 ? " > " : "   ";
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                ((NY) this.R).getClass();
                if (interfaceC9154y40 instanceof XM) {
                    StringBuilder sb2 = new StringBuilder("CommitTextCommand(text.length=");
                    XM xm = (XM) interfaceC9154y40;
                    sb2.append(xm.a.O.length());
                    sb2.append(", newCursorPosition=");
                    strConcat = AbstractC3708dj.k(sb2, xm.b, ')');
                } else if (interfaceC9154y40 instanceof C9429z52) {
                    StringBuilder sb3 = new StringBuilder("SetComposingTextCommand(text.length=");
                    C9429z52 c9429z52 = (C9429z52) interfaceC9154y40;
                    sb3.append(c9429z52.a.O.length());
                    sb3.append(", newCursorPosition=");
                    strConcat = AbstractC3708dj.k(sb3, c9429z52.b, ')');
                } else if ((interfaceC9154y40 instanceof C9161y52) || (interfaceC9154y40 instanceof C9011xY) || (interfaceC9154y40 instanceof C9279yY) || (interfaceC9154y40 instanceof A52)) {
                    strConcat = interfaceC9154y40.toString();
                } else if (interfaceC9154y40 instanceof C1055Kd0) {
                    ((C1055Kd0) interfaceC9154y40).getClass();
                    strConcat = "FinishComposingTextCommand()";
                } else if (interfaceC9154y40 instanceof C8743wY) {
                    ((C8743wY) interfaceC9154y40).getClass();
                    strConcat = "DeleteAllCommand()";
                } else {
                    String strB = DQ1.a(interfaceC9154y40.getClass()).b();
                    if (strB == null) {
                        strB = "{anonymous EditCommand}";
                    }
                    strConcat = "Unknown EditCommand: ".concat(strB);
                }
                sb.append(strConcat);
                return sb.toString();
            case 27:
                return new P2(new J80((View) this.Q, (InterfaceC0035Ai0) this.R), i);
            case 28:
                InterfaceC1446Nx0 interfaceC1446Nx0 = (InterfaceC1446Nx0) obj;
                Context context3 = (Context) this.Q;
                C7843tA c7843tA = (C7843tA) this.R;
                try {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (!c7843tA.f && jElapsedRealtime - c7843tA.g >= 250) {
                        c7843tA.g = jElapsedRealtime;
                        Q90 q90B = Q90.m.b(context3);
                        if (q90B != null) {
                            try {
                                nu1 = interfaceC1446Nx0.z();
                            } catch (Throwable th2) {
                                nu1 = new NU1(th2);
                            }
                            if (nu1 instanceof NU1) {
                                nu1 = null;
                            }
                            Bitmap bitmap = (Bitmap) nu1;
                            if (bitmap == null) {
                                bitmapCreateBitmap = null;
                            } else {
                                int iB = interfaceC1446Nx0.p().b();
                                if (iB == 0) {
                                    bitmapCreateBitmap = bitmap;
                                } else {
                                    Matrix matrix = new Matrix();
                                    matrix.postRotate(iB);
                                    bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                                    if (bitmapCreateBitmap != bitmap) {
                                        bitmap.recycle();
                                    }
                                }
                            }
                            if (bitmapCreateBitmap != null) {
                                try {
                                    if (c7843tA.a == 2) {
                                        ArrayList arrayListB = Q90.b(q90B, bitmapCreateBitmap, c7843tA.e);
                                        C2544Yl2 c2544Yl2 = c7843tA.h;
                                        do {
                                            value3 = c2544Yl2.getValue();
                                            ca = (CA) value3;
                                            arrayList = new ArrayList(AbstractC7088qM.r(arrayListB, 10));
                                            Iterator it = arrayListB.iterator();
                                            while (it.hasNext()) {
                                                arrayList.add(M90.j(context3, (P90) it.next()));
                                            }
                                        } while (!c2544Yl2.h(value3, CA.a(ca, null, 0, 0, 0.0f, false, null, arrayList, null, 191)));
                                    } else {
                                        W90 w90 = c7843tA.d;
                                        T90 t90A = w90.a(Q90.c(q90B, bitmapCreateBitmap), bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), jElapsedRealtime);
                                        if (t90A instanceof R90) {
                                            C2544Yl2 c2544Yl3 = c7843tA.h;
                                            do {
                                                value2 = c2544Yl3.getValue();
                                            } while (!c2544Yl3.h(value2, CA.a((CA) value2, null, 0, ((R90) t90A).a, w90.h, w90.i, null, null, null, 227)));
                                        } else if (t90A instanceof S90) {
                                            w90.b(q90B.d(bitmapCreateBitmap, ((S90) t90A).a), ((S90) t90A).b, jElapsedRealtime);
                                            C2544Yl2 c2544Yl4 = c7843tA.h;
                                            do {
                                                value = c2544Yl4.getValue();
                                            } while (!c2544Yl4.h(value, CA.a((CA) value, w90.a, w90.b.size(), 0, 0.0f, true, null, null, null, 224)));
                                            if (w90.a != V90.P) {
                                                z2 = false;
                                            }
                                            if (z2) {
                                                M90.i(c7843tA, w90);
                                            }
                                        }
                                    }
                                } finally {
                                    bitmapCreateBitmap.recycle();
                                }
                            }
                        }
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        File file = AbstractC3806e6.a;
                        String simpleName = th3.getClass().getSimpleName();
                        String message = th3.getMessage();
                        AbstractC3806e6.c("FACE capture frame failed " + simpleName + ": " + (message != null ? AbstractC5868ln2.p0(120, message) : null));
                    } finally {
                        interfaceC1446Nx0.close();
                    }
                    break;
                }
                return UG2.a;
            default:
                InterfaceC1446Nx0 interfaceC1446Nx1 = (InterfaceC1446Nx0) obj;
                Context context4 = (Context) this.Q;
                VQ0 vq0 = (VQ0) this.R;
                try {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime2 - vq0.e >= 250 && !((YQ0) vq0.h.getValue()).a.a()) {
                        vq0.e = jElapsedRealtime2;
                        Q90 q90B2 = Q90.m.b(context4);
                        if (q90B2 != null) {
                            try {
                                nu2 = interfaceC1446Nx1.z();
                            } catch (Throwable th4) {
                                nu2 = new NU1(th4);
                            }
                            if (nu2 instanceof NU1) {
                                nu2 = null;
                            }
                            Bitmap bitmap2 = (Bitmap) nu2;
                            if (bitmap2 == null) {
                                bitmapCreateBitmap2 = null;
                            } else {
                                int iB2 = interfaceC1446Nx1.p().b();
                                if (iB2 == 0) {
                                    bitmapCreateBitmap2 = bitmap2;
                                } else {
                                    int width = bitmap2.getWidth();
                                    int height = bitmap2.getHeight();
                                    Matrix matrix2 = new Matrix();
                                    matrix2.postRotate(iB2);
                                    bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap2, 0, 0, width, height, matrix2, true);
                                    if (bitmapCreateBitmap2 != bitmap2) {
                                        bitmap2.recycle();
                                    }
                                }
                            }
                            if (bitmapCreateBitmap2 != null) {
                                try {
                                    C1547Ow1 c1547Ow1B = AbstractC5808la3.b(vq0.d, Q90.b(q90B2, bitmapCreateBitmap2, vq0.c));
                                    if (c1547Ow1B.a() && jElapsedRealtime2 - vq0.g > 1000) {
                                        vq0.g = jElapsedRealtime2;
                                        int width2 = bitmapCreateBitmap2.getWidth();
                                        int height2 = bitmapCreateBitmap2.getHeight();
                                        Matrix matrix3 = new Matrix();
                                        matrix3.preScale(-1.0f, 1.0f);
                                        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(bitmapCreateBitmap2, 0, 0, width2, height2, matrix3, true);
                                        vq0.f = C1799Rh1.r(bitmapCreateBitmap3, 0, 6);
                                        bitmapCreateBitmap3.recycle();
                                    }
                                    synchronized (vq0.a) {
                                        vq0.b.a(c1547Ow1B, SystemClock.elapsedRealtime());
                                        vq0.a();
                                    }
                                    bitmapCreateBitmap2.recycle();
                                } catch (Throwable th5) {
                                    bitmapCreateBitmap2.recycle();
                                    throw th5;
                                }
                            }
                        }
                    }
                    break;
                } catch (Throwable th6) {
                    try {
                        File file2 = AbstractC3806e6.a;
                        String simpleName2 = th6.getClass().getSimpleName();
                        String message2 = th6.getMessage();
                        AbstractC3806e6.c("FACELOCK frame failed " + simpleName2 + ": " + (message2 != null ? AbstractC5868ln2.p0(100, message2) : null));
                    } finally {
                        interfaceC1446Nx1.close();
                    }
                    break;
                }
                return UG2.a;
        }
    }
}
