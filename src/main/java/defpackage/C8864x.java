package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Set;

/* JADX INFO: renamed from: x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8864x extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8864x(C7639sQ c7639sQ, AbstractC3442cj1 abstractC3442cj1) {
        super(0);
        this.P = 18;
        this.Q = c7639sQ;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x036c  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        SharedPreferences sharedPreferences;
        boolean zH;
        boolean z = true;
        z = true;
        z = true;
        InterfaceC4174fU interfaceC4174fU = null;
        int i = 0;
        boolean z2 = false;
        i = 0;
        switch (this.P) {
            case 0:
                ((H) this.Q).i0.a();
                return Boolean.TRUE;
            case 1:
                ((C8890x5) this.Q).o();
                return UG2.a;
            case 2:
                G6 g6 = (G6) this.Q;
                g6.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = g6.b;
                if (j <= 0) {
                    long j2 = g6.e > 0 ? jCurrentTimeMillis - g6.e : -1L;
                    Set set = AbstractC4779hj.a;
                    long j3 = jCurrentTimeMillis - g6.a;
                    boolean z3 = g6.f;
                    boolean z4 = g6.c;
                    if (j3 >= 6000 || (!z3 ? !((!z4 || j2 < 0) && j2 < 400) : j3 >= 4500)) {
                        z = false;
                    }
                } else if (jCurrentTimeMillis - g6.a >= j) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                X7 x7 = (X7) this.Q;
                InterfaceC0139Bi0 interfaceC0139Bi0 = x7.h;
                StringBuilder sb = new StringBuilder("AGENTIC llm slow no_first_byte_ms=");
                long j4 = x7.g;
                sb.append(j4);
                sb.append(" model=");
                sb.append(x7.b);
                interfaceC0139Bi0.k(sb.toString());
                return new Q7(EnumC6297nP0.Y, AbstractC2951au1.f(j4, "nothing from the model in ", " ms"), null, 0, null, null, 60);
            case 4:
                AbstractC8746wY2.f(((C2189Vb) this.Q).Q, null);
                return UG2.a;
            case 5:
                C5012ic c5012ic = (C5012ic) this.Q;
                c5012ic.X.setValue(Boolean.valueOf(true ^ ((Boolean) c5012ic.X.getValue()).booleanValue()));
                return UG2.a;
            case 6:
                B53.a((C5278jc) this.Q);
                return UG2.a;
            case 7:
                ((C9029xc) this.Q).b = null;
                return UG2.a;
            case 8:
                return (C0950Jd) this.Q;
            case 9:
                return (C9082xn1) ((C6516oD) this.Q).b.getValue();
            case 10:
                SD0 sd0 = (SD0) this.Q;
                if (sd0 != null && sd0.c()) {
                    i = 1;
                }
                return Boolean.valueOf(i ^ 1);
            case 11:
                C9203yF c9203yF = C9203yF.a;
                C9203yF.b(Long.valueOf(((C1159Ld0) this.Q).a));
                return UG2.a;
            case 12:
                C9203yF c9203yF2 = C9203yF.a;
                C9203yF.i(new C5724lG((BI) this.Q, interfaceC4174fU, i));
                return UG2.a;
            case TYPE_UINT32_VALUE:
                C9203yF c9203yF3 = C9203yF.a;
                C9203yF.i(new C5724lG((CI) this.Q, interfaceC4174fU, z ? 1 : 0));
                return UG2.a;
            case TYPE_ENUM_VALUE:
                return new SL(((ZI) this.Q).b, null, null, null, null);
            case TYPE_SFIXED32_VALUE:
                ((JK) this.Q).postInvalidateOnAnimation();
                return UG2.a;
            case 16:
                return ((Iterable) this.Q).iterator();
            case TYPE_SINT32_VALUE:
                InterfaceC0035Ai0 interfaceC0035Ai0 = ((TM) this.Q).w0;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
                return Boolean.TRUE;
            case TYPE_SINT64_VALUE:
                throw null;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C9519zR c9519zR = (C9519zR) this.Q;
                Context context = c9519zR.a;
                try {
                    try {
                        SharedPreferences sharedPreferencesCreate = EncryptedSharedPreferences.create(context, "maya_connectors_secure", new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
                        c9519zR.d(sharedPreferencesCreate);
                        return sharedPreferencesCreate;
                    } catch (Exception unused) {
                        context.deleteSharedPreferences("maya_connectors_secure");
                        try {
                            Context context2 = c9519zR.a;
                            sharedPreferences = EncryptedSharedPreferences.create(context2, "maya_connectors_secure", new MasterKey.Builder(context2).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
                            c9519zR.d(sharedPreferences);
                            break;
                        } catch (Exception unused2) {
                            sharedPreferences = context.getSharedPreferences("maya_connectors_secure_fallback", 0);
                        }
                        return sharedPreferences;
                    }
                } catch (Throwable unused3) {
                    Context context3 = c9519zR.a;
                    sharedPreferences = EncryptedSharedPreferences.create(context3, "maya_connectors_secure", new MasterKey.Builder(context3).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
                    c9519zR.d(sharedPreferences);
                    return sharedPreferences;
                }
            case 20:
                return ((C3875eM0) this.Q).d();
            case 21:
                return new C4365gA2((EnumC1855Rv1) this.Q, 0.0f);
            case 22:
                C5398k30 c5398k30 = (C5398k30) this.Q;
                GY gy = (GY) c5398k30.b.getValue();
                if (gy != null) {
                    return Float.valueOf(gy.C(AbstractC7203qm1.a));
                }
                throw new IllegalArgumentException(("The density on DrawerState (" + c5398k30 + ") was not set. Did you use DrawerState with the ModalNavigationDrawer or DismissibleNavigationDrawer composables?").toString());
            case 23:
                C7843tA c7843tA = (C7843tA) this.Q;
                c7843tA.getClass();
                c7843tA.d = new W90(SystemClock.elapsedRealtime());
                c7843tA.f = false;
                C2544Yl2 c2544Yl2 = c7843tA.h;
                CA ca = new CA();
                c2544Yl2.getClass();
                c2544Yl2.j(null, ca);
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C1478Of0 c1478Of0 = (C1478Of0) this.Q;
                AbstractC2902ai1 abstractC2902ai1B = c1478Of0.O;
                C8266uk1 c8266uk1 = null;
                while (true) {
                    Z80 z80 = Z80.r0;
                    if (abstractC2902ai1B == null) {
                        AbstractC2902ai1 abstractC2902ai1 = c1478Of0.O;
                        if (!abstractC2902ai1.a0) {
                            throw new IllegalStateException("visitChildren called on an unattached node".toString());
                        }
                        C8266uk1 c8266uk2 = new C8266uk1(new AbstractC2902ai1[16]);
                        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.T;
                        if (abstractC2902ai2 == null) {
                            S03.a(c8266uk2, abstractC2902ai1);
                        } else {
                            c8266uk2.c(abstractC2902ai2);
                        }
                        while (c8266uk2.m()) {
                            AbstractC2902ai1 abstractC2902ai1B2 = (AbstractC2902ai1) c8266uk2.o(c8266uk2.Q - 1);
                            if ((abstractC2902ai1B2.R & 1024) == 0) {
                                S03.a(c8266uk2, abstractC2902ai1B2);
                            } else {
                                while (true) {
                                    if (abstractC2902ai1B2 == null) {
                                        continue;
                                    } else if ((abstractC2902ai1B2.Q & 1024) != 0) {
                                        C8266uk1 c8266uk3 = null;
                                        while (true) {
                                            if (abstractC2902ai1B2 == null) {
                                                continue;
                                            } else if (abstractC2902ai1B2 instanceof C0751Hf0) {
                                                C0751Hf0 c0751Hf0 = (C0751Hf0) abstractC2902ai1B2;
                                                zH = c0751Hf0.Q0().a ? N83.h(c0751Hf0) : AbstractC6086mc3.n(c0751Hf0, 7, z80);
                                            } else {
                                                if ((abstractC2902ai1B2.Q & 1024) != 0 && (abstractC2902ai1B2 instanceof AbstractC5260jY)) {
                                                    int i2 = 0;
                                                    for (AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) abstractC2902ai1B2).c0; abstractC2902ai3 != null; abstractC2902ai3 = abstractC2902ai3.T) {
                                                        if ((abstractC2902ai3.Q & 1024) != 0) {
                                                            i2++;
                                                            if (i2 == 1) {
                                                                abstractC2902ai1B2 = abstractC2902ai3;
                                                            } else {
                                                                if (c8266uk3 == null) {
                                                                    c8266uk3 = new C8266uk1(new AbstractC2902ai1[16]);
                                                                }
                                                                if (abstractC2902ai1B2 != null) {
                                                                    c8266uk3.c(abstractC2902ai1B2);
                                                                    abstractC2902ai1B2 = null;
                                                                }
                                                                c8266uk3.c(abstractC2902ai3);
                                                            }
                                                        }
                                                    }
                                                    if (i2 == 1) {
                                                    }
                                                }
                                                abstractC2902ai1B2 = S03.b(c8266uk3);
                                            }
                                        }
                                    } else {
                                        abstractC2902ai1B2 = abstractC2902ai1B2.T;
                                    }
                                }
                            }
                        }
                        return Boolean.valueOf(z2);
                    }
                    if (abstractC2902ai1B instanceof C0751Hf0) {
                        C0751Hf0 c0751Hf1 = (C0751Hf0) abstractC2902ai1B;
                        zH = c0751Hf1.Q0().a ? N83.h(c0751Hf1) : AbstractC6086mc3.n(c0751Hf1, 7, z80);
                    } else {
                        if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                            int i3 = 0;
                            for (AbstractC2902ai1 abstractC2902ai4 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai4 != null; abstractC2902ai4 = abstractC2902ai4.T) {
                                if ((abstractC2902ai4.Q & 1024) != 0) {
                                    i3++;
                                    if (i3 == 1) {
                                        abstractC2902ai1B = abstractC2902ai4;
                                    } else {
                                        if (c8266uk1 == null) {
                                            c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                        }
                                        if (abstractC2902ai1B != null) {
                                            c8266uk1.c(abstractC2902ai1B);
                                            abstractC2902ai1B = null;
                                        }
                                        c8266uk1.c(abstractC2902ai4);
                                    }
                                }
                            }
                            if (i3 == 1) {
                            }
                        }
                        abstractC2902ai1B = S03.b(c8266uk1);
                    }
                }
                z2 = zH;
                return Boolean.valueOf(z2);
            case 25:
                C8787wh0 c8787wh0 = (C8787wh0) this.Q;
                C8519vh0 c8519vh0 = (c8787wh0.P == null || !c8787wh0.R) ? new C8519vh0(c8787wh0.O, c8787wh0.P, new LS1(20), c8787wh0.Q, c8787wh0.S) : new C8519vh0(c8787wh0.O, new File(c8787wh0.O.getNoBackupFilesDir(), c8787wh0.P).getAbsolutePath(), new LS1(20), c8787wh0.Q, c8787wh0.S);
                c8519vh0.setWriteAheadLoggingEnabled(c8787wh0.U);
                return c8519vh0;
            case 26:
                ((AbstractTextureViewSurfaceTextureListenerC2530Yi0) this.Q).getClass();
                return UG2.a;
            case 27:
                return ((Context) ((NY) this.Q).P).getSharedPreferences("gf_spine", 0);
            case 28:
                return java.util.Base64.getEncoder().encodeToString(((C2378Ww0) this.Q).a);
            default:
                return ((C5646kz0) this.Q).a.getSharedPreferences("image_relay_talk", 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8864x(Object obj, int i) {
        super(0);
        this.P = i;
        this.Q = obj;
    }
}
