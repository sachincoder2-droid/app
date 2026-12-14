package defpackage;

import android.app.Activity;
import android.content.Context;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.nfc.TagLostException;
import android.nfc.tech.IsoDep;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import com.getmaya.android.tapsend.TapTransferService;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.net.Socket;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Ru2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1852Ru2 {
    public static final C7057qE0 i = new C7057qE0(14);
    public static volatile C1852Ru2 j;
    public final Context a;
    public final C2544Yl2 b;
    public final ZN1 c;
    public final C3639dU d;
    public final SecureRandom e;
    public volatile C1228Lu2 f;
    public volatile WeakReference g;
    public final C1125Ku2 h;

    /* JADX WARN: Type inference failed for: r2v8, types: [Ku2] */
    public C1852Ru2(Context context) {
        this.a = context.getApplicationContext();
        C2544Yl2 c2544Yl2A = U63.a(C4830hv2.a);
        this.b = c2544Yl2A;
        this.c = new ZN1(c2544Yl2A);
        this.d = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        this.e = new SecureRandom();
        this.h = new NfcAdapter.ReaderCallback() { // from class: Ku2
            /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:53:0x00e0  */
            /* JADX WARN: Code duplicated, block: B:54:0x0100  */
            /* JADX WARN: Code duplicated, block: B:56:0x0106  */
            /* JADX WARN: Code duplicated, block: B:57:0x0112  */
            /* JADX WARN: Code duplicated, block: B:59:0x0116  */
            /* JADX WARN: Code duplicated, block: B:60:0x013b  */
            /* JADX WARN: Code duplicated, block: B:62:0x013f  */
            /* JADX WARN: Code duplicated, block: B:64:0x0169  */
            /* JADX WARN: Code duplicated, block: B:75:0x0199  */
            /* JADX WARN: Code duplicated, block: B:78:0x01a6  */
            /* JADX WARN: Code duplicated, block: B:83:0x01c3  */
            /* JADX WARN: Code duplicated, block: B:85:0x01dc  */
            /* JADX WARN: Instruction removed from duplicated block: B:53:0x00e0, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:59:0x0116, please report this as an issue */
            /* JADX WARN: Instruction removed from duplicated block: B:62:0x013f, please report this as an issue */
            @Override // android.nfc.NfcAdapter.ReaderCallback
            public final void onTagDiscovered(Tag tag) {
                C0991Jn0 c0991Jn0;
                Object c6428nt2;
                Object c6160mt2;
                P73 p73;
                C0185Bt2 c0185Bt2;
                C4282fs2 c4282fs2;
                long jCurrentTimeMillis;
                SD0 sd0;
                C2544Yl2 c2544Yl2;
                Object value;
                Object objD;
                C1852Ru2 c1852Ru2 = this.a;
                C1228Lu2 c1228Lu2 = c1852Ru2.f;
                if (c1228Lu2 == null) {
                    return;
                }
                AbstractC6168mv2 abstractC6168mv2 = (AbstractC6168mv2) c1852Ru2.b.getValue();
                if (((abstractC6168mv2 instanceof C5900lv2) || (abstractC6168mv2 instanceof C5632kv2)) && (c0991Jn0 = c1228Lu2.e) != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    C6696ot2 c6696ot2 = C6696ot2.b;
                    IsoDep isoDep = IsoDep.get(tag);
                    boolean z = true;
                    if (isoDep == null) {
                        c6428nt2 = new C6428nt2(-1);
                    } else {
                        try {
                            try {
                                try {
                                    isoDep.setTimeout(2000);
                                    isoDep.connect();
                                    R73 r73G = AbstractC0913It2.g(isoDep.transceive(AbstractC0913It2.h()));
                                    if (r73G instanceof C0705Gt2) {
                                        c6160mt2 = new C6428nt2(((C0705Gt2) r73G).a);
                                    } else if (r73G.equals(C0601Ft2.a)) {
                                        c6160mt2 = new C6428nt2(-2);
                                    } else {
                                        if (r73G instanceof C0497Et2 ? true : r73G.equals(C0393Dt2.a)) {
                                            c6160mt2 = new C6160mt2(r73G);
                                        } else {
                                            if (!(r73G instanceof C0809Ht2)) {
                                                throw new C6288nN();
                                            }
                                            Integer numA = AbstractC0913It2.a(((C0809Ht2) r73G).a, ((C0809Ht2) r73G).b);
                                            if (numA != null) {
                                                int iIntValue = numA.intValue();
                                                if (iIntValue != c0991Jn0.P) {
                                                    c0991Jn0 = new C0991Jn0(iIntValue, (byte[]) c0991Jn0.R, (C0584Fp1) c0991Jn0.Q);
                                                }
                                                C5892lt2 c5892lt2 = new C5892lt2(AbstractC0913It2.e(isoDep.transceive(AbstractC0913It2.b(c0991Jn0))));
                                                try {
                                                    isoDep.close();
                                                } catch (Throwable unused) {
                                                }
                                                c6428nt2 = c5892lt2;
                                            } else {
                                                c6160mt2 = new C6160mt2(new C0497Et2(6));
                                            }
                                        }
                                    }
                                    try {
                                        isoDep.close();
                                    } catch (Throwable unused2) {
                                    }
                                    c6428nt2 = c6160mt2;
                                } catch (Throwable th) {
                                    try {
                                        isoDep.close();
                                    } catch (Throwable unused3) {
                                    }
                                    throw th;
                                }
                            } catch (TagLostException | IOException | IllegalStateException | SecurityException unused4) {
                                isoDep.close();
                                c6428nt2 = c6696ot2;
                                if (c6428nt2 instanceof C6428nt2) {
                                    AbstractC9172y73.d("send tap silent sw=" + Integer.toHexString(((C6428nt2) c6428nt2).b));
                                    c1852Ru2.d(C3224bv2.b);
                                    return;
                                }
                                if (c6428nt2.equals(c6696ot2)) {
                                    AbstractC9172y73.d("send tap too_short");
                                    c1852Ru2.d(C3491cv2.b);
                                    return;
                                }
                                if (c6428nt2 instanceof C6160mt2) {
                                    C6160mt2 c6160mt3 = (C6160mt2) c6428nt2;
                                    AbstractC9172y73.d("send tap refused " + C1852Ru2.c(c6160mt3.b));
                                    c1852Ru2.d(new C2956av2(c6160mt3.b));
                                    return;
                                }
                                if (c6428nt2 instanceof C5892lt2) {
                                    p73 = ((C5892lt2) c6428nt2).b;
                                    AbstractC9172y73.d("send tap answered " + C1852Ru2.c(p73) + " ms=" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                                    if (p73 instanceof C0185Bt2) {
                                        c1852Ru2.d(new C3758dv2(p73, System.currentTimeMillis()));
                                        return;
                                    }
                                    c0185Bt2 = (C0185Bt2) p73;
                                    c4282fs2 = c1228Lu2.f;
                                    if (c4282fs2 != null) {
                                        z = false;
                                    }
                                    c1228Lu2.f = c0185Bt2.b;
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    c1852Ru2.d(new C3758dv2(c0185Bt2, jCurrentTimeMillis));
                                    if (c1852Ru2.b.getValue() instanceof C5632kv2) {
                                        if (c4282fs2 != null) {
                                            c2544Yl2 = c1852Ru2.b;
                                            do {
                                                value = c2544Yl2.getValue();
                                                objD = (AbstractC6168mv2) value;
                                                if (objD instanceof C5632kv2) {
                                                    objD = C5632kv2.d((C5632kv2) objD, 80000 + jCurrentTimeMillis, 0, 9);
                                                }
                                            } while (!c2544Yl2.h(value, objD));
                                        }
                                        c1228Lu2.i = SystemClock.elapsedRealtime();
                                        sd0 = c1228Lu2.h;
                                        if (sd0 != null) {
                                            sd0.g(null);
                                        }
                                        c1228Lu2.h = AbstractC5030if3.f(c1852Ru2.d, null, 0, new C1540Ou2(c1852Ru2, c1228Lu2, c0185Bt2, null), 3);
                                        int i2 = TapTransferService.T;
                                        AbstractC8373v83.g(c1852Ru2.a);
                                    }
                                    return;
                                }
                            }
                        } catch (Throwable unused5) {
                            c6428nt2 = c6696ot2;
                        }
                    }
                    if (c6428nt2 instanceof C6428nt2) {
                        AbstractC9172y73.d("send tap silent sw=" + Integer.toHexString(((C6428nt2) c6428nt2).b));
                        c1852Ru2.d(C3224bv2.b);
                        return;
                    }
                    if (c6428nt2.equals(c6696ot2)) {
                        AbstractC9172y73.d("send tap too_short");
                        c1852Ru2.d(C3491cv2.b);
                        return;
                    }
                    if (c6428nt2 instanceof C6160mt2) {
                        C6160mt2 c6160mt4 = (C6160mt2) c6428nt2;
                        AbstractC9172y73.d("send tap refused " + C1852Ru2.c(c6160mt4.b));
                        c1852Ru2.d(new C2956av2(c6160mt4.b));
                        return;
                    }
                    if (c6428nt2 instanceof C5892lt2) {
                        p73 = ((C5892lt2) c6428nt2).b;
                        AbstractC9172y73.d("send tap answered " + C1852Ru2.c(p73) + " ms=" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                        if (p73 instanceof C0185Bt2) {
                            c1852Ru2.d(new C3758dv2(p73, System.currentTimeMillis()));
                            return;
                        }
                        c0185Bt2 = (C0185Bt2) p73;
                        c4282fs2 = c1228Lu2.f;
                        if (c4282fs2 != null && c4282fs2.equals(c0185Bt2.b)) {
                            z = false;
                        }
                        c1228Lu2.f = c0185Bt2.b;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        c1852Ru2.d(new C3758dv2(c0185Bt2, jCurrentTimeMillis));
                        if ((c1852Ru2.b.getValue() instanceof C5632kv2) && z) {
                            if (c4282fs2 != null) {
                                c2544Yl2 = c1852Ru2.b;
                                do {
                                    value = c2544Yl2.getValue();
                                    objD = (AbstractC6168mv2) value;
                                    if (objD instanceof C5632kv2) {
                                        objD = C5632kv2.d((C5632kv2) objD, 80000 + jCurrentTimeMillis, 0, 9);
                                    }
                                } while (!c2544Yl2.h(value, objD));
                            }
                            c1228Lu2.i = SystemClock.elapsedRealtime();
                            sd0 = c1228Lu2.h;
                            if (sd0 != null) {
                                sd0.g(null);
                            }
                            c1228Lu2.h = AbstractC5030if3.f(c1852Ru2.d, null, 0, new C1540Ou2(c1852Ru2, c1228Lu2, c0185Bt2, null), 3);
                            int i3 = TapTransferService.T;
                            AbstractC8373v83.g(c1852Ru2.a);
                        }
                    }
                }
            }
        };
    }

    public static String c(Object obj) {
        String hexString;
        String str;
        if (obj instanceof C0185Bt2) {
            C0185Bt2 c0185Bt2 = (C0185Bt2) obj;
            if (c0185Bt2.d) {
                return "accepted";
            }
            return "granted ttl=" + c0185Bt2.c;
        }
        if (obj instanceof C9643zt2) {
            return "cannot why=".concat(AbstractC2951au1.k(((C9643zt2) obj).b).toLowerCase(Locale.ROOT));
        }
        if (obj instanceof C0081At2) {
            hexString = Integer.toHexString(((C0081At2) obj).b);
            str = "garbage sw=";
        } else {
            if (obj instanceof C0497Et2) {
                return "cannot why=".concat(AbstractC2951au1.k(((C0497Et2) obj).a).toLowerCase(Locale.ROOT));
            }
            if (obj.equals(C9375yt2.b) ? true : obj.equals(C0393Dt2.a)) {
                return "busy";
            }
            if (obj.equals(C0289Ct2.b)) {
                return "rejected";
            }
            if (obj instanceof C0809Ht2) {
                return "ready";
            }
            if (!(obj instanceof C0705Gt2)) {
                return obj.equals(C0601Ft2.a) ? "garbage" : "other";
            }
            hexString = Integer.toHexString(((C0705Gt2) obj).a);
            str = "not_ours sw=";
        }
        return AbstractC1329Mu.h(str, hexString);
    }

    public static void f(C1852Ru2 c1852Ru2, C1228Lu2 c1228Lu2, AbstractC0493Es2 abstractC0493Es2) {
        if (c1852Ru2.f != c1228Lu2) {
            return;
        }
        if (c1228Lu2.m.get()) {
            abstractC0493Es2 = C6156ms2.b;
        }
        c1852Ru2.d(new C2164Uu2(abstractC0493Es2, 0));
    }

    public static void j(C1228Lu2 c1228Lu2) {
        c1228Lu2.m.set(true);
        Iterator it = c1228Lu2.n.iterator();
        while (it.hasNext()) {
            try {
                ((Closeable) it.next()).close();
            } catch (Throwable unused) {
            }
        }
        SD0 sd0 = c1228Lu2.g;
        if (sd0 != null) {
            sd0.g(null);
        }
        SD0 sd1 = c1228Lu2.h;
        if (sd1 != null) {
            sd1.g(null);
        }
    }

    public final void a(List list, boolean z, boolean z2) {
        AbstractC6168mv2 abstractC6168mv2 = (AbstractC6168mv2) this.b.getValue();
        if (abstractC6168mv2.a()) {
            AbstractC9172y73.d("send start_ignored state=".concat(abstractC6168mv2.b()));
            return;
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = AbstractC4818hs2.a;
        C2020Tk2 c2020Tk2 = AbstractC4818hs2.c;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        AbstractC4818hs2.c = null;
        C1228Lu2 c1228Lu2 = this.f;
        if (c1228Lu2 != null) {
            j(c1228Lu2);
        }
        C1228Lu2 c1228Lu3 = new C1228Lu2(AbstractC6552oM.q0(list), z, z2);
        this.f = c1228Lu3;
        d(C2684Zu2.b);
        d(new C2372Wu2(list.size()));
        AbstractC9172y73.d("send start files=" + list.size() + " voice=" + (z ? 1 : 0));
        GD0 gd0 = C3487cu2.m;
        C3487cu2 c3487cu2 = C3487cu2.o;
        if (c3487cu2 != null && c3487cu2.h()) {
            d(new C2164Uu2(C5888ls2.b, 0));
            return;
        }
        AbstractC0493Es2 abstractC0493Es2D = AbstractC8368v73.d(this.a);
        if (abstractC0493Es2D != null) {
            d(new C2164Uu2(abstractC0493Es2D, 0));
        } else if (list.isEmpty() || list.size() > 500) {
            d(new C2164Uu2(C6692os2.b, 0));
        } else {
            c1228Lu3.g = AbstractC5030if3.f(this.d, null, 0, new C1332Mu2(this, c1228Lu3, null), 3);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(2:90|73) */
    /* JADX WARN: Code duplicated, block: B:69:0x0138  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a1 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0182, code lost:
    
        r13.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0185, code lost:
    
        r15.remove(r13);
        r4.R = r14;
        r4.S = r0;
        r4.T = r10;
        r4.U = r11;
        r4.V = r1;
        r4.X = r8;
        r4.W = r12;
        r5 = 1;
        r4.a0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x019f, code lost:
    
        if (defpackage.R03.b(700, r4) == r3) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a1, code lost:
    
        return r3;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x019f -> B:84:0x01a2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(defpackage.C1228Lu2 r20, java.net.InetAddress r21, int r22, defpackage.InterfaceC4174fU r23) {
        /*
            Method dump skipped, instruction units count: 439
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1852Ru2.b(Lu2, java.net.InetAddress, int, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:95:0x01c4  */
    public final AbstractC6168mv2 d(AbstractC4624h83 abstractC4624h83) {
        Object value;
        AbstractC6168mv2 abstractC6168mv2;
        AbstractC6168mv2 c5900lv2;
        SD0 sd0;
        SD0 sd1;
        AbstractC6168mv2 c4294fv2;
        C2544Yl2 c2544Yl2 = this.b;
        do {
            value = c2544Yl2.getValue();
            abstractC6168mv2 = (AbstractC6168mv2) value;
            boolean z = abstractC4624h83 instanceof C2684Zu2;
            c5900lv2 = C4830hv2.a;
            if (!z) {
                if (abstractC4624h83 instanceof C2372Wu2) {
                    if (abstractC6168mv2.c() || abstractC6168mv2.equals(c5900lv2)) {
                        c4294fv2 = new C5096iv2(((C2372Wu2) abstractC4624h83).b);
                        c5900lv2 = c4294fv2;
                    } else {
                        c5900lv2 = abstractC6168mv2;
                    }
                } else if (abstractC6168mv2.c() || abstractC6168mv2.equals(c5900lv2)) {
                    c5900lv2 = abstractC6168mv2;
                } else if (abstractC4624h83 instanceof C2060Tu2) {
                    C6156ms2 c6156ms2 = C6156ms2.b;
                    C5364jv2 c5364jv2 = abstractC6168mv2 instanceof C5364jv2 ? (C5364jv2) abstractC6168mv2 : null;
                    c5900lv2 = new C4562gv2(c6156ms2, c5364jv2 != null ? c5364jv2.e : 0, AbstractC6230n83.e(abstractC6168mv2));
                } else if (abstractC4624h83 instanceof C2164Uu2) {
                    C2164Uu2 c2164Uu2 = (C2164Uu2) abstractC4624h83;
                    C5364jv2 c5364jv3 = abstractC6168mv2 instanceof C5364jv2 ? (C5364jv2) abstractC6168mv2 : null;
                    c5900lv2 = new C4562gv2(c2164Uu2.b, Math.max(c2164Uu2.c, c5364jv3 != null ? c5364jv3.e : 0), AbstractC6230n83.e(abstractC6168mv2));
                } else if (!(abstractC6168mv2 instanceof C5096iv2)) {
                    boolean z2 = abstractC6168mv2 instanceof C5900lv2;
                    C3491cv2 c3491cv2 = C3491cv2.b;
                    C3224bv2 c3224bv2 = C3224bv2.b;
                    if (z2) {
                        if (abstractC4624h83 instanceof C3758dv2) {
                            c4294fv2 = AbstractC6230n83.d(((C5900lv2) abstractC6168mv2).a, (C3758dv2) abstractC4624h83, null);
                        } else if (abstractC4624h83.equals(c3224bv2)) {
                            c4294fv2 = new C4562gv2(C8835ws2.b, 0, ((C5900lv2) abstractC6168mv2).a.b);
                        } else {
                            if (abstractC4624h83 instanceof C2956av2) {
                                c4294fv2 = AbstractC6230n83.g(((C2956av2) abstractC4624h83).b, ((C5900lv2) abstractC6168mv2).a);
                                if (c4294fv2 == null) {
                                }
                            } else if (abstractC4624h83.equals(c3491cv2)) {
                                C5900lv2 c5900lv3 = (C5900lv2) abstractC6168mv2;
                                c5900lv2 = new C5900lv2(c5900lv3.a, c5900lv3.b, 1);
                            }
                            c5900lv2 = abstractC6168mv2;
                        }
                        c5900lv2 = c4294fv2;
                    } else if (abstractC6168mv2 instanceof C5632kv2) {
                        if (abstractC4624h83 instanceof C3758dv2) {
                            C5632kv2 c5632kv2 = (C5632kv2) abstractC6168mv2;
                            c4294fv2 = AbstractC6230n83.d(c5632kv2.a, (C3758dv2) abstractC4624h83, c5632kv2);
                        } else if (abstractC4624h83 instanceof C2956av2) {
                            c4294fv2 = AbstractC6230n83.g(((C2956av2) abstractC4624h83).b, ((C5632kv2) abstractC6168mv2).a);
                            if (c4294fv2 == null) {
                                c5900lv2 = abstractC6168mv2;
                            }
                        } else if (abstractC4624h83.equals(c3491cv2)) {
                            c4294fv2 = C5632kv2.d((C5632kv2) abstractC6168mv2, 0L, 1, 7);
                        } else if (!abstractC4624h83.equals(c3224bv2) && abstractC4624h83.equals(C2268Vu2.b)) {
                            c4294fv2 = new C4026ev2(((C5632kv2) abstractC6168mv2).a);
                        } else {
                            c5900lv2 = abstractC6168mv2;
                        }
                        c5900lv2 = c4294fv2;
                    } else if (abstractC6168mv2 instanceof C4026ev2) {
                        if (abstractC4624h83 instanceof C2580Yu2) {
                            C2580Yu2 c2580Yu2 = (C2580Yu2) abstractC4624h83;
                            c4294fv2 = new C5364jv2(c2580Yu2.b, c2580Yu2.c, c2580Yu2.f, c2580Yu2.d, c2580Yu2.e);
                        } else if (abstractC4624h83 instanceof C1956Su2) {
                            C1956Su2 c1956Su2 = (C1956Su2) abstractC4624h83;
                            c4294fv2 = new C4294fv2(c1956Su2.b, c1956Su2.c);
                        } else {
                            c5900lv2 = abstractC6168mv2;
                        }
                        c5900lv2 = c4294fv2;
                    } else {
                        if (abstractC6168mv2 instanceof C5364jv2) {
                            if (abstractC4624h83 instanceof C2580Yu2) {
                                C2580Yu2 c2580Yu3 = (C2580Yu2) abstractC4624h83;
                                c4294fv2 = new C5364jv2(c2580Yu3.b, c2580Yu3.c, Math.max(c2580Yu3.f, ((C5364jv2) abstractC6168mv2).e), c2580Yu3.d, c2580Yu3.e);
                            } else if (abstractC4624h83 instanceof C1956Su2) {
                                C1956Su2 c1956Su3 = (C1956Su2) abstractC4624h83;
                                c4294fv2 = new C4294fv2(c1956Su3.b, c1956Su3.c);
                            }
                            c5900lv2 = c4294fv2;
                        }
                        c5900lv2 = abstractC6168mv2;
                    }
                } else if (abstractC4624h83 instanceof C2476Xu2) {
                    C2476Xu2 c2476Xu2 = (C2476Xu2) abstractC4624h83;
                    c4294fv2 = new C5900lv2(c2476Xu2.b, c2476Xu2.c, 0);
                    c5900lv2 = c4294fv2;
                } else {
                    c5900lv2 = abstractC6168mv2;
                }
            }
        } while (!c2544Yl2.h(value, c5900lv2));
        if (abstractC6168mv2 != c5900lv2 && !abstractC6168mv2.equals(c5900lv2)) {
            if (!abstractC6168mv2.b().equals(c5900lv2.b())) {
                AbstractC9172y73.d("send state " + abstractC6168mv2.b() + "->" + c5900lv2.b());
            }
            if (c5900lv2.c() && !abstractC6168mv2.c()) {
                C1228Lu2 c1228Lu2 = this.f;
                if (c1228Lu2 != null && (sd1 = c1228Lu2.h) != null) {
                    sd1.g(null);
                }
                if (c1228Lu2 != null && (sd0 = c1228Lu2.g) != null) {
                    sd0.g(null);
                }
                long jElapsedRealtime = c1228Lu2 != null ? SystemClock.elapsedRealtime() - c1228Lu2.j : 0L;
                if (c5900lv2 instanceof C4294fv2) {
                    C4294fv2 c4294fv3 = (C4294fv2) c5900lv2;
                    AbstractC9172y73.d("send end ok files=" + c4294fv3.a + " bytes=" + c4294fv3.b + " ms=" + jElapsedRealtime);
                    if (c1228Lu2 != null && c1228Lu2.c) {
                        InterfaceC0139Bi0 interfaceC0139Bi0 = AbstractC4818hs2.a;
                        String strH = AbstractC0094Ax.h("[SYSTEM EVENT - phone se phone file] ", c4294fv3.a, " file (", AbstractC0817Hv2.f(c4294fv3.b), ") dusre phone pe pahunch gayi. Dusre phone ne har file ka check karke pakki receive ki. Boss ko seedha bata do ki pahunch gayi. Koi tool mat chalao.");
                        C2020Tk2 c2020Tk2 = AbstractC4818hs2.c;
                        if (c2020Tk2 != null) {
                            c2020Tk2.g(null);
                        }
                        AbstractC4818hs2.c = AbstractC5030if3.f(AbstractC4818hs2.b, null, 0, new C4550gs2(strH, null), 3);
                    }
                    WeakReference weakReference = this.g;
                    if ((weakReference != null ? (Activity) weakReference.get() : null) == null) {
                        I73.j(this.a, c5900lv2);
                    }
                } else if (c5900lv2 instanceof C4562gv2) {
                    C4562gv2 c4562gv2 = (C4562gv2) c5900lv2;
                    String str = c4562gv2.a.a;
                    int i2 = c4562gv2.b;
                    int i3 = c4562gv2.c;
                    StringBuilder sbL = AbstractC1329Mu.l("send end fail=", i2, str, " delivered=", "/");
                    sbL.append(i3);
                    sbL.append(" ms=");
                    sbL.append(jElapsedRealtime);
                    AbstractC9172y73.d(sbL.toString());
                    boolean z3 = (abstractC6168mv2 instanceof C5096iv2) && c1228Lu2 != null && (c1228Lu2.l.compareAndSet(0, 2) || c1228Lu2.l.get() == 2);
                    if (c1228Lu2 != null && c1228Lu2.c && !c1228Lu2.k && !z3) {
                        InterfaceC0139Bi0 interfaceC0139Bi1 = AbstractC4818hs2.a;
                        AbstractC0493Es2 abstractC0493Es2 = c4562gv2.a;
                        int i4 = c4562gv2.b;
                        int i5 = c4562gv2.c;
                        StringBuilder sbN = AbstractC0094Ax.n("[SYSTEM EVENT - phone se phone file] File dusre phone pe NAHI gayi: ", AbstractC4818hs2.a(abstractC0493Es2), ".", (1 > i4 || i4 >= i5) ? "" : AbstractC1329Mu.e(i5, i4, " ", " me se sirf ", " file pahunchi, wo check karke rakhi gayi hain."), abstractC0493Es2.b() ? " Boss chahein to Quick Share se bhejne ki offer karo (nearby_send, mode quickshare)." : "");
                        sbN.append(" Boss ko sach bata do, 'bhej diya' mat kehna.");
                        String string = sbN.toString();
                        C2020Tk2 c2020Tk3 = AbstractC4818hs2.c;
                        if (c2020Tk3 != null) {
                            c2020Tk3.g(null);
                        }
                        AbstractC4818hs2.c = AbstractC5030if3.f(AbstractC4818hs2.b, null, 0, new C4550gs2(string, null), 3);
                    }
                    if (abstractC6168mv2.a()) {
                        WeakReference weakReference2 = this.g;
                        if ((weakReference2 != null ? (Activity) weakReference2.get() : null) == null) {
                            I73.j(this.a, c5900lv2);
                        }
                    }
                }
            }
        }
        return c5900lv2;
    }

    public final void e(Activity activity) {
        Object nu1;
        boolean zBooleanValue;
        AbstractC6168mv2 abstractC6168mv2 = (AbstractC6168mv2) this.b.getValue();
        boolean z = abstractC6168mv2 instanceof C5900lv2;
        if (z || (abstractC6168mv2 instanceof C5632kv2)) {
            C1125Ku2 c1125Ku2 = this.h;
            NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(activity);
            if (defaultAdapter != null && defaultAdapter.isEnabled()) {
                Bundle bundle = new Bundle();
                bundle.putInt("presence", 250);
                try {
                    defaultAdapter.enableReaderMode(activity, c1125Ku2, 131, bundle);
                    nu1 = Boolean.TRUE;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Object obj = Boolean.FALSE;
                if (nu1 instanceof NU1) {
                    nu1 = obj;
                }
                zBooleanValue = ((Boolean) nu1).booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                return;
            }
            AbstractC0493Es2 abstractC0493Es2D = AbstractC8368v73.d(this.a);
            if (abstractC0493Es2D == null) {
                abstractC0493Es2D = C8031ts2.b;
            }
            if (z) {
                d(new C2164Uu2(abstractC0493Es2D, 0));
            }
            AbstractC9172y73.d("send reader_refused why=" + abstractC0493Es2D.a);
        }
    }

    public final void g() {
        if (((AbstractC6168mv2) this.b.getValue()).c()) {
            this.f = null;
            d(C2684Zu2.b);
        }
    }

    public final void h() {
        C1228Lu2 c1228Lu2 = this.f;
        if (c1228Lu2 != null && ((AbstractC6168mv2) this.b.getValue()).c()) {
            a(c1228Lu2.a, c1228Lu2.c, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0293 A[Catch: all -> 0x0285, CancellationException -> 0x028f, Exception -> 0x068e, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x068e, blocks: (B:87:0x0250, B:106:0x0293), top: B:358:0x0250 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x02bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x02be  */
    /* JADX WARN: Code duplicated, block: B:116:0x02d9 A[Catch: all -> 0x02dc, TRY_LEAVE, TryCatch #23 {all -> 0x02dc, blocks: (B:114:0x02d3, B:116:0x02d9), top: B:372:0x02d3 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:120:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:123:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:128:0x033e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:129:0x033f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0350 A[Catch: all -> 0x0356, Exception -> 0x035b, CancellationException -> 0x0361, TRY_LEAVE, TryCatch #7 {Exception -> 0x035b, blocks: (B:132:0x0348, B:134:0x0350), top: B:354:0x0348 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x036c A[Catch: all -> 0x036f, TRY_LEAVE, TryCatch #31 {all -> 0x036f, blocks: (B:142:0x0366, B:144:0x036c), top: B:380:0x0366 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0388 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:148:0x0389  */
    /* JADX WARN: Code duplicated, block: B:151:0x0392 A[Catch: all -> 0x0356, CancellationException -> 0x0361, Exception -> 0x055a, TRY_ENTER, TryCatch #8 {Exception -> 0x055a, blocks: (B:130:0x0342, B:151:0x0392, B:152:0x03b0), top: B:356:0x0342 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0485 A[Catch: all -> 0x03e9, Exception -> 0x03f0, CancellationException -> 0x03f9, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x03f0, blocks: (B:159:0x03cd, B:189:0x0485, B:193:0x04e1), top: B:348:0x03cd }] */
    /* JADX WARN: Code duplicated, block: B:191:0x04dd A[Catch: all -> 0x053c, Exception -> 0x0541, CancellationException -> 0x0546, TRY_ENTER, TRY_LEAVE, TryCatch #40 {CancellationException -> 0x0546, Exception -> 0x0541, all -> 0x053c, blocks: (B:185:0x0426, B:187:0x045a, B:191:0x04dd), top: B:410:0x0426 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x04e1 A[Catch: all -> 0x03e9, Exception -> 0x03f0, CancellationException -> 0x03f9, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x03f0, blocks: (B:159:0x03cd, B:189:0x0485, B:193:0x04e1), top: B:348:0x03cd }] */
    /* JADX WARN: Code duplicated, block: B:196:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:197:0x04ef A[Catch: all -> 0x0502, Exception -> 0x0505, CancellationException -> 0x0508, TryCatch #42 {CancellationException -> 0x0508, Exception -> 0x0505, all -> 0x0502, blocks: (B:194:0x04ea, B:197:0x04ef, B:200:0x04fb), top: B:406:0x04ea }] */
    /* JADX WARN: Code duplicated, block: B:199:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:210:0x0511 A[Catch: all -> 0x0514, TRY_LEAVE, TryCatch #50 {all -> 0x0514, blocks: (B:208:0x050b, B:210:0x0511), top: B:391:0x050b }] */
    /* JADX WARN: Code duplicated, block: B:213:0x052f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:214:0x0530  */
    /* JADX WARN: Code duplicated, block: B:232:0x0563  */
    /* JADX WARN: Code duplicated, block: B:235:0x0569 A[Catch: all -> 0x0285, CancellationException -> 0x028f, Exception -> 0x05c3, TryCatch #45 {all -> 0x0285, blocks: (B:311:0x06a9, B:315:0x06d2, B:314:0x06d0, B:327:0x0704, B:112:0x02c9, B:124:0x0300, B:126:0x0304, B:233:0x0565, B:235:0x0569, B:242:0x0594, B:238:0x058b, B:256:0x05cb, B:258:0x05cf, B:260:0x05d9, B:265:0x05e1, B:269:0x05e9, B:274:0x05fd, B:277:0x0603, B:279:0x0612, B:282:0x0618, B:292:0x0678, B:293:0x067d, B:87:0x0250, B:89:0x0254, B:106:0x0293, B:108:0x029f), top: B:388:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x0588  */
    /* JADX WARN: Code duplicated, block: B:238:0x058b A[Catch: all -> 0x0285, CancellationException -> 0x028f, Exception -> 0x05c3, TryCatch #45 {all -> 0x0285, blocks: (B:311:0x06a9, B:315:0x06d2, B:314:0x06d0, B:327:0x0704, B:112:0x02c9, B:124:0x0300, B:126:0x0304, B:233:0x0565, B:235:0x0569, B:242:0x0594, B:238:0x058b, B:256:0x05cb, B:258:0x05cf, B:260:0x05d9, B:265:0x05e1, B:269:0x05e9, B:274:0x05fd, B:277:0x0603, B:279:0x0612, B:282:0x0618, B:292:0x0678, B:293:0x067d, B:87:0x0250, B:89:0x0254, B:106:0x0293, B:108:0x029f), top: B:388:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x0591  */
    /* JADX WARN: Code duplicated, block: B:241:0x0593  */
    /* JADX WARN: Code duplicated, block: B:245:0x059d A[Catch: all -> 0x05a0, TRY_LEAVE, TryCatch #0 {all -> 0x05a0, blocks: (B:243:0x0597, B:245:0x059d), top: B:346:0x0597 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x05b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:249:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:255:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:258:0x05cf A[Catch: all -> 0x0285, CancellationException -> 0x028f, Exception -> 0x05dc, TryCatch #6 {Exception -> 0x05dc, blocks: (B:256:0x05cb, B:258:0x05cf, B:260:0x05d9, B:265:0x05e1, B:269:0x05e9, B:274:0x05fd, B:277:0x0603, B:279:0x0612, B:282:0x0618, B:292:0x0678, B:293:0x067d), top: B:353:0x05cb }] */
    /* JADX WARN: Code duplicated, block: B:260:0x05d9 A[Catch: all -> 0x0285, CancellationException -> 0x028f, Exception -> 0x05dc, TryCatch #6 {Exception -> 0x05dc, blocks: (B:256:0x05cb, B:258:0x05cf, B:260:0x05d9, B:265:0x05e1, B:269:0x05e9, B:274:0x05fd, B:277:0x0603, B:279:0x0612, B:282:0x0618, B:292:0x0678, B:293:0x067d), top: B:353:0x05cb }] */
    /* JADX WARN: Code duplicated, block: B:263:0x05de  */
    /* JADX WARN: Code duplicated, block: B:265:0x05e1 A[Catch: all -> 0x0285, CancellationException -> 0x028f, Exception -> 0x05dc, TryCatch #6 {Exception -> 0x05dc, blocks: (B:256:0x05cb, B:258:0x05cf, B:260:0x05d9, B:265:0x05e1, B:269:0x05e9, B:274:0x05fd, B:277:0x0603, B:279:0x0612, B:282:0x0618, B:292:0x0678, B:293:0x067d), top: B:353:0x05cb }] */
    /* JADX WARN: Code duplicated, block: B:268:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:271:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:272:0x05fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:275:0x0600  */
    /* JADX WARN: Code duplicated, block: B:276:0x0602  */
    /* JADX WARN: Code duplicated, block: B:279:0x0612 A[Catch: all -> 0x0285, CancellationException -> 0x028f, Exception -> 0x05dc, TryCatch #6 {Exception -> 0x05dc, blocks: (B:256:0x05cb, B:258:0x05cf, B:260:0x05d9, B:265:0x05e1, B:269:0x05e9, B:274:0x05fd, B:277:0x0603, B:279:0x0612, B:282:0x0618, B:292:0x0678, B:293:0x067d), top: B:353:0x05cb }] */
    /* JADX WARN: Code duplicated, block: B:281:0x0616  */
    /* JADX WARN: Code duplicated, block: B:285:0x0654 A[Catch: all -> 0x0657, TRY_LEAVE, TryCatch #20 {all -> 0x0657, blocks: (B:283:0x064e, B:285:0x0654), top: B:370:0x064e }] */
    /* JADX WARN: Code duplicated, block: B:288:0x066d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:289:0x066e  */
    /* JADX WARN: Code duplicated, block: B:292:0x0678 A[Catch: all -> 0x0285, CancellationException -> 0x028f, Exception -> 0x05dc, TRY_ENTER, TryCatch #6 {Exception -> 0x05dc, blocks: (B:256:0x05cb, B:258:0x05cf, B:260:0x05d9, B:265:0x05e1, B:269:0x05e9, B:274:0x05fd, B:277:0x0603, B:279:0x0612, B:282:0x0618, B:292:0x0678, B:293:0x067d), top: B:353:0x05cb }] */
    /* JADX WARN: Code duplicated, block: B:313:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:314:0x06d0 A[Catch: all -> 0x0285, TryCatch #45 {all -> 0x0285, blocks: (B:311:0x06a9, B:315:0x06d2, B:314:0x06d0, B:327:0x0704, B:112:0x02c9, B:124:0x0300, B:126:0x0304, B:233:0x0565, B:235:0x0569, B:242:0x0594, B:238:0x058b, B:256:0x05cb, B:258:0x05cf, B:260:0x05d9, B:265:0x05e1, B:269:0x05e9, B:274:0x05fd, B:277:0x0603, B:279:0x0612, B:282:0x0618, B:292:0x0678, B:293:0x067d, B:87:0x0250, B:89:0x0254, B:106:0x0293, B:108:0x029f), top: B:388:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:318:0x06db A[Catch: all -> 0x06de, TRY_LEAVE, TryCatch #25 {all -> 0x06de, blocks: (B:316:0x06d5, B:318:0x06db), top: B:376:0x06d5 }] */
    /* JADX WARN: Code duplicated, block: B:321:0x06f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:322:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:330:0x070b A[Catch: all -> 0x070e, TRY_LEAVE, TryCatch #47 {all -> 0x070e, blocks: (B:328:0x0705, B:330:0x070b), top: B:389:0x0705 }] */
    /* JADX WARN: Code duplicated, block: B:333:0x0727 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:334:0x0728  */
    /* JADX WARN: Code duplicated, block: B:351:0x0304 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x0348 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x0254 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x02d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:400:0x03b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0262 A[Catch: all -> 0x0265, TRY_LEAVE, TryCatch #27 {all -> 0x0265, blocks: (B:90:0x025c, B:92:0x0262), top: B:378:0x025c }] */
    /* JADX WARN: Code duplicated, block: B:95:0x027b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x027c  */
    /* JADX WARN: Instruction removed from duplicated block: B:189:0x0485, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:235:0x0569, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object i(C1228Lu2 c1228Lu2, C4282fs2 c4282fs2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C1644Pu2 c1644Pu2;
        Throwable th;
        C8854wx1 c8854wx1;
        C5766lQ1 c5766lQ1;
        AutoCloseable autoCloseable;
        C1228Lu2 c1228Lu3;
        Throwable th2;
        Socket socket;
        List listA;
        C8854wx1 c8854wx2;
        Exception exc;
        C1852Ru2 c1852Ru2;
        C8854wx1 c8854wx3;
        C5766lQ1 c5766lQ2;
        boolean z;
        C4282fs2 c4282fs3;
        Object objG;
        long j2;
        C8854wx1 c8854wx4;
        C5766lQ1 c5766lQ3;
        C1852Ru2 c1852Ru3;
        C1228Lu2 c1228Lu4;
        C8854wx1 c8854wx5;
        Socket socket2;
        UG2 ug2;
        Object objY;
        List list;
        C4282fs2 c4282fs4;
        long j3;
        String str;
        String str2;
        C8854wx1 c8854wx6;
        C5766lQ1 c5766lQ4;
        AbstractC4301fx1 abstractC4301fx1;
        UG2 ug3;
        C1228Lu2 c1228Lu5;
        C8854wx1 c8854wx7;
        Socket socket3;
        UG2 ug4;
        C5766lQ1 c5766lQ5;
        List list2;
        C4282fs2 c4282fs5;
        Object value;
        C5632kv2 c5632kv2;
        int i2;
        AbstractC0493Es2 abstractC0493Es2E;
        AbstractC0493Es2 abstractC0493Es2;
        String str3;
        C1228Lu2 c1228Lu6;
        C8854wx1 c8854wx8;
        UG2 ug5;
        Socket socket4;
        Context context;
        AbstractC0493Es2 abstractC0493Es2E2;
        AbstractC0493Es2 abstractC0493Es3;
        C1228Lu2 c1228Lu7;
        C8854wx1 c8854wx9;
        UG2 ug6;
        Socket socket5;
        AbstractC0493Es2 abstractC0493Es4;
        C1228Lu2 c1228Lu8;
        C8854wx1 c8854wx10;
        Socket socket6;
        C8854wx1 c8854wx11;
        C5766lQ1 c5766lQ6;
        C8854wx1 c8854wx12;
        C5766lQ1 c5766lQ7;
        C8854wx1 c8854wx13;
        Object obj;
        C1228Lu2 c1228Lu9;
        C8854wx1 c8854wx14;
        Socket socket7;
        ArrayList arrayList;
        Iterator it;
        C8854wx1 c8854wx15;
        AbstractC1336Mv2 abstractC1336Mv2S;
        long jC;
        AbstractC0493Es2 abstractC0493Es5;
        int i3;
        C1228Lu2 c1228Lu10;
        C8854wx1 c8854wx16;
        Socket socket8;
        C1228Lu2 c1228Lu11 = c1228Lu2;
        String str4 = "send join timeout accepted=";
        String str5 = "send join refused rc=";
        if (interfaceC4174fU instanceof C1644Pu2) {
            c1644Pu2 = (C1644Pu2) interfaceC4174fU;
            int i4 = c1644Pu2.b0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c1644Pu2.b0 = i4 - Integer.MIN_VALUE;
            } else {
                c1644Pu2 = new C1644Pu2(this, interfaceC4174fU);
            }
        } else {
            c1644Pu2 = new C1644Pu2(this, interfaceC4174fU);
        }
        Object objB = c1644Pu2.Z;
        XU xu = XU.O;
        int i5 = c1644Pu2.b0;
        C7228qs2 c7228qs2 = C7228qs2.b;
        UG2 ug7 = UG2.a;
        C6156ms2 c6156ms2 = C6156ms2.b;
        C9103xs2 c9103xs2 = C9103xs2.b;
        try {
            switch (i5) {
                case 0:
                    Gg3.i(objB);
                    listA = c1228Lu2.a();
                    if (listA == null) {
                        return ug7;
                    }
                    if (Build.VERSION.SDK_INT < 29) {
                        f(this, c1228Lu11, C5352js2.b);
                        return ug7;
                    }
                    c8854wx2 = new C8854wx1(this.a);
                    C5766lQ1 c5766lQ8 = new C5766lQ1();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        try {
                            if (c8854wx2.P != null) {
                                try {
                                    if (c8854wx2.R != null) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } catch (Exception e) {
                                    exc = e;
                                    c1852Ru2 = this;
                                }
                            } else {
                                z = false;
                            }
                            try {
                                try {
                                    if (z) {
                                        try {
                                            c1644Pu2.R = this;
                                            c1644Pu2.S = c1228Lu11;
                                            c4282fs3 = c4282fs2;
                                            c1644Pu2.T = c4282fs3;
                                            c1644Pu2.U = listA;
                                            c1644Pu2.V = c8854wx2;
                                            c1644Pu2.W = c5766lQ8;
                                            c1644Pu2.Y = jElapsedRealtime;
                                            c1644Pu2.b0 = 2;
                                            objG = c8854wx2.g(c1644Pu2);
                                            if (objG == xu) {
                                                return xu;
                                            }
                                            j2 = jElapsedRealtime;
                                            c8854wx4 = c8854wx2;
                                            c5766lQ3 = c5766lQ8;
                                            c1852Ru3 = this;
                                            try {
                                                try {
                                                    if (objG == EnumC3231bx1.Q) {
                                                        try {
                                                            AbstractC9172y73.d("send p2p other_group_present");
                                                            f(c1852Ru3, c1228Lu11, c7228qs2);
                                                            try {
                                                                socket2 = (Socket) c5766lQ3.O;
                                                                if (socket2 != null) {
                                                                    socket2.close();
                                                                }
                                                                break;
                                                            } catch (Throwable unused) {
                                                            }
                                                            c1644Pu2.R = c1228Lu11;
                                                            c1644Pu2.S = c8854wx4;
                                                            c1644Pu2.T = ug7;
                                                            c1644Pu2.U = null;
                                                            c1644Pu2.V = null;
                                                            c1644Pu2.W = null;
                                                            c1644Pu2.b0 = 3;
                                                            if (c8854wx4.F(c1644Pu2) == xu) {
                                                                return xu;
                                                            }
                                                            c1228Lu4 = c1228Lu11;
                                                            c8854wx5 = c8854wx4;
                                                            c8854wx5.close();
                                                            c1228Lu4.c();
                                                            return ug7;
                                                        } catch (Exception e2) {
                                                            exc = e2;
                                                            ug7 = ug7;
                                                        }
                                                    } else {
                                                        ug2 = ug7;
                                                        try {
                                                            C1748Qu2 c1748Qu2 = new C1748Qu2(c1228Lu11.b() + 80000);
                                                            C2248Vp2 c2248Vp2 = C2248Vp2.V;
                                                            c1644Pu2.R = c1852Ru3;
                                                            c1644Pu2.S = c1228Lu11;
                                                            c1644Pu2.T = c4282fs3;
                                                            c1644Pu2.U = listA;
                                                            c1644Pu2.V = c8854wx4;
                                                            c1644Pu2.W = c5766lQ3;
                                                            c1644Pu2.Y = j2;
                                                            c1644Pu2.b0 = 4;
                                                            objY = c8854wx4.y(c4282fs3, c1748Qu2, c2248Vp2, c1644Pu2);
                                                            if (objY == xu) {
                                                                return xu;
                                                            }
                                                            C4282fs2 c4282fs6 = c4282fs3;
                                                            list = listA;
                                                            objB = objY;
                                                            c4282fs4 = c4282fs6;
                                                            c1852Ru2 = c1852Ru3;
                                                            j3 = j2;
                                                            c5766lQ4 = c5766lQ3;
                                                            c8854wx6 = c8854wx4;
                                                            str2 = str4;
                                                            str = str5;
                                                            try {
                                                                abstractC4301fx1 = (AbstractC4301fx1) objB;
                                                                if (c1228Lu11.m.get()) {
                                                                    try {
                                                                        socket3 = (Socket) c5766lQ4.O;
                                                                        if (socket3 != null) {
                                                                            socket3.close();
                                                                        }
                                                                        break;
                                                                    } catch (Throwable unused2) {
                                                                    }
                                                                    c1644Pu2.R = c1228Lu11;
                                                                    c1644Pu2.S = c8854wx6;
                                                                    ug3 = ug2;
                                                                    c1644Pu2.T = ug3;
                                                                    c1644Pu2.U = null;
                                                                    c1644Pu2.V = null;
                                                                    c1644Pu2.W = null;
                                                                    c1644Pu2.b0 = 5;
                                                                    if (c8854wx6.F(c1644Pu2) == xu) {
                                                                        return xu;
                                                                    }
                                                                    c1228Lu5 = c1228Lu11;
                                                                    c8854wx7 = c8854wx6;
                                                                    c8854wx7.close();
                                                                    c1228Lu5.c();
                                                                    return ug3;
                                                                }
                                                                ug7 = ug2;
                                                                try {
                                                                    if (!(abstractC4301fx1 instanceof C3498cx1)) {
                                                                        try {
                                                                            if (abstractC4301fx1 instanceof C3765dx1) {
                                                                                AbstractC9172y73.d(str + ((C3765dx1) abstractC4301fx1).a);
                                                                                context = c1852Ru2.a;
                                                                                if (((C3765dx1) abstractC4301fx1).a == 1) {
                                                                                    abstractC0493Es3 = c9103xs2;
                                                                                } else {
                                                                                    abstractC0493Es2E2 = AbstractC8368v73.e(context);
                                                                                    if (abstractC0493Es2E2 == null) {
                                                                                        abstractC0493Es3 = c7228qs2;
                                                                                    } else {
                                                                                        abstractC0493Es3 = abstractC0493Es2E2;
                                                                                    }
                                                                                }
                                                                                f(c1852Ru2, c1228Lu11, abstractC0493Es3);
                                                                                try {
                                                                                    socket5 = (Socket) c5766lQ4.O;
                                                                                    if (socket5 != null) {
                                                                                        socket5.close();
                                                                                    }
                                                                                    break;
                                                                                } catch (Throwable unused3) {
                                                                                }
                                                                                c1644Pu2.R = c1228Lu11;
                                                                                c1644Pu2.S = c8854wx6;
                                                                                c1644Pu2.T = ug7;
                                                                                c1644Pu2.U = null;
                                                                                c1644Pu2.V = null;
                                                                                c1644Pu2.W = null;
                                                                                c1644Pu2.b0 = 6;
                                                                                if (c8854wx6.F(c1644Pu2) == xu) {
                                                                                    return xu;
                                                                                }
                                                                                c1228Lu7 = c1228Lu11;
                                                                                c8854wx9 = c8854wx6;
                                                                                ug6 = ug7;
                                                                                c8854wx9.close();
                                                                                c1228Lu7.c();
                                                                                return ug6;
                                                                            }
                                                                            ug7 = ug7;
                                                                            try {
                                                                                if (!(abstractC4301fx1 instanceof C4033ex1)) {
                                                                                    throw new C6288nN();
                                                                                }
                                                                                value = c1852Ru2.b.getValue();
                                                                                if (value instanceof C5632kv2) {
                                                                                    c5632kv2 = (C5632kv2) value;
                                                                                } else {
                                                                                    c5632kv2 = null;
                                                                                }
                                                                                if (c5632kv2 == null && c5632kv2.c) {
                                                                                    i2 = 1;
                                                                                } else {
                                                                                    i2 = 0;
                                                                                }
                                                                                abstractC0493Es2E = AbstractC8368v73.e(c1852Ru2.a);
                                                                                boolean zC = ((C4033ex1) abstractC4301fx1).c();
                                                                                if (abstractC0493Es2E != null) {
                                                                                    abstractC0493Es2 = abstractC0493Es2E;
                                                                                } else if (i2 == 0 || zC) {
                                                                                    abstractC0493Es2 = c7228qs2;
                                                                                } else {
                                                                                    abstractC0493Es2 = C5085is2.b;
                                                                                }
                                                                                int iA = ((C4033ex1) abstractC4301fx1).a();
                                                                                int iB = ((C4033ex1) abstractC4301fx1).b();
                                                                                if (abstractC0493Es2E != null || (str3 = abstractC0493Es2E.a) == null) {
                                                                                    str3 = "-";
                                                                                }
                                                                                AbstractC9172y73.d(str2 + i2 + " attempts=" + iA + " last_rc=" + iB + " local=" + str3 + " why=" + abstractC0493Es2.a);
                                                                                f(c1852Ru2, c1228Lu11, abstractC0493Es2);
                                                                                try {
                                                                                    socket4 = (Socket) c5766lQ4.O;
                                                                                    if (socket4 != null) {
                                                                                        socket4.close();
                                                                                    }
                                                                                    break;
                                                                                } catch (Throwable unused4) {
                                                                                }
                                                                                c1644Pu2.R = c1228Lu11;
                                                                                c1644Pu2.S = c8854wx6;
                                                                                c1644Pu2.T = ug7;
                                                                                c1644Pu2.U = null;
                                                                                c1644Pu2.V = null;
                                                                                c1644Pu2.W = null;
                                                                                c1644Pu2.b0 = 7;
                                                                                if (c8854wx6.F(c1644Pu2) == xu) {
                                                                                    return xu;
                                                                                }
                                                                                c1228Lu6 = c1228Lu11;
                                                                                c8854wx8 = c8854wx6;
                                                                                ug5 = ug7;
                                                                                c8854wx8.close();
                                                                                c1228Lu6.c();
                                                                                return ug5;
                                                                            } catch (Exception e3) {
                                                                                e = e3;
                                                                            }
                                                                        } catch (Exception e4) {
                                                                            e = e4;
                                                                            ug7 = ug7;
                                                                        }
                                                                        exc = e;
                                                                        c5766lQ2 = c5766lQ4;
                                                                        c8854wx3 = c8854wx6;
                                                                        AbstractC9172y73.d("send error " + exc.getClass().getSimpleName());
                                                                        if (c1228Lu11.m.get()) {
                                                                            abstractC0493Es4 = c6156ms2;
                                                                        } else {
                                                                            abstractC0493Es4 = C7763ss2.b;
                                                                        }
                                                                        f(c1852Ru2, c1228Lu11, abstractC0493Es4);
                                                                        socket6 = (Socket) c5766lQ2.O;
                                                                        if (socket6 != null) {
                                                                            socket6.close();
                                                                            break;
                                                                        }
                                                                        c1644Pu2.R = c1228Lu11;
                                                                        c1644Pu2.S = c8854wx3;
                                                                        c1644Pu2.T = null;
                                                                        c1644Pu2.U = null;
                                                                        c1644Pu2.V = null;
                                                                        c1644Pu2.W = null;
                                                                        c1644Pu2.X = null;
                                                                        c1644Pu2.b0 = 11;
                                                                        if (c8854wx3.F(c1644Pu2) == xu) {
                                                                            return xu;
                                                                        }
                                                                        c1228Lu8 = c1228Lu11;
                                                                        c8854wx10 = c8854wx3;
                                                                        c8854wx10.close();
                                                                        c1228Lu8.c();
                                                                        return ug7;
                                                                    }
                                                                    try {
                                                                        InetAddress inetAddressA = ((C3498cx1) abstractC4301fx1).a();
                                                                        AbstractC9172y73.d("send joined ms=" + (SystemClock.elapsedRealtime() - j3));
                                                                        c1852Ru2.d(C2268Vu2.b);
                                                                        int i6 = c4282fs4.c;
                                                                        c1644Pu2.R = c1852Ru2;
                                                                        c1644Pu2.S = c1228Lu11;
                                                                        c1644Pu2.T = c4282fs4;
                                                                        c1644Pu2.U = list;
                                                                        c1644Pu2.V = c8854wx6;
                                                                        c1644Pu2.W = c5766lQ4;
                                                                        c1644Pu2.X = c5766lQ4;
                                                                        c1644Pu2.b0 = 8;
                                                                        objB = c1852Ru2.b(c1228Lu11, inetAddressA, i6, c1644Pu2);
                                                                        if (objB == xu) {
                                                                            return xu;
                                                                        }
                                                                        c5766lQ5 = c5766lQ4;
                                                                        list2 = list;
                                                                        c4282fs5 = c4282fs4;
                                                                        c5766lQ7 = c5766lQ4;
                                                                        c8854wx12 = c8854wx6;
                                                                        try {
                                                                            try {
                                                                                c5766lQ7.O = objB;
                                                                                obj = c5766lQ5.O;
                                                                                if (obj == null) {
                                                                                    try {
                                                                                        if (!c1228Lu11.m.get()) {
                                                                                            f(c1852Ru2, c1228Lu11, C6424ns2.b);
                                                                                            break;
                                                                                        }
                                                                                        try {
                                                                                            socket7 = (Socket) c5766lQ5.O;
                                                                                            if (socket7 != null) {
                                                                                                socket7.close();
                                                                                            }
                                                                                            break;
                                                                                        } catch (Throwable unused5) {
                                                                                        }
                                                                                        c1644Pu2.R = c1228Lu11;
                                                                                        c1644Pu2.S = c8854wx12;
                                                                                        c1644Pu2.T = ug7;
                                                                                        c1644Pu2.U = null;
                                                                                        c1644Pu2.V = null;
                                                                                        c1644Pu2.W = null;
                                                                                        c1644Pu2.X = null;
                                                                                        c1644Pu2.b0 = 9;
                                                                                        if (c8854wx12.F(c1644Pu2) == xu) {
                                                                                            return xu;
                                                                                        }
                                                                                        c1228Lu9 = c1228Lu11;
                                                                                        c8854wx14 = c8854wx12;
                                                                                        c8854wx14.close();
                                                                                        c1228Lu9.c();
                                                                                        return ug7;
                                                                                    } catch (Exception e5) {
                                                                                        exc = e5;
                                                                                        c5766lQ2 = c5766lQ5;
                                                                                        ug7 = ug7;
                                                                                        c8854wx3 = c8854wx12;
                                                                                    }
                                                                                } else {
                                                                                    ((Socket) obj).setSoTimeout(30000);
                                                                                    ((Socket) c5766lQ5.O).setTcpNoDelay(true);
                                                                                    arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
                                                                                    it = list2.iterator();
                                                                                    c8854wx12 = c8854wx12;
                                                                                    while (it.hasNext()) {
                                                                                        try {
                                                                                            D42 d42 = (D42) it.next();
                                                                                            try {
                                                                                                c8854wx15 = c8854wx12;
                                                                                                try {
                                                                                                    try {
                                                                                                        Iterator it2 = it;
                                                                                                        ug4 = ug7;
                                                                                                        try {
                                                                                                            arrayList.add(new C1648Pv2(d42.b, d42.c, d42.d, new C7038q92(7, c1852Ru2, d42)));
                                                                                                            it = it2;
                                                                                                            c8854wx12 = c8854wx15;
                                                                                                            ug7 = ug4;
                                                                                                        } catch (Exception e6) {
                                                                                                            e = e6;
                                                                                                            exc = e;
                                                                                                            c5766lQ6 = c5766lQ5;
                                                                                                            c8854wx11 = c8854wx15;
                                                                                                            ug7 = ug4;
                                                                                                            c5766lQ2 = c5766lQ6;
                                                                                                            c8854wx3 = c8854wx11;
                                                                                                            AbstractC9172y73.d("send error " + exc.getClass().getSimpleName());
                                                                                                            if (c1228Lu11.m.get()) {
                                                                                                                abstractC0493Es4 = c6156ms2;
                                                                                                            } else {
                                                                                                                abstractC0493Es4 = C7763ss2.b;
                                                                                                            }
                                                                                                            f(c1852Ru2, c1228Lu11, abstractC0493Es4);
                                                                                                            socket6 = (Socket) c5766lQ2.O;
                                                                                                            if (socket6 != null) {
                                                                                                                socket6.close();
                                                                                                                break;
                                                                                                            }
                                                                                                            c1644Pu2.R = c1228Lu11;
                                                                                                            c1644Pu2.S = c8854wx3;
                                                                                                            c1644Pu2.T = null;
                                                                                                            c1644Pu2.U = null;
                                                                                                            c1644Pu2.V = null;
                                                                                                            c1644Pu2.W = null;
                                                                                                            c1644Pu2.X = null;
                                                                                                            c1644Pu2.b0 = 11;
                                                                                                            if (c8854wx3.F(c1644Pu2) == xu) {
                                                                                                                return xu;
                                                                                                            }
                                                                                                            c1228Lu8 = c1228Lu11;
                                                                                                            c8854wx10 = c8854wx3;
                                                                                                            c8854wx10.close();
                                                                                                            c1228Lu8.c();
                                                                                                            return ug7;
                                                                                                        }
                                                                                                    } catch (CancellationException e7) {
                                                                                                        e = e7;
                                                                                                        throw e;
                                                                                                    } catch (Throwable th3) {
                                                                                                        th = th3;
                                                                                                        th = th;
                                                                                                        c5766lQ1 = c5766lQ5;
                                                                                                        c8854wx1 = c8854wx15;
                                                                                                        try {
                                                                                                            socket = (Socket) c5766lQ1.O;
                                                                                                            if (socket != null) {
                                                                                                                socket.close();
                                                                                                            }
                                                                                                            break;
                                                                                                        } catch (Throwable unused6) {
                                                                                                        }
                                                                                                        c1644Pu2.R = c1228Lu11;
                                                                                                        c1644Pu2.S = c8854wx1;
                                                                                                        c1644Pu2.T = th;
                                                                                                        c1644Pu2.U = null;
                                                                                                        c1644Pu2.V = null;
                                                                                                        c1644Pu2.W = null;
                                                                                                        c1644Pu2.X = null;
                                                                                                        c1644Pu2.b0 = 12;
                                                                                                        if (c8854wx1.F(c1644Pu2) == xu) {
                                                                                                            return xu;
                                                                                                        }
                                                                                                        autoCloseable = c8854wx1;
                                                                                                        c1228Lu3 = c1228Lu11;
                                                                                                        th2 = th;
                                                                                                        autoCloseable.close();
                                                                                                        c1228Lu3.c();
                                                                                                        throw th2;
                                                                                                    }
                                                                                                } catch (Exception e8) {
                                                                                                    e = e8;
                                                                                                    ug4 = ug7;
                                                                                                    exc = e;
                                                                                                    c5766lQ6 = c5766lQ5;
                                                                                                    c8854wx11 = c8854wx15;
                                                                                                    ug7 = ug4;
                                                                                                    c5766lQ2 = c5766lQ6;
                                                                                                    c8854wx3 = c8854wx11;
                                                                                                    AbstractC9172y73.d("send error " + exc.getClass().getSimpleName());
                                                                                                    if (c1228Lu11.m.get()) {
                                                                                                        abstractC0493Es4 = c6156ms2;
                                                                                                    } else {
                                                                                                        abstractC0493Es4 = C7763ss2.b;
                                                                                                    }
                                                                                                    f(c1852Ru2, c1228Lu11, abstractC0493Es4);
                                                                                                    socket6 = (Socket) c5766lQ2.O;
                                                                                                    if (socket6 != null) {
                                                                                                        socket6.close();
                                                                                                        break;
                                                                                                    }
                                                                                                    c1644Pu2.R = c1228Lu11;
                                                                                                    c1644Pu2.S = c8854wx3;
                                                                                                    c1644Pu2.T = null;
                                                                                                    c1644Pu2.U = null;
                                                                                                    c1644Pu2.V = null;
                                                                                                    c1644Pu2.W = null;
                                                                                                    c1644Pu2.X = null;
                                                                                                    c1644Pu2.b0 = 11;
                                                                                                    if (c8854wx3.F(c1644Pu2) == xu) {
                                                                                                        return xu;
                                                                                                    }
                                                                                                    c1228Lu8 = c1228Lu11;
                                                                                                    c8854wx10 = c8854wx3;
                                                                                                    c8854wx10.close();
                                                                                                    c1228Lu8.c();
                                                                                                    return ug7;
                                                                                                }
                                                                                            } catch (CancellationException e9) {
                                                                                                e = e9;
                                                                                                c8854wx15 = c8854wx12;
                                                                                            } catch (Exception e10) {
                                                                                                e = e10;
                                                                                                c8854wx15 = c8854wx12;
                                                                                            } catch (Throwable th4) {
                                                                                                th = th4;
                                                                                                c8854wx15 = c8854wx12;
                                                                                            }
                                                                                        } catch (CancellationException e11) {
                                                                                            e = e11;
                                                                                            throw e;
                                                                                        } catch (Exception e12) {
                                                                                            e = e12;
                                                                                        } catch (Throwable th5) {
                                                                                            th = th5;
                                                                                            th = th;
                                                                                            c5766lQ1 = c5766lQ5;
                                                                                            c8854wx1 = c8854wx12;
                                                                                            socket = (Socket) c5766lQ1.O;
                                                                                            if (socket != null) {
                                                                                                socket.close();
                                                                                                break;
                                                                                            }
                                                                                            c1644Pu2.R = c1228Lu11;
                                                                                            c1644Pu2.S = c8854wx1;
                                                                                            c1644Pu2.T = th;
                                                                                            c1644Pu2.U = null;
                                                                                            c1644Pu2.V = null;
                                                                                            c1644Pu2.W = null;
                                                                                            c1644Pu2.X = null;
                                                                                            c1644Pu2.b0 = 12;
                                                                                            if (c8854wx1.F(c1644Pu2) == xu) {
                                                                                                return xu;
                                                                                            }
                                                                                            autoCloseable = c8854wx1;
                                                                                            c1228Lu3 = c1228Lu11;
                                                                                            th2 = th;
                                                                                            autoCloseable.close();
                                                                                            c1228Lu3.c();
                                                                                            throw th2;
                                                                                        }
                                                                                        break;
                                                                                    }
                                                                                    c8854wx15 = c8854wx12;
                                                                                    ug4 = ug7;
                                                                                    try {
                                                                                        C5498kQ1 c5498kQ1 = new C5498kQ1();
                                                                                        C5230jQ1 c5230jQ1 = new C5230jQ1();
                                                                                        c5230jQ1.O = -1;
                                                                                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                                                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(((Socket) c5766lQ5.O).getInputStream());
                                                                                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(((Socket) c5766lQ5.O).getOutputStream(), 65536);
                                                                                        try {
                                                                                            byte[] bArr = c4282fs5.d;
                                                                                            abstractC1336Mv2S = Ki3.S(bufferedInputStream, bufferedOutputStream, Arrays.copyOf(bArr, bArr.length), arrayList, new C4956iO1(c1228Lu11, 25), new C0317Da2(c5498kQ1, c5230jQ1, c1852Ru2, 8));
                                                                                            jC = AbstractC9316yf3.c(SystemClock.elapsedRealtime() - jElapsedRealtime2, 1L);
                                                                                            if (abstractC1336Mv2S instanceof C1129Kv2) {
                                                                                                AbstractC9172y73.d("send stream done files=" + ((C1129Kv2) abstractC1336Mv2S).a + " bytes=" + ((C1129Kv2) abstractC1336Mv2S).a() + " ms=" + jC + " kbps=" + ((((C1129Kv2) abstractC1336Mv2S).a() * ((long) 8)) / jC));
                                                                                                c1852Ru2.d(new C1956Su2(((C1129Kv2) abstractC1336Mv2S).a, ((C1129Kv2) abstractC1336Mv2S).a()));
                                                                                            } else if (abstractC1336Mv2S instanceof C1232Lv2) {
                                                                                                abstractC0493Es5 = ((C1232Lv2) abstractC1336Mv2S).a;
                                                                                                i3 = ((C1232Lv2) abstractC1336Mv2S).b;
                                                                                                try {
                                                                                                    if (c1852Ru2.f == c1228Lu11) {
                                                                                                        if (c1228Lu11.m.get()) {
                                                                                                            abstractC0493Es5 = c6156ms2;
                                                                                                        }
                                                                                                        c1852Ru2.d(new C2164Uu2(abstractC0493Es5, i3));
                                                                                                        break;
                                                                                                    }
                                                                                                } catch (CancellationException e13) {
                                                                                                    e = e13;
                                                                                                    throw e;
                                                                                                } catch (Exception e14) {
                                                                                                    e = e14;
                                                                                                    exc = e;
                                                                                                    c5766lQ6 = c5766lQ5;
                                                                                                    c8854wx11 = c8854wx15;
                                                                                                    ug7 = ug4;
                                                                                                    c5766lQ2 = c5766lQ6;
                                                                                                    c8854wx3 = c8854wx11;
                                                                                                    AbstractC9172y73.d("send error " + exc.getClass().getSimpleName());
                                                                                                    if (c1228Lu11.m.get()) {
                                                                                                        abstractC0493Es4 = c6156ms2;
                                                                                                    } else {
                                                                                                        abstractC0493Es4 = C7763ss2.b;
                                                                                                    }
                                                                                                    f(c1852Ru2, c1228Lu11, abstractC0493Es4);
                                                                                                    socket6 = (Socket) c5766lQ2.O;
                                                                                                    if (socket6 != null) {
                                                                                                        socket6.close();
                                                                                                        break;
                                                                                                    }
                                                                                                    c1644Pu2.R = c1228Lu11;
                                                                                                    c1644Pu2.S = c8854wx3;
                                                                                                    c1644Pu2.T = null;
                                                                                                    c1644Pu2.U = null;
                                                                                                    c1644Pu2.V = null;
                                                                                                    c1644Pu2.W = null;
                                                                                                    c1644Pu2.X = null;
                                                                                                    c1644Pu2.b0 = 11;
                                                                                                    if (c8854wx3.F(c1644Pu2) == xu) {
                                                                                                        return xu;
                                                                                                    }
                                                                                                    c1228Lu8 = c1228Lu11;
                                                                                                    c8854wx10 = c8854wx3;
                                                                                                    c8854wx10.close();
                                                                                                    c1228Lu8.c();
                                                                                                    return ug7;
                                                                                                } catch (Throwable th6) {
                                                                                                    th = th6;
                                                                                                    th = th;
                                                                                                    c5766lQ1 = c5766lQ5;
                                                                                                    c8854wx1 = c8854wx15;
                                                                                                    socket = (Socket) c5766lQ1.O;
                                                                                                    if (socket != null) {
                                                                                                        socket.close();
                                                                                                        break;
                                                                                                    }
                                                                                                    c1644Pu2.R = c1228Lu11;
                                                                                                    c1644Pu2.S = c8854wx1;
                                                                                                    c1644Pu2.T = th;
                                                                                                    c1644Pu2.U = null;
                                                                                                    c1644Pu2.V = null;
                                                                                                    c1644Pu2.W = null;
                                                                                                    c1644Pu2.X = null;
                                                                                                    c1644Pu2.b0 = 12;
                                                                                                    if (c8854wx1.F(c1644Pu2) == xu) {
                                                                                                        return xu;
                                                                                                    }
                                                                                                    autoCloseable = c8854wx1;
                                                                                                    c1228Lu3 = c1228Lu11;
                                                                                                    th2 = th;
                                                                                                    autoCloseable.close();
                                                                                                    c1228Lu3.c();
                                                                                                    throw th2;
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                socket8 = (Socket) c5766lQ5.O;
                                                                                                if (socket8 != null) {
                                                                                                    socket8.close();
                                                                                                }
                                                                                                break;
                                                                                            } catch (Throwable unused7) {
                                                                                            }
                                                                                            c1644Pu2.R = c1228Lu11;
                                                                                            c1644Pu2.S = c8854wx15;
                                                                                            c1644Pu2.T = null;
                                                                                            c1644Pu2.U = null;
                                                                                            c1644Pu2.V = null;
                                                                                            c1644Pu2.W = null;
                                                                                            c1644Pu2.X = null;
                                                                                            c1644Pu2.b0 = 10;
                                                                                            if (c8854wx15.F(c1644Pu2) == xu) {
                                                                                                return xu;
                                                                                            }
                                                                                            c1228Lu10 = c1228Lu11;
                                                                                            c8854wx16 = c8854wx15;
                                                                                            c8854wx16.close();
                                                                                            c1228Lu10.c();
                                                                                            return ug4;
                                                                                        } catch (CancellationException e15) {
                                                                                            e = e15;
                                                                                            throw e;
                                                                                        } catch (Exception e16) {
                                                                                            e = e16;
                                                                                            c8854wx13 = c8854wx15;
                                                                                        } catch (Throwable th7) {
                                                                                            th = th7;
                                                                                            c8854wx12 = c8854wx15;
                                                                                            th = th;
                                                                                            c5766lQ1 = c5766lQ5;
                                                                                            c8854wx1 = c8854wx12;
                                                                                            socket = (Socket) c5766lQ1.O;
                                                                                            if (socket != null) {
                                                                                                socket.close();
                                                                                                break;
                                                                                            }
                                                                                            c1644Pu2.R = c1228Lu11;
                                                                                            c1644Pu2.S = c8854wx1;
                                                                                            c1644Pu2.T = th;
                                                                                            c1644Pu2.U = null;
                                                                                            c1644Pu2.V = null;
                                                                                            c1644Pu2.W = null;
                                                                                            c1644Pu2.X = null;
                                                                                            c1644Pu2.b0 = 12;
                                                                                            if (c8854wx1.F(c1644Pu2) == xu) {
                                                                                                return xu;
                                                                                            }
                                                                                            autoCloseable = c8854wx1;
                                                                                            c1228Lu3 = c1228Lu11;
                                                                                            th2 = th;
                                                                                            autoCloseable.close();
                                                                                            c1228Lu3.c();
                                                                                            throw th2;
                                                                                        }
                                                                                    } catch (CancellationException e17) {
                                                                                        e = e17;
                                                                                    } catch (Exception e18) {
                                                                                        e = e18;
                                                                                        c8854wx13 = c8854wx15;
                                                                                    } catch (Throwable th8) {
                                                                                        th = th8;
                                                                                        c8854wx12 = c8854wx15;
                                                                                    }
                                                                                }
                                                                            } catch (CancellationException e19) {
                                                                                e = e19;
                                                                            } catch (Throwable th9) {
                                                                                th = th9;
                                                                            }
                                                                        } catch (Exception e20) {
                                                                            e = e20;
                                                                        }
                                                                        ug4 = ug7;
                                                                        c8854wx13 = c8854wx12;
                                                                        exc = e;
                                                                        c5766lQ6 = c5766lQ5;
                                                                        c8854wx11 = c8854wx13;
                                                                        ug7 = ug4;
                                                                        c5766lQ2 = c5766lQ6;
                                                                        c8854wx3 = c8854wx11;
                                                                        AbstractC9172y73.d("send error " + exc.getClass().getSimpleName());
                                                                        if (c1228Lu11.m.get()) {
                                                                            abstractC0493Es4 = c6156ms2;
                                                                        } else {
                                                                            abstractC0493Es4 = C7763ss2.b;
                                                                        }
                                                                        f(c1852Ru2, c1228Lu11, abstractC0493Es4);
                                                                        socket6 = (Socket) c5766lQ2.O;
                                                                        if (socket6 != null) {
                                                                            socket6.close();
                                                                            break;
                                                                        }
                                                                        c1644Pu2.R = c1228Lu11;
                                                                        c1644Pu2.S = c8854wx3;
                                                                        c1644Pu2.T = null;
                                                                        c1644Pu2.U = null;
                                                                        c1644Pu2.V = null;
                                                                        c1644Pu2.W = null;
                                                                        c1644Pu2.X = null;
                                                                        c1644Pu2.b0 = 11;
                                                                        if (c8854wx3.F(c1644Pu2) == xu) {
                                                                            return xu;
                                                                        }
                                                                        c1228Lu8 = c1228Lu11;
                                                                        c8854wx10 = c8854wx3;
                                                                        c8854wx10.close();
                                                                        c1228Lu8.c();
                                                                        return ug7;
                                                                    } catch (Exception e21) {
                                                                        ug4 = ug7;
                                                                        exc = e21;
                                                                        c5766lQ6 = c5766lQ4;
                                                                        c8854wx11 = c8854wx6;
                                                                    }
                                                                } catch (Exception e22) {
                                                                    e = e22;
                                                                    ug7 = ug7;
                                                                }
                                                            } catch (Exception e23) {
                                                                e = e23;
                                                                ug7 = ug2;
                                                            }
                                                        } catch (Exception e24) {
                                                            e = e24;
                                                            ug7 = ug2;
                                                            exc = e;
                                                            c1852Ru2 = c1852Ru3;
                                                            c5766lQ2 = c5766lQ3;
                                                            c8854wx3 = c8854wx4;
                                                        }
                                                    }
                                                } catch (CancellationException e25) {
                                                    throw e25;
                                                }
                                            } catch (Exception e26) {
                                                e = e26;
                                                ug7 = ug7;
                                            }
                                            exc = e;
                                            c1852Ru2 = c1852Ru3;
                                            c5766lQ2 = c5766lQ3;
                                            c8854wx3 = c8854wx4;
                                            AbstractC9172y73.d("send error " + exc.getClass().getSimpleName());
                                            if (c1228Lu11.m.get()) {
                                                abstractC0493Es4 = c6156ms2;
                                            } else {
                                                abstractC0493Es4 = C7763ss2.b;
                                            }
                                            f(c1852Ru2, c1228Lu11, abstractC0493Es4);
                                            socket6 = (Socket) c5766lQ2.O;
                                            if (socket6 != null) {
                                                socket6.close();
                                                break;
                                            }
                                            c1644Pu2.R = c1228Lu11;
                                            c1644Pu2.S = c8854wx3;
                                            c1644Pu2.T = null;
                                            c1644Pu2.U = null;
                                            c1644Pu2.V = null;
                                            c1644Pu2.W = null;
                                            c1644Pu2.X = null;
                                            c1644Pu2.b0 = 11;
                                            if (c8854wx3.F(c1644Pu2) == xu) {
                                                return xu;
                                            }
                                            c1228Lu8 = c1228Lu11;
                                            c8854wx10 = c8854wx3;
                                            c8854wx10.close();
                                            c1228Lu8.c();
                                            return ug7;
                                        } catch (Exception e27) {
                                            ug7 = ug7;
                                            c6156ms2 = c6156ms2;
                                            c1852Ru2 = this;
                                            exc = e27;
                                            c8854wx3 = c8854wx2;
                                            c5766lQ2 = c5766lQ8;
                                        }
                                    } else {
                                        try {
                                            f(this, c1228Lu11, c9103xs2);
                                            try {
                                                Socket socket9 = (Socket) c5766lQ8.O;
                                                if (socket9 != null) {
                                                    socket9.close();
                                                }
                                                break;
                                            } catch (Throwable unused8) {
                                            }
                                            c1644Pu2.R = c1228Lu11;
                                            c1644Pu2.S = c8854wx2;
                                            c1644Pu2.T = ug7;
                                            c1644Pu2.b0 = 1;
                                            if (c8854wx2.F(c1644Pu2) == xu) {
                                                return xu;
                                            }
                                            c8854wx2.close();
                                            c1228Lu11.c();
                                            return ug7;
                                        } catch (Exception e28) {
                                            exc = e28;
                                            c1852Ru2 = this;
                                            ug7 = ug7;
                                            c6156ms2 = c6156ms2;
                                        }
                                    }
                                    socket6 = (Socket) c5766lQ2.O;
                                    if (socket6 != null) {
                                        socket6.close();
                                    }
                                    break;
                                } catch (Throwable unused9) {
                                }
                            } catch (CancellationException e29) {
                                e = e29;
                                throw e;
                            } catch (Throwable th10) {
                                th = th10;
                                c8854wx1 = c8854wx2;
                                c5766lQ1 = c5766lQ8;
                                socket = (Socket) c5766lQ1.O;
                                if (socket != null) {
                                    socket.close();
                                    break;
                                }
                                c1644Pu2.R = c1228Lu11;
                                c1644Pu2.S = c8854wx1;
                                c1644Pu2.T = th;
                                c1644Pu2.U = null;
                                c1644Pu2.V = null;
                                c1644Pu2.W = null;
                                c1644Pu2.X = null;
                                c1644Pu2.b0 = 12;
                                if (c8854wx1.F(c1644Pu2) == xu) {
                                    return xu;
                                }
                                autoCloseable = c8854wx1;
                                c1228Lu3 = c1228Lu11;
                                th2 = th;
                                autoCloseable.close();
                                c1228Lu3.c();
                                throw th2;
                            }
                        } catch (CancellationException e30) {
                            e = e30;
                        } catch (Throwable th11) {
                            th = th11;
                        }
                    } catch (Exception e31) {
                        exc = e31;
                    }
                    c8854wx3 = c8854wx2;
                    c5766lQ2 = c5766lQ8;
                    AbstractC9172y73.d("send error " + exc.getClass().getSimpleName());
                    if (c1228Lu11.m.get()) {
                        abstractC0493Es4 = c6156ms2;
                    } else {
                        abstractC0493Es4 = C7763ss2.b;
                    }
                    f(c1852Ru2, c1228Lu11, abstractC0493Es4);
                    c1644Pu2.R = c1228Lu11;
                    c1644Pu2.S = c8854wx3;
                    c1644Pu2.T = null;
                    c1644Pu2.U = null;
                    c1644Pu2.V = null;
                    c1644Pu2.W = null;
                    c1644Pu2.X = null;
                    c1644Pu2.b0 = 11;
                    if (c8854wx3.F(c1644Pu2) == xu) {
                        return xu;
                    }
                    c1228Lu8 = c1228Lu11;
                    c8854wx10 = c8854wx3;
                    c8854wx10.close();
                    c1228Lu8.c();
                    return ug7;
                case 1:
                    ug7 = (UG2) c1644Pu2.T;
                    C8854wx1 c8854wx17 = (C8854wx1) c1644Pu2.S;
                    C1228Lu2 c1228Lu12 = (C1228Lu2) c1644Pu2.R;
                    Gg3.i(objB);
                    c8854wx2 = c8854wx17;
                    c1228Lu11 = c1228Lu12;
                    c8854wx2.close();
                    c1228Lu11.c();
                    return ug7;
                case 2:
                    long j4 = c1644Pu2.Y;
                    C5766lQ1 c5766lQ9 = c1644Pu2.W;
                    C8854wx1 c8854wx18 = c1644Pu2.V;
                    List list3 = c1644Pu2.U;
                    C4282fs2 c4282fs7 = (C4282fs2) c1644Pu2.T;
                    C1228Lu2 c1228Lu13 = (C1228Lu2) c1644Pu2.S;
                    C1852Ru2 c1852Ru4 = (C1852Ru2) c1644Pu2.R;
                    try {
                        Gg3.i(objB);
                        objG = objB;
                        j2 = j4;
                        listA = list3;
                        c1852Ru3 = c1852Ru4;
                        c8854wx4 = c8854wx18;
                        c4282fs3 = c4282fs7;
                        c1228Lu11 = c1228Lu13;
                        c5766lQ3 = c5766lQ9;
                        if (objG == EnumC3231bx1.Q) {
                            AbstractC9172y73.d("send p2p other_group_present");
                            f(c1852Ru3, c1228Lu11, c7228qs2);
                            socket2 = (Socket) c5766lQ3.O;
                            if (socket2 != null) {
                                socket2.close();
                                break;
                            }
                            c1644Pu2.R = c1228Lu11;
                            c1644Pu2.S = c8854wx4;
                            c1644Pu2.T = ug7;
                            c1644Pu2.U = null;
                            c1644Pu2.V = null;
                            c1644Pu2.W = null;
                            c1644Pu2.b0 = 3;
                            if (c8854wx4.F(c1644Pu2) == xu) {
                                return xu;
                            }
                            c1228Lu4 = c1228Lu11;
                            c8854wx5 = c8854wx4;
                            c8854wx5.close();
                            c1228Lu4.c();
                            return ug7;
                        }
                        ug2 = ug7;
                        C1748Qu2 c1748Qu3 = new C1748Qu2(c1228Lu11.b() + 80000);
                        C2248Vp2 c2248Vp3 = C2248Vp2.V;
                        c1644Pu2.R = c1852Ru3;
                        c1644Pu2.S = c1228Lu11;
                        c1644Pu2.T = c4282fs3;
                        c1644Pu2.U = listA;
                        c1644Pu2.V = c8854wx4;
                        c1644Pu2.W = c5766lQ3;
                        c1644Pu2.Y = j2;
                        c1644Pu2.b0 = 4;
                        objY = c8854wx4.y(c4282fs3, c1748Qu3, c2248Vp3, c1644Pu2);
                        if (objY == xu) {
                            return xu;
                        }
                        C4282fs2 c4282fs8 = c4282fs3;
                        list = listA;
                        objB = objY;
                        c4282fs4 = c4282fs8;
                        c1852Ru2 = c1852Ru3;
                        j3 = j2;
                        c5766lQ4 = c5766lQ3;
                        c8854wx6 = c8854wx4;
                        str2 = str4;
                        str = str5;
                        abstractC4301fx1 = (AbstractC4301fx1) objB;
                        if (c1228Lu11.m.get()) {
                            socket3 = (Socket) c5766lQ4.O;
                            if (socket3 != null) {
                                socket3.close();
                                break;
                            }
                            c1644Pu2.R = c1228Lu11;
                            c1644Pu2.S = c8854wx6;
                            ug3 = ug2;
                            c1644Pu2.T = ug3;
                            c1644Pu2.U = null;
                            c1644Pu2.V = null;
                            c1644Pu2.W = null;
                            c1644Pu2.b0 = 5;
                            if (c8854wx6.F(c1644Pu2) == xu) {
                                return xu;
                            }
                            c1228Lu5 = c1228Lu11;
                            c8854wx7 = c8854wx6;
                            c8854wx7.close();
                            c1228Lu5.c();
                            return ug3;
                        }
                        ug7 = ug2;
                        if (!(abstractC4301fx1 instanceof C3498cx1)) {
                            if (abstractC4301fx1 instanceof C3765dx1) {
                                AbstractC9172y73.d(str + ((C3765dx1) abstractC4301fx1).a);
                                context = c1852Ru2.a;
                                if (((C3765dx1) abstractC4301fx1).a == 1) {
                                    abstractC0493Es3 = c9103xs2;
                                } else {
                                    abstractC0493Es2E2 = AbstractC8368v73.e(context);
                                    if (abstractC0493Es2E2 == null) {
                                        abstractC0493Es3 = c7228qs2;
                                    } else {
                                        abstractC0493Es3 = abstractC0493Es2E2;
                                    }
                                }
                                f(c1852Ru2, c1228Lu11, abstractC0493Es3);
                                socket5 = (Socket) c5766lQ4.O;
                                if (socket5 != null) {
                                    socket5.close();
                                    break;
                                }
                                c1644Pu2.R = c1228Lu11;
                                c1644Pu2.S = c8854wx6;
                                c1644Pu2.T = ug7;
                                c1644Pu2.U = null;
                                c1644Pu2.V = null;
                                c1644Pu2.W = null;
                                c1644Pu2.b0 = 6;
                                if (c8854wx6.F(c1644Pu2) == xu) {
                                    return xu;
                                }
                                c1228Lu7 = c1228Lu11;
                                c8854wx9 = c8854wx6;
                                ug6 = ug7;
                                c8854wx9.close();
                                c1228Lu7.c();
                                return ug6;
                            }
                            ug7 = ug7;
                            if (!(abstractC4301fx1 instanceof C4033ex1)) {
                                throw new C6288nN();
                            }
                            value = c1852Ru2.b.getValue();
                            if (value instanceof C5632kv2) {
                                c5632kv2 = (C5632kv2) value;
                            } else {
                                c5632kv2 = null;
                            }
                            if (c5632kv2 == null) {
                                i2 = 0;
                            } else {
                                i2 = 0;
                            }
                            abstractC0493Es2E = AbstractC8368v73.e(c1852Ru2.a);
                            boolean zC2 = ((C4033ex1) abstractC4301fx1).c();
                            if (abstractC0493Es2E != null) {
                                abstractC0493Es2 = abstractC0493Es2E;
                            } else if (i2 == 0) {
                                abstractC0493Es2 = c7228qs2;
                            } else {
                                abstractC0493Es2 = c7228qs2;
                            }
                            int iA2 = ((C4033ex1) abstractC4301fx1).a();
                            int iB2 = ((C4033ex1) abstractC4301fx1).b();
                            if (abstractC0493Es2E != null) {
                                str3 = "-";
                            } else {
                                str3 = "-";
                            }
                            AbstractC9172y73.d(str2 + i2 + " attempts=" + iA2 + " last_rc=" + iB2 + " local=" + str3 + " why=" + abstractC0493Es2.a);
                            f(c1852Ru2, c1228Lu11, abstractC0493Es2);
                            socket4 = (Socket) c5766lQ4.O;
                            if (socket4 != null) {
                                socket4.close();
                                break;
                            }
                            c1644Pu2.R = c1228Lu11;
                            c1644Pu2.S = c8854wx6;
                            c1644Pu2.T = ug7;
                            c1644Pu2.U = null;
                            c1644Pu2.V = null;
                            c1644Pu2.W = null;
                            c1644Pu2.b0 = 7;
                            if (c8854wx6.F(c1644Pu2) == xu) {
                                return xu;
                            }
                            c1228Lu6 = c1228Lu11;
                            c8854wx8 = c8854wx6;
                            ug5 = ug7;
                            c8854wx8.close();
                            c1228Lu6.c();
                            return ug5;
                            exc = e;
                            c5766lQ2 = c5766lQ4;
                            c8854wx3 = c8854wx6;
                            AbstractC9172y73.d("send error " + exc.getClass().getSimpleName());
                            if (c1228Lu11.m.get()) {
                                abstractC0493Es4 = c6156ms2;
                            } else {
                                abstractC0493Es4 = C7763ss2.b;
                            }
                            f(c1852Ru2, c1228Lu11, abstractC0493Es4);
                            socket6 = (Socket) c5766lQ2.O;
                            if (socket6 != null) {
                                socket6.close();
                                break;
                            }
                            c1644Pu2.R = c1228Lu11;
                            c1644Pu2.S = c8854wx3;
                            c1644Pu2.T = null;
                            c1644Pu2.U = null;
                            c1644Pu2.V = null;
                            c1644Pu2.W = null;
                            c1644Pu2.X = null;
                            c1644Pu2.b0 = 11;
                            if (c8854wx3.F(c1644Pu2) == xu) {
                                return xu;
                            }
                            c1228Lu8 = c1228Lu11;
                            c8854wx10 = c8854wx3;
                            c8854wx10.close();
                            c1228Lu8.c();
                            return ug7;
                        }
                        InetAddress inetAddressA2 = ((C3498cx1) abstractC4301fx1).a();
                        AbstractC9172y73.d("send joined ms=" + (SystemClock.elapsedRealtime() - j3));
                        c1852Ru2.d(C2268Vu2.b);
                        int i7 = c4282fs4.c;
                        c1644Pu2.R = c1852Ru2;
                        c1644Pu2.S = c1228Lu11;
                        c1644Pu2.T = c4282fs4;
                        c1644Pu2.U = list;
                        c1644Pu2.V = c8854wx6;
                        c1644Pu2.W = c5766lQ4;
                        c1644Pu2.X = c5766lQ4;
                        c1644Pu2.b0 = 8;
                        objB = c1852Ru2.b(c1228Lu11, inetAddressA2, i7, c1644Pu2);
                        if (objB == xu) {
                            return xu;
                        }
                        c5766lQ5 = c5766lQ4;
                        list2 = list;
                        c4282fs5 = c4282fs4;
                        c5766lQ7 = c5766lQ4;
                        c8854wx12 = c8854wx6;
                        c5766lQ7.O = objB;
                        obj = c5766lQ5.O;
                        if (obj == null) {
                            if (!c1228Lu11.m.get()) {
                                f(c1852Ru2, c1228Lu11, C6424ns2.b);
                                break;
                            }
                            socket7 = (Socket) c5766lQ5.O;
                            if (socket7 != null) {
                                socket7.close();
                                break;
                            }
                            c1644Pu2.R = c1228Lu11;
                            c1644Pu2.S = c8854wx12;
                            c1644Pu2.T = ug7;
                            c1644Pu2.U = null;
                            c1644Pu2.V = null;
                            c1644Pu2.W = null;
                            c1644Pu2.X = null;
                            c1644Pu2.b0 = 9;
                            if (c8854wx12.F(c1644Pu2) == xu) {
                                return xu;
                            }
                            c1228Lu9 = c1228Lu11;
                            c8854wx14 = c8854wx12;
                            c8854wx14.close();
                            c1228Lu9.c();
                            return ug7;
                        }
                        ((Socket) obj).setSoTimeout(30000);
                        ((Socket) c5766lQ5.O).setTcpNoDelay(true);
                        arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
                        it = list2.iterator();
                        c8854wx12 = c8854wx12;
                        while (it.hasNext()) {
                            D42 d43 = (D42) it.next();
                            c8854wx15 = c8854wx12;
                            Iterator it3 = it;
                            ug4 = ug7;
                            arrayList.add(new C1648Pv2(d43.b, d43.c, d43.d, new C7038q92(7, c1852Ru2, d43)));
                            it = it3;
                            c8854wx12 = c8854wx15;
                            ug7 = ug4;
                            break;
                        }
                        c8854wx15 = c8854wx12;
                        ug4 = ug7;
                        C5498kQ1 c5498kQ2 = new C5498kQ1();
                        C5230jQ1 c5230jQ2 = new C5230jQ1();
                        c5230jQ2.O = -1;
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(((Socket) c5766lQ5.O).getInputStream());
                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(((Socket) c5766lQ5.O).getOutputStream(), 65536);
                        byte[] bArr2 = c4282fs5.d;
                        abstractC1336Mv2S = Ki3.S(bufferedInputStream2, bufferedOutputStream2, Arrays.copyOf(bArr2, bArr2.length), arrayList, new C4956iO1(c1228Lu11, 25), new C0317Da2(c5498kQ2, c5230jQ2, c1852Ru2, 8));
                        jC = AbstractC9316yf3.c(SystemClock.elapsedRealtime() - jElapsedRealtime3, 1L);
                        if (abstractC1336Mv2S instanceof C1129Kv2) {
                            AbstractC9172y73.d("send stream done files=" + ((C1129Kv2) abstractC1336Mv2S).a + " bytes=" + ((C1129Kv2) abstractC1336Mv2S).a() + " ms=" + jC + " kbps=" + ((((C1129Kv2) abstractC1336Mv2S).a() * ((long) 8)) / jC));
                            c1852Ru2.d(new C1956Su2(((C1129Kv2) abstractC1336Mv2S).a, ((C1129Kv2) abstractC1336Mv2S).a()));
                        } else if (abstractC1336Mv2S instanceof C1232Lv2) {
                            abstractC0493Es5 = ((C1232Lv2) abstractC1336Mv2S).a;
                            i3 = ((C1232Lv2) abstractC1336Mv2S).b;
                            if (c1852Ru2.f == c1228Lu11) {
                                if (c1228Lu11.m.get()) {
                                    abstractC0493Es5 = c6156ms2;
                                }
                                c1852Ru2.d(new C2164Uu2(abstractC0493Es5, i3));
                                break;
                            }
                        }
                        socket8 = (Socket) c5766lQ5.O;
                        if (socket8 != null) {
                            socket8.close();
                            break;
                        }
                        c1644Pu2.R = c1228Lu11;
                        c1644Pu2.S = c8854wx15;
                        c1644Pu2.T = null;
                        c1644Pu2.U = null;
                        c1644Pu2.V = null;
                        c1644Pu2.W = null;
                        c1644Pu2.X = null;
                        c1644Pu2.b0 = 10;
                        if (c8854wx15.F(c1644Pu2) == xu) {
                            return xu;
                        }
                        c1228Lu10 = c1228Lu11;
                        c8854wx16 = c8854wx15;
                        c8854wx16.close();
                        c1228Lu10.c();
                        return ug4;
                        ug4 = ug7;
                        c8854wx13 = c8854wx12;
                        exc = e;
                        c5766lQ6 = c5766lQ5;
                        c8854wx11 = c8854wx13;
                        ug7 = ug4;
                        c5766lQ2 = c5766lQ6;
                        c8854wx3 = c8854wx11;
                        AbstractC9172y73.d("send error " + exc.getClass().getSimpleName());
                        if (c1228Lu11.m.get()) {
                            abstractC0493Es4 = c6156ms2;
                        } else {
                            abstractC0493Es4 = C7763ss2.b;
                        }
                        f(c1852Ru2, c1228Lu11, abstractC0493Es4);
                        socket6 = (Socket) c5766lQ2.O;
                        if (socket6 != null) {
                            socket6.close();
                            break;
                        }
                        c1644Pu2.R = c1228Lu11;
                        c1644Pu2.S = c8854wx3;
                        c1644Pu2.T = null;
                        c1644Pu2.U = null;
                        c1644Pu2.V = null;
                        c1644Pu2.W = null;
                        c1644Pu2.X = null;
                        c1644Pu2.b0 = 11;
                        if (c8854wx3.F(c1644Pu2) == xu) {
                            return xu;
                        }
                        c1228Lu8 = c1228Lu11;
                        c8854wx10 = c8854wx3;
                        c8854wx10.close();
                        c1228Lu8.c();
                        return ug7;
                        exc = e;
                        c1852Ru2 = c1852Ru3;
                        c5766lQ2 = c5766lQ3;
                        c8854wx3 = c8854wx4;
                    } catch (CancellationException e32) {
                        throw e32;
                    } catch (Exception e33) {
                        exc = e33;
                        c1852Ru2 = c1852Ru4;
                        c8854wx3 = c8854wx18;
                        ug7 = ug7;
                        c6156ms2 = c6156ms2;
                        c5766lQ2 = c5766lQ9;
                        c1228Lu11 = c1228Lu13;
                    } catch (Throwable th12) {
                        c1228Lu11 = c1228Lu13;
                        th = th12;
                        c8854wx1 = c8854wx18;
                        c5766lQ1 = c5766lQ9;
                        socket = (Socket) c5766lQ1.O;
                        if (socket != null) {
                            socket.close();
                            break;
                        }
                        c1644Pu2.R = c1228Lu11;
                        c1644Pu2.S = c8854wx1;
                        c1644Pu2.T = th;
                        c1644Pu2.U = null;
                        c1644Pu2.V = null;
                        c1644Pu2.W = null;
                        c1644Pu2.X = null;
                        c1644Pu2.b0 = 12;
                        if (c8854wx1.F(c1644Pu2) == xu) {
                            return xu;
                        }
                        autoCloseable = c8854wx1;
                        c1228Lu3 = c1228Lu11;
                        th2 = th;
                        autoCloseable.close();
                        c1228Lu3.c();
                        throw th2;
                    }
                    AbstractC9172y73.d("send error " + exc.getClass().getSimpleName());
                    if (c1228Lu11.m.get()) {
                        abstractC0493Es4 = c6156ms2;
                    } else {
                        abstractC0493Es4 = C7763ss2.b;
                    }
                    f(c1852Ru2, c1228Lu11, abstractC0493Es4);
                    socket6 = (Socket) c5766lQ2.O;
                    if (socket6 != null) {
                        socket6.close();
                        break;
                    }
                    c1644Pu2.R = c1228Lu11;
                    c1644Pu2.S = c8854wx3;
                    c1644Pu2.T = null;
                    c1644Pu2.U = null;
                    c1644Pu2.V = null;
                    c1644Pu2.W = null;
                    c1644Pu2.X = null;
                    c1644Pu2.b0 = 11;
                    if (c8854wx3.F(c1644Pu2) == xu) {
                        return xu;
                    }
                    c1228Lu8 = c1228Lu11;
                    c8854wx10 = c8854wx3;
                    c8854wx10.close();
                    c1228Lu8.c();
                    return ug7;
                case 3:
                    ug7 = (UG2) c1644Pu2.T;
                    C8854wx1 c8854wx19 = (C8854wx1) c1644Pu2.S;
                    c1228Lu4 = (C1228Lu2) c1644Pu2.R;
                    Gg3.i(objB);
                    c8854wx5 = c8854wx19;
                    c8854wx5.close();
                    c1228Lu4.c();
                    return ug7;
                case 4:
                    j3 = c1644Pu2.Y;
                    C5766lQ1 c5766lQ10 = c1644Pu2.W;
                    C8854wx1 c8854wx20 = c1644Pu2.V;
                    List list4 = c1644Pu2.U;
                    C4282fs2 c4282fs9 = (C4282fs2) c1644Pu2.T;
                    C1228Lu2 c1228Lu14 = (C1228Lu2) c1644Pu2.S;
                    C1852Ru2 c1852Ru5 = (C1852Ru2) c1644Pu2.R;
                    try {
                        Gg3.i(objB);
                        ug2 = ug7;
                        c6156ms2 = c6156ms2;
                        c9103xs2 = c9103xs2;
                        c4282fs4 = c4282fs9;
                        c1852Ru2 = c1852Ru5;
                        str2 = "send join timeout accepted=";
                        c1228Lu11 = c1228Lu14;
                        c5766lQ4 = c5766lQ10;
                        str = "send join refused rc=";
                        c8854wx6 = c8854wx20;
                        list = list4;
                        abstractC4301fx1 = (AbstractC4301fx1) objB;
                        if (c1228Lu11.m.get()) {
                            socket3 = (Socket) c5766lQ4.O;
                            if (socket3 != null) {
                                socket3.close();
                                break;
                            }
                            c1644Pu2.R = c1228Lu11;
                            c1644Pu2.S = c8854wx6;
                            ug3 = ug2;
                            c1644Pu2.T = ug3;
                            c1644Pu2.U = null;
                            c1644Pu2.V = null;
                            c1644Pu2.W = null;
                            c1644Pu2.b0 = 5;
                            if (c8854wx6.F(c1644Pu2) == xu) {
                                return xu;
                            }
                            c1228Lu5 = c1228Lu11;
                            c8854wx7 = c8854wx6;
                            c8854wx7.close();
                            c1228Lu5.c();
                            return ug3;
                        }
                        ug7 = ug2;
                        if (!(abstractC4301fx1 instanceof C3498cx1)) {
                            if (abstractC4301fx1 instanceof C3765dx1) {
                                AbstractC9172y73.d(str + ((C3765dx1) abstractC4301fx1).a);
                                context = c1852Ru2.a;
                                if (((C3765dx1) abstractC4301fx1).a == 1) {
                                    abstractC0493Es3 = c9103xs2;
                                } else {
                                    abstractC0493Es2E2 = AbstractC8368v73.e(context);
                                    if (abstractC0493Es2E2 == null) {
                                        abstractC0493Es3 = c7228qs2;
                                    } else {
                                        abstractC0493Es3 = abstractC0493Es2E2;
                                    }
                                }
                                f(c1852Ru2, c1228Lu11, abstractC0493Es3);
                                socket5 = (Socket) c5766lQ4.O;
                                if (socket5 != null) {
                                    socket5.close();
                                    break;
                                }
                                c1644Pu2.R = c1228Lu11;
                                c1644Pu2.S = c8854wx6;
                                c1644Pu2.T = ug7;
                                c1644Pu2.U = null;
                                c1644Pu2.V = null;
                                c1644Pu2.W = null;
                                c1644Pu2.b0 = 6;
                                if (c8854wx6.F(c1644Pu2) == xu) {
                                    return xu;
                                }
                                c1228Lu7 = c1228Lu11;
                                c8854wx9 = c8854wx6;
                                ug6 = ug7;
                                c8854wx9.close();
                                c1228Lu7.c();
                                return ug6;
                            }
                            ug7 = ug7;
                            if (!(abstractC4301fx1 instanceof C4033ex1)) {
                                throw new C6288nN();
                            }
                            value = c1852Ru2.b.getValue();
                            if (value instanceof C5632kv2) {
                                c5632kv2 = (C5632kv2) value;
                            } else {
                                c5632kv2 = null;
                            }
                            if (c5632kv2 == null) {
                                i2 = 0;
                            } else {
                                i2 = 0;
                            }
                            abstractC0493Es2E = AbstractC8368v73.e(c1852Ru2.a);
                            boolean zC3 = ((C4033ex1) abstractC4301fx1).c();
                            if (abstractC0493Es2E != null) {
                                abstractC0493Es2 = abstractC0493Es2E;
                            } else if (i2 == 0) {
                                abstractC0493Es2 = c7228qs2;
                            } else {
                                abstractC0493Es2 = c7228qs2;
                            }
                            int iA3 = ((C4033ex1) abstractC4301fx1).a();
                            int iB3 = ((C4033ex1) abstractC4301fx1).b();
                            if (abstractC0493Es2E != null) {
                                str3 = "-";
                            } else {
                                str3 = "-";
                            }
                            AbstractC9172y73.d(str2 + i2 + " attempts=" + iA3 + " last_rc=" + iB3 + " local=" + str3 + " why=" + abstractC0493Es2.a);
                            f(c1852Ru2, c1228Lu11, abstractC0493Es2);
                            socket4 = (Socket) c5766lQ4.O;
                            if (socket4 != null) {
                                socket4.close();
                                break;
                            }
                            c1644Pu2.R = c1228Lu11;
                            c1644Pu2.S = c8854wx6;
                            c1644Pu2.T = ug7;
                            c1644Pu2.U = null;
                            c1644Pu2.V = null;
                            c1644Pu2.W = null;
                            c1644Pu2.b0 = 7;
                            if (c8854wx6.F(c1644Pu2) == xu) {
                                return xu;
                            }
                            c1228Lu6 = c1228Lu11;
                            c8854wx8 = c8854wx6;
                            ug5 = ug7;
                            c8854wx8.close();
                            c1228Lu6.c();
                            return ug5;
                            exc = e;
                            c5766lQ2 = c5766lQ4;
                            c8854wx3 = c8854wx6;
                            AbstractC9172y73.d("send error " + exc.getClass().getSimpleName());
                            if (c1228Lu11.m.get()) {
                                abstractC0493Es4 = c6156ms2;
                            } else {
                                abstractC0493Es4 = C7763ss2.b;
                            }
                            f(c1852Ru2, c1228Lu11, abstractC0493Es4);
                            socket6 = (Socket) c5766lQ2.O;
                            if (socket6 != null) {
                                socket6.close();
                                break;
                            }
                            c1644Pu2.R = c1228Lu11;
                            c1644Pu2.S = c8854wx3;
                            c1644Pu2.T = null;
                            c1644Pu2.U = null;
                            c1644Pu2.V = null;
                            c1644Pu2.W = null;
                            c1644Pu2.X = null;
                            c1644Pu2.b0 = 11;
                            if (c8854wx3.F(c1644Pu2) == xu) {
                                return xu;
                            }
                            c1228Lu8 = c1228Lu11;
                            c8854wx10 = c8854wx3;
                            c8854wx10.close();
                            c1228Lu8.c();
                            return ug7;
                        }
                        InetAddress inetAddressA3 = ((C3498cx1) abstractC4301fx1).a();
                        AbstractC9172y73.d("send joined ms=" + (SystemClock.elapsedRealtime() - j3));
                        c1852Ru2.d(C2268Vu2.b);
                        int i8 = c4282fs4.c;
                        c1644Pu2.R = c1852Ru2;
                        c1644Pu2.S = c1228Lu11;
                        c1644Pu2.T = c4282fs4;
                        c1644Pu2.U = list;
                        c1644Pu2.V = c8854wx6;
                        c1644Pu2.W = c5766lQ4;
                        c1644Pu2.X = c5766lQ4;
                        c1644Pu2.b0 = 8;
                        objB = c1852Ru2.b(c1228Lu11, inetAddressA3, i8, c1644Pu2);
                        if (objB == xu) {
                            return xu;
                        }
                        c5766lQ5 = c5766lQ4;
                        list2 = list;
                        c4282fs5 = c4282fs4;
                        c5766lQ7 = c5766lQ4;
                        c8854wx12 = c8854wx6;
                        c5766lQ7.O = objB;
                        obj = c5766lQ5.O;
                        if (obj == null) {
                            if (!c1228Lu11.m.get()) {
                                f(c1852Ru2, c1228Lu11, C6424ns2.b);
                                break;
                            }
                            socket7 = (Socket) c5766lQ5.O;
                            if (socket7 != null) {
                                socket7.close();
                                break;
                            }
                            c1644Pu2.R = c1228Lu11;
                            c1644Pu2.S = c8854wx12;
                            c1644Pu2.T = ug7;
                            c1644Pu2.U = null;
                            c1644Pu2.V = null;
                            c1644Pu2.W = null;
                            c1644Pu2.X = null;
                            c1644Pu2.b0 = 9;
                            if (c8854wx12.F(c1644Pu2) == xu) {
                                return xu;
                            }
                            c1228Lu9 = c1228Lu11;
                            c8854wx14 = c8854wx12;
                            c8854wx14.close();
                            c1228Lu9.c();
                            return ug7;
                        }
                        ((Socket) obj).setSoTimeout(30000);
                        ((Socket) c5766lQ5.O).setTcpNoDelay(true);
                        arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
                        it = list2.iterator();
                        c8854wx12 = c8854wx12;
                        while (it.hasNext()) {
                            D42 d44 = (D42) it.next();
                            c8854wx15 = c8854wx12;
                            Iterator it4 = it;
                            ug4 = ug7;
                            arrayList.add(new C1648Pv2(d44.b, d44.c, d44.d, new C7038q92(7, c1852Ru2, d44)));
                            it = it4;
                            c8854wx12 = c8854wx15;
                            ug7 = ug4;
                            break;
                        }
                        c8854wx15 = c8854wx12;
                        ug4 = ug7;
                        C5498kQ1 c5498kQ3 = new C5498kQ1();
                        C5230jQ1 c5230jQ3 = new C5230jQ1();
                        c5230jQ3.O = -1;
                        long jElapsedRealtime4 = SystemClock.elapsedRealtime();
                        BufferedInputStream bufferedInputStream3 = new BufferedInputStream(((Socket) c5766lQ5.O).getInputStream());
                        BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(((Socket) c5766lQ5.O).getOutputStream(), 65536);
                        byte[] bArr3 = c4282fs5.d;
                        abstractC1336Mv2S = Ki3.S(bufferedInputStream3, bufferedOutputStream3, Arrays.copyOf(bArr3, bArr3.length), arrayList, new C4956iO1(c1228Lu11, 25), new C0317Da2(c5498kQ3, c5230jQ3, c1852Ru2, 8));
                        jC = AbstractC9316yf3.c(SystemClock.elapsedRealtime() - jElapsedRealtime4, 1L);
                        if (abstractC1336Mv2S instanceof C1129Kv2) {
                            AbstractC9172y73.d("send stream done files=" + ((C1129Kv2) abstractC1336Mv2S).a + " bytes=" + ((C1129Kv2) abstractC1336Mv2S).a() + " ms=" + jC + " kbps=" + ((((C1129Kv2) abstractC1336Mv2S).a() * ((long) 8)) / jC));
                            c1852Ru2.d(new C1956Su2(((C1129Kv2) abstractC1336Mv2S).a, ((C1129Kv2) abstractC1336Mv2S).a()));
                        } else if (abstractC1336Mv2S instanceof C1232Lv2) {
                            abstractC0493Es5 = ((C1232Lv2) abstractC1336Mv2S).a;
                            i3 = ((C1232Lv2) abstractC1336Mv2S).b;
                            if (c1852Ru2.f == c1228Lu11) {
                                if (c1228Lu11.m.get()) {
                                    abstractC0493Es5 = c6156ms2;
                                }
                                c1852Ru2.d(new C2164Uu2(abstractC0493Es5, i3));
                                break;
                            }
                        }
                        socket8 = (Socket) c5766lQ5.O;
                        if (socket8 != null) {
                            socket8.close();
                            break;
                        }
                        c1644Pu2.R = c1228Lu11;
                        c1644Pu2.S = c8854wx15;
                        c1644Pu2.T = null;
                        c1644Pu2.U = null;
                        c1644Pu2.V = null;
                        c1644Pu2.W = null;
                        c1644Pu2.X = null;
                        c1644Pu2.b0 = 10;
                        if (c8854wx15.F(c1644Pu2) == xu) {
                            return xu;
                        }
                        c1228Lu10 = c1228Lu11;
                        c8854wx16 = c8854wx15;
                        c8854wx16.close();
                        c1228Lu10.c();
                        return ug4;
                        ug4 = ug7;
                        c8854wx13 = c8854wx12;
                        exc = e;
                        c5766lQ6 = c5766lQ5;
                        c8854wx11 = c8854wx13;
                        ug7 = ug4;
                        c5766lQ2 = c5766lQ6;
                        c8854wx3 = c8854wx11;
                        AbstractC9172y73.d("send error " + exc.getClass().getSimpleName());
                        if (c1228Lu11.m.get()) {
                            abstractC0493Es4 = c6156ms2;
                        } else {
                            abstractC0493Es4 = C7763ss2.b;
                        }
                        f(c1852Ru2, c1228Lu11, abstractC0493Es4);
                        socket6 = (Socket) c5766lQ2.O;
                        if (socket6 != null) {
                            socket6.close();
                            break;
                        }
                        c1644Pu2.R = c1228Lu11;
                        c1644Pu2.S = c8854wx3;
                        c1644Pu2.T = null;
                        c1644Pu2.U = null;
                        c1644Pu2.V = null;
                        c1644Pu2.W = null;
                        c1644Pu2.X = null;
                        c1644Pu2.b0 = 11;
                        if (c8854wx3.F(c1644Pu2) == xu) {
                            return xu;
                        }
                        c1228Lu8 = c1228Lu11;
                        c8854wx10 = c8854wx3;
                        c8854wx10.close();
                        c1228Lu8.c();
                        return ug7;
                    } catch (CancellationException e34) {
                        throw e34;
                    } catch (Exception e35) {
                        c5766lQ2 = c5766lQ10;
                        exc = e35;
                        c1852Ru2 = c1852Ru5;
                        c8854wx3 = c8854wx20;
                        ug7 = ug7;
                        c6156ms2 = c6156ms2;
                        c1228Lu11 = c1228Lu14;
                    } catch (Throwable th13) {
                        c5766lQ1 = c5766lQ10;
                        th = th13;
                        c8854wx1 = c8854wx20;
                        c1228Lu11 = c1228Lu14;
                        socket = (Socket) c5766lQ1.O;
                        if (socket != null) {
                            socket.close();
                            break;
                        }
                        c1644Pu2.R = c1228Lu11;
                        c1644Pu2.S = c8854wx1;
                        c1644Pu2.T = th;
                        c1644Pu2.U = null;
                        c1644Pu2.V = null;
                        c1644Pu2.W = null;
                        c1644Pu2.X = null;
                        c1644Pu2.b0 = 12;
                        if (c8854wx1.F(c1644Pu2) == xu) {
                            return xu;
                        }
                        autoCloseable = c8854wx1;
                        c1228Lu3 = c1228Lu11;
                        th2 = th;
                        autoCloseable.close();
                        c1228Lu3.c();
                        throw th2;
                    }
                    break;
                case 5:
                    ug3 = (UG2) c1644Pu2.T;
                    C8854wx1 c8854wx21 = (C8854wx1) c1644Pu2.S;
                    c1228Lu5 = (C1228Lu2) c1644Pu2.R;
                    Gg3.i(objB);
                    c8854wx7 = c8854wx21;
                    c8854wx7.close();
                    c1228Lu5.c();
                    return ug3;
                case 6:
                    ug6 = (UG2) c1644Pu2.T;
                    C8854wx1 c8854wx22 = (C8854wx1) c1644Pu2.S;
                    c1228Lu7 = (C1228Lu2) c1644Pu2.R;
                    Gg3.i(objB);
                    c8854wx9 = c8854wx22;
                    c8854wx9.close();
                    c1228Lu7.c();
                    return ug6;
                case 7:
                    ug5 = (UG2) c1644Pu2.T;
                    C8854wx1 c8854wx23 = (C8854wx1) c1644Pu2.S;
                    c1228Lu6 = (C1228Lu2) c1644Pu2.R;
                    Gg3.i(objB);
                    c8854wx8 = c8854wx23;
                    c8854wx8.close();
                    c1228Lu6.c();
                    return ug5;
                case 8:
                    C5766lQ1 c5766lQ11 = c1644Pu2.X;
                    C5766lQ1 c5766lQ12 = c1644Pu2.W;
                    C8854wx1 c8854wx24 = c1644Pu2.V;
                    list2 = c1644Pu2.U;
                    c4282fs5 = (C4282fs2) c1644Pu2.T;
                    C1228Lu2 c1228Lu15 = (C1228Lu2) c1644Pu2.S;
                    c1852Ru2 = (C1852Ru2) c1644Pu2.R;
                    try {
                        Gg3.i(objB);
                        c5766lQ5 = c5766lQ12;
                        c6156ms2 = c6156ms2;
                        c5766lQ7 = c5766lQ11;
                        c1228Lu11 = c1228Lu15;
                        c8854wx12 = c8854wx24;
                        c5766lQ7.O = objB;
                        obj = c5766lQ5.O;
                        if (obj == null) {
                            if (!c1228Lu11.m.get()) {
                                f(c1852Ru2, c1228Lu11, C6424ns2.b);
                                break;
                            }
                            socket7 = (Socket) c5766lQ5.O;
                            if (socket7 != null) {
                                socket7.close();
                                break;
                            }
                            c1644Pu2.R = c1228Lu11;
                            c1644Pu2.S = c8854wx12;
                            c1644Pu2.T = ug7;
                            c1644Pu2.U = null;
                            c1644Pu2.V = null;
                            c1644Pu2.W = null;
                            c1644Pu2.X = null;
                            c1644Pu2.b0 = 9;
                            if (c8854wx12.F(c1644Pu2) == xu) {
                                return xu;
                            }
                            c1228Lu9 = c1228Lu11;
                            c8854wx14 = c8854wx12;
                            c8854wx14.close();
                            c1228Lu9.c();
                            return ug7;
                        }
                        ((Socket) obj).setSoTimeout(30000);
                        ((Socket) c5766lQ5.O).setTcpNoDelay(true);
                        arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
                        it = list2.iterator();
                        c8854wx12 = c8854wx12;
                        while (it.hasNext()) {
                            D42 d45 = (D42) it.next();
                            c8854wx15 = c8854wx12;
                            Iterator it5 = it;
                            ug4 = ug7;
                            arrayList.add(new C1648Pv2(d45.b, d45.c, d45.d, new C7038q92(7, c1852Ru2, d45)));
                            it = it5;
                            c8854wx12 = c8854wx15;
                            ug7 = ug4;
                            break;
                        }
                        c8854wx15 = c8854wx12;
                        ug4 = ug7;
                        C5498kQ1 c5498kQ4 = new C5498kQ1();
                        C5230jQ1 c5230jQ4 = new C5230jQ1();
                        c5230jQ4.O = -1;
                        long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                        BufferedInputStream bufferedInputStream4 = new BufferedInputStream(((Socket) c5766lQ5.O).getInputStream());
                        BufferedOutputStream bufferedOutputStream4 = new BufferedOutputStream(((Socket) c5766lQ5.O).getOutputStream(), 65536);
                        byte[] bArr4 = c4282fs5.d;
                        abstractC1336Mv2S = Ki3.S(bufferedInputStream4, bufferedOutputStream4, Arrays.copyOf(bArr4, bArr4.length), arrayList, new C4956iO1(c1228Lu11, 25), new C0317Da2(c5498kQ4, c5230jQ4, c1852Ru2, 8));
                        jC = AbstractC9316yf3.c(SystemClock.elapsedRealtime() - jElapsedRealtime5, 1L);
                        if (abstractC1336Mv2S instanceof C1129Kv2) {
                            AbstractC9172y73.d("send stream done files=" + ((C1129Kv2) abstractC1336Mv2S).a + " bytes=" + ((C1129Kv2) abstractC1336Mv2S).a() + " ms=" + jC + " kbps=" + ((((C1129Kv2) abstractC1336Mv2S).a() * ((long) 8)) / jC));
                            c1852Ru2.d(new C1956Su2(((C1129Kv2) abstractC1336Mv2S).a, ((C1129Kv2) abstractC1336Mv2S).a()));
                        } else if (abstractC1336Mv2S instanceof C1232Lv2) {
                            abstractC0493Es5 = ((C1232Lv2) abstractC1336Mv2S).a;
                            i3 = ((C1232Lv2) abstractC1336Mv2S).b;
                            if (c1852Ru2.f == c1228Lu11) {
                                if (c1228Lu11.m.get()) {
                                    abstractC0493Es5 = c6156ms2;
                                }
                                c1852Ru2.d(new C2164Uu2(abstractC0493Es5, i3));
                                break;
                            }
                        }
                        socket8 = (Socket) c5766lQ5.O;
                        if (socket8 != null) {
                            socket8.close();
                            break;
                        }
                        c1644Pu2.R = c1228Lu11;
                        c1644Pu2.S = c8854wx15;
                        c1644Pu2.T = null;
                        c1644Pu2.U = null;
                        c1644Pu2.V = null;
                        c1644Pu2.W = null;
                        c1644Pu2.X = null;
                        c1644Pu2.b0 = 10;
                        if (c8854wx15.F(c1644Pu2) == xu) {
                            return xu;
                        }
                        c1228Lu10 = c1228Lu11;
                        c8854wx16 = c8854wx15;
                        c8854wx16.close();
                        c1228Lu10.c();
                        return ug4;
                        ug4 = ug7;
                        c8854wx13 = c8854wx12;
                        exc = e;
                        c5766lQ6 = c5766lQ5;
                        c8854wx11 = c8854wx13;
                    } catch (CancellationException e36) {
                        throw e36;
                    } catch (Exception e37) {
                        exc = e37;
                        c1228Lu11 = c1228Lu15;
                        ug7 = ug7;
                        c6156ms2 = c6156ms2;
                        c5766lQ2 = c5766lQ12;
                        c8854wx3 = c8854wx24;
                    } catch (Throwable th14) {
                        th = th14;
                        c1228Lu11 = c1228Lu15;
                        c5766lQ1 = c5766lQ12;
                        c8854wx1 = c8854wx24;
                        socket = (Socket) c5766lQ1.O;
                        if (socket != null) {
                            socket.close();
                            break;
                        }
                        c1644Pu2.R = c1228Lu11;
                        c1644Pu2.S = c8854wx1;
                        c1644Pu2.T = th;
                        c1644Pu2.U = null;
                        c1644Pu2.V = null;
                        c1644Pu2.W = null;
                        c1644Pu2.X = null;
                        c1644Pu2.b0 = 12;
                        if (c8854wx1.F(c1644Pu2) == xu) {
                            return xu;
                        }
                        autoCloseable = c8854wx1;
                        c1228Lu3 = c1228Lu11;
                        th2 = th;
                        autoCloseable.close();
                        c1228Lu3.c();
                        throw th2;
                    }
                    ug7 = ug4;
                    c5766lQ2 = c5766lQ6;
                    c8854wx3 = c8854wx11;
                    AbstractC9172y73.d("send error " + exc.getClass().getSimpleName());
                    if (c1228Lu11.m.get()) {
                        abstractC0493Es4 = c6156ms2;
                    } else {
                        abstractC0493Es4 = C7763ss2.b;
                    }
                    f(c1852Ru2, c1228Lu11, abstractC0493Es4);
                    socket6 = (Socket) c5766lQ2.O;
                    if (socket6 != null) {
                        socket6.close();
                        break;
                    }
                    c1644Pu2.R = c1228Lu11;
                    c1644Pu2.S = c8854wx3;
                    c1644Pu2.T = null;
                    c1644Pu2.U = null;
                    c1644Pu2.V = null;
                    c1644Pu2.W = null;
                    c1644Pu2.X = null;
                    c1644Pu2.b0 = 11;
                    if (c8854wx3.F(c1644Pu2) == xu) {
                        return xu;
                    }
                    c1228Lu8 = c1228Lu11;
                    c8854wx10 = c8854wx3;
                    c8854wx10.close();
                    c1228Lu8.c();
                    return ug7;
                case 9:
                    ug7 = (UG2) c1644Pu2.T;
                    C8854wx1 c8854wx25 = (C8854wx1) c1644Pu2.S;
                    c1228Lu9 = (C1228Lu2) c1644Pu2.R;
                    Gg3.i(objB);
                    c8854wx14 = c8854wx25;
                    c8854wx14.close();
                    c1228Lu9.c();
                    return ug7;
                case 10:
                    C8854wx1 c8854wx26 = (C8854wx1) c1644Pu2.S;
                    c1228Lu10 = (C1228Lu2) c1644Pu2.R;
                    Gg3.i(objB);
                    ug4 = ug7;
                    c8854wx16 = c8854wx26;
                    c8854wx16.close();
                    c1228Lu10.c();
                    return ug4;
                case 11:
                    C8854wx1 c8854wx27 = (C8854wx1) c1644Pu2.S;
                    c1228Lu8 = (C1228Lu2) c1644Pu2.R;
                    Gg3.i(objB);
                    ug7 = ug7;
                    c8854wx10 = c8854wx27;
                    c8854wx10.close();
                    c1228Lu8.c();
                    return ug7;
                case 12:
                    th2 = (Throwable) c1644Pu2.T;
                    AutoCloseable autoCloseable2 = (C8854wx1) c1644Pu2.S;
                    c1228Lu3 = (C1228Lu2) c1644Pu2.R;
                    Gg3.i(objB);
                    autoCloseable = autoCloseable2;
                    autoCloseable.close();
                    c1228Lu3.c();
                    throw th2;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th15) {
            th = th15;
            c5766lQ1 = str4;
            c8854wx1 = str5;
        }
    }
}
