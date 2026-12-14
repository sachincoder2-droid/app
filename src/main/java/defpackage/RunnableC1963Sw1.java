package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.Toolbar;
import com.getmaya.android.applock.voice.OwnerFingerprintActivity;
import com.getmaya.android.core.engine.turn.TurnNative;
import com.getmaya.android.tapsend.TapSendActivity;
import com.getmaya.android.ui.UnlockActivity;
import com.getmaya.android.ui.facelock.WatchmanActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Sw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1963Sw1 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    public /* synthetic */ RunnableC1963Sw1(InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.O = 8;
        C6388nj2 c6388nj2 = C6388nj2.a;
        this.P = interfaceC0139Bi0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        C6269nI0 c6269nI0A;
        boolean z;
        long j;
        float[] fArrC;
        Boolean boolValueOf;
        long[] jArrO;
        C6385nj c6385nj = null;
        bool = null;
        Boolean bool = null;
        c6385nj = null;
        switch (this.O) {
            case 0:
                EnumC2379Ww1 enumC2379Ww1 = EnumC2379Ww1.TIMEOUT;
                GD0 gd0 = OwnerFingerprintActivity.P;
                ((OwnerFingerprintActivity) this.P).a(enumC2379Ww1);
                return;
            case 1:
                ((HK1) this.P).o();
                return;
            case 2:
                C7086qL1 c7086qL1 = (C7086qL1) this.P;
                int i = c7086qL1.P;
                C6825pN0 c6825pN0 = c7086qL1.T;
                if (i == 0) {
                    c7086qL1.Q = true;
                    c6825pN0.d(EnumC3077bN0.ON_PAUSE);
                }
                if (c7086qL1.O == 0 && c7086qL1.Q) {
                    c6825pN0.d(EnumC3077bN0.ON_STOP);
                    c7086qL1.R = true;
                    return;
                }
                return;
            case 3:
                if (BZ.a.d(TW.class) != null) {
                    VO1.q((InterfaceC3807e60) this.P);
                    return;
                }
                return;
            case 4:
                C3114bW1.setRippleState$lambda$2((C3114bW1) this.P);
                return;
            case 5:
                C8890x5 c8890x5 = (C8890x5) this.P;
                synchronized (((ArrayDeque) c8890x5.e)) {
                    SharedPreferences.Editor editorEdit = ((SharedPreferences) c8890x5.b).edit();
                    String str = (String) c8890x5.c;
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) c8890x5.e).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append((String) c8890x5.d);
                    }
                    editorEdit.putString(str, sb.toString()).commit();
                    break;
                }
                return;
            case 6:
                C0142Bj c0142Bj = (C0142Bj) ((C6666om0) this.P).P;
                c0142Bj.q = true;
                if (c0142Bj.g == 2) {
                    c0142Bj.a();
                    return;
                }
                return;
            case 7:
                View view = (View) this.P;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 8:
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.P;
                if (C6388nj2.f == null && C6388nj2.e == null && (context = C6388nj2.d) != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        C6385nj c6385njA = AbstractC5852lj2.a(context);
                        if (c6385njA.P >= 0) {
                            C6388nj2 c6388nj2 = C6388nj2.a;
                            c6269nI0A = C6388nj2.a(context, interfaceC0139Bi0);
                        } else {
                            interfaceC0139Bi0.k("HASI head off: no embedding output");
                            c6269nI0A = null;
                        }
                        C6388nj2.g = c6269nI0A;
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        Object obj = C6388nj2.g;
                        if (obj == null) {
                            obj = "yamnet";
                        }
                        interfaceC0139Bi0.k("HASI model ready ms=" + jCurrentTimeMillis2 + " scorer=" + obj);
                        c6385nj = c6385njA;
                    } catch (C2423Xh1 e) {
                        interfaceC0139Bi0.k("HASI model waits: " + e.getMessage());
                    } catch (Throwable th) {
                        String simpleName = th.getClass().getSimpleName();
                        String message = th.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        C6388nj2.e = AbstractC5868ln2.p0(160, simpleName + ": " + message);
                        String str2 = C6388nj2.e;
                        StringBuilder sb2 = new StringBuilder("HASI model unavailable: ");
                        sb2.append(str2);
                        interfaceC0139Bi0.k(sb2.toString());
                    }
                    C6388nj2.f = c6385nj;
                }
                String str3 = C6388nj2.f != null ? "ready" : C6388nj2.e != null ? "unavailable" : "waits";
                C3302cC2 c3302cC2 = C3302cC2.a;
                boolean z2 = C3302cC2.c("heardSoundsNote", new C5911ly1[0]) == null;
                boolean z3 = C3302cC2.c("heardSoundsTurn", new C5911ly1[0]) == null;
                String str4 = C3302cC2.f;
                StringBuilder sbD = AbstractC2868ab2.d("bundle_note=", " bundle_turn=", " bundle=", !z2, !z3);
                sbD.append(str4);
                interfaceC0139Bi0.k("HASI session model=" + str3 + " " + sbD.toString());
                return;
            case 9:
                C1496Oj2 c1496Oj2 = (C1496Oj2) this.P;
                try {
                    synchronized (c1496Oj2.e) {
                        try {
                            int iMin = Math.min(c1496Oj2.i, Math.min(c1496Oj2.h, 160000));
                            c1496Oj2.i = 0;
                            z = c1496Oj2.s;
                            c1496Oj2.s = false;
                            j = c1496Oj2.j;
                            fArrC = iMin <= 0 ? new float[0] : c1496Oj2.c(iMin);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    c1496Oj2.a(fArrC, j, true, z);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 10:
                ((C8287up2) this.P).b();
                return;
            case 11:
                C0481Ep2 c0481Ep2 = (C0481Ep2) ((C2231Vl1) this.P).R;
                if (c0481Ep2 != null) {
                    for (V v : c0481Ep2.values()) {
                        v.getClass();
                        AbstractC3672db3.d();
                        v.d();
                        v.o = true;
                    }
                    return;
                }
                return;
            case 12:
                ((C8379vA) this.P).d();
                return;
            case TYPE_UINT32_VALUE:
                C2668Zq2 c2668Zq2 = (C2668Zq2) this.P;
                c2668Zq2.g(c2668Zq2);
                return;
            case TYPE_ENUM_VALUE:
                super/*Zq2*/.i();
                return;
            case TYPE_SFIXED32_VALUE:
                Set set = TapSendActivity.n0;
                SecureRandom secureRandom = C0713Gv2.a;
                try {
                    AbstractC3946ed0.h((File) this.P);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 16:
                C9186yA2 c9186yA2 = (C9186yA2) this.P;
                c9186yA2.n = null;
                C8266uk1 c8266uk1 = c9186yA2.m;
                int i2 = c8266uk1.Q;
                if (i2 > 0) {
                    Object[] objArr = c8266uk1.O;
                    int i3 = 0;
                    boolValueOf = null;
                    do {
                        EnumC8650wA2 enumC8650wA2 = (EnumC8650wA2) objArr[i3];
                        int iOrdinal = enumC8650wA2.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                bool = Boolean.FALSE;
                            } else if ((iOrdinal == 2 || iOrdinal == 3) && !AbstractC2894ag3.b(bool, Boolean.FALSE)) {
                                boolValueOf = Boolean.valueOf(enumC8650wA2 == EnumC8650wA2.Q);
                            }
                            i3++;
                        } else {
                            bool = Boolean.TRUE;
                        }
                        boolValueOf = bool;
                        i3++;
                    } while (i3 < i2);
                } else {
                    boolValueOf = null;
                }
                c8266uk1.h();
                boolean zB = AbstractC2894ag3.b(bool, Boolean.TRUE);
                C7398rW2 c7398rW2 = c9186yA2.b;
                if (zB) {
                    ((InputMethodManager) ((InterfaceC2793aJ0) c7398rW2.Q).getValue()).restartInput((View) c7398rW2.P);
                }
                if (boolValueOf != null) {
                    if (boolValueOf.booleanValue()) {
                        ((RF0) ((C1563Pa1) c7398rW2.R).P).H();
                    } else {
                        ((RF0) ((C1563Pa1) c7398rW2.R).P).C();
                    }
                }
                if (AbstractC2894ag3.b(bool, Boolean.FALSE)) {
                    ((InputMethodManager) ((InterfaceC2793aJ0) c7398rW2.Q).getValue()).restartInput((View) c7398rW2.P);
                    return;
                }
                return;
            case TYPE_SINT32_VALUE:
                HC2 hc2 = ((Toolbar) this.P).A0;
                MenuItemC5295jf1 menuItemC5295jf1 = hc2 != null ? hc2.P : null;
                if (menuItemC5295jf1 != null) {
                    menuItemC5295jf1.collapseActionView();
                    return;
                }
                return;
            case TYPE_SINT64_VALUE:
                ((C8938xF2) this.P).getClass();
                while (true) {
                    AtomicReference atomicReference = C8938xF2.R;
                    C8670wF2 c8670wF2 = (C8670wF2) atomicReference.getAndSet(null);
                    if (c8670wF2 == null) {
                        AtomicBoolean atomicBoolean = C8938xF2.S;
                        atomicBoolean.set(false);
                        if (atomicReference.get() == null || !atomicBoolean.compareAndSet(false, true)) {
                            return;
                        }
                    } else {
                        C3791e3 c3791e3 = C8938xF2.P;
                        if (c3791e3 != null) {
                            long jNanoTime = System.nanoTime();
                            try {
                                jArrO = ((C2231Vl1) c3791e3.c).o(c8670wF2.b, c8670wF2.a);
                            } catch (Throwable unused3) {
                                jArrO = null;
                            }
                            if (jArrO != null) {
                                float fNativeScore = TurnNative.nativeScore(c3791e3.a, jArrO);
                                if (fNativeScore >= 0.0f) {
                                    c8670wF2.c.j(Float.valueOf(fNativeScore), Long.valueOf((System.nanoTime() - jNanoTime) / 1000000));
                                }
                            }
                            break;
                        }
                    }
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C5731lH2 c5731lH2 = UnlockActivity.P;
                ((UnlockActivity) this.P).a("stood aside");
                return;
            case 20:
                ((C3338cL2) this.P).o();
                return;
            case 21:
                ((C3229bx) ((C5207jK2) this.P).Z).b(null);
                return;
            case 22:
                AM2 am2 = (AM2) this.P;
                AtomicBoolean atomicBoolean2 = am2.d;
                while (true) {
                    try {
                        byte[] bArr = (byte[]) am2.c.poll();
                        if (bArr == null) {
                            atomicBoolean2.set(false);
                            return;
                        }
                        am2.a(bArr);
                    } catch (Throwable th3) {
                        atomicBoolean2.set(false);
                        throw th3;
                    }
                }
                break;
            case 23:
                ((WatchmanActivity) this.P).finish();
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                NV2 nv2 = (NV2) this.P;
                nv2.a.getAction();
                nv2.b.d(null);
                return;
            case 25:
                C3650dW2 c3650dW2 = (C3650dW2) this.P;
                c3650dW2.getClass();
                ((C6866pX1) c3650dW2.d).y(new C8019tp2(c3650dW2, 16));
                return;
            default:
                ((C7937tX1) this.P).d();
                return;
        }
    }

    public /* synthetic */ RunnableC1963Sw1(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }
}
