package com.getmaya.android.tapsend;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.nfc.cardemulation.HostApduService;
import android.os.Build;
import android.os.Bundle;
import com.getmaya.android.R;
import defpackage.A73;
import defpackage.AbstractC0094Ax;
import defpackage.AbstractC0450Ei;
import defpackage.AbstractC0817Hv2;
import defpackage.AbstractC0913It2;
import defpackage.AbstractC2347Wo1;
import defpackage.AbstractC2451Xo1;
import defpackage.AbstractC2951au1;
import defpackage.AbstractC3672db3;
import defpackage.AbstractC3708dj;
import defpackage.AbstractC5030if3;
import defpackage.AbstractC6168mv2;
import defpackage.AbstractC8011tn2;
import defpackage.AbstractC8575vu2;
import defpackage.AbstractC8765wc3;
import defpackage.AbstractC9172y73;
import defpackage.AbstractC9316yf3;
import defpackage.C0164Bo1;
import defpackage.C0584Fp1;
import defpackage.C0684Go1;
import defpackage.C0892Io1;
import defpackage.C0991Jn0;
import defpackage.C1852Ru2;
import defpackage.C2020Tk2;
import defpackage.C2056Tt2;
import defpackage.C2160Ut2;
import defpackage.C2248Vp2;
import defpackage.C2264Vt2;
import defpackage.C2368Wt2;
import defpackage.C2555Yo1;
import defpackage.C3208br2;
import defpackage.C3220bu2;
import defpackage.C3487cu2;
import defpackage.C4282fs2;
import defpackage.C4956iO1;
import defpackage.C5360ju2;
import defpackage.C6288nN;
import defpackage.C6964pt2;
import defpackage.C7232qt2;
import defpackage.C7767st2;
import defpackage.C8035tt2;
import defpackage.C8303ut2;
import defpackage.C8571vt2;
import defpackage.C8839wt2;
import defpackage.C9107xt2;
import defpackage.EnumC0635Gc0;
import defpackage.FA;
import defpackage.I73;
import defpackage.LQ1;
import defpackage.LS1;
import defpackage.NU1;
import defpackage.OU1;
import defpackage.UG2;
import defpackage.W73;
import defpackage.ZN1;
import java.io.ByteArrayOutputStream;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/tapsend/TapHceService;", "Landroid/nfc/cardemulation/HostApduService;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
public final class TapHceService extends HostApduService {
    public final C3208br2 O = new C3208br2(new C4956iO1(this, 22));

    /* JADX WARN: Code duplicated, block: B:76:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0164 A[Catch: all -> 0x0140, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0140, blocks: (B:59:0x0111, B:61:0x011c, B:63:0x012c, B:67:0x0138, B:70:0x0144, B:71:0x0149, B:72:0x014a, B:73:0x0154, B:77:0x0164, B:81:0x016d, B:83:0x0171, B:86:0x0178), top: B:161:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object, pt2] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final byte[] a(byte[] bArr) throws Throwable {
        Object c8035tt2;
        byte[] bArr2;
        long j;
        W73 c2160Ut2;
        String str;
        String str2;
        Object nu1;
        ZN1 zn1;
        AbstractC6168mv2 abstractC6168mv2;
        ZN1 zn2;
        AbstractC6168mv2 abstractC6168mv3;
        ?? r5 = 2;
        try {
            c8035tt2 = AbstractC0913It2.d(bArr);
        } catch (Exception unused) {
            c8035tt2 = new C8035tt2(27264);
        }
        if (c8035tt2 instanceof C8839wt2) {
            if (!((C8839wt2) c8035tt2).b) {
                byte[] bArr3 = AbstractC0913It2.a;
                return new byte[]{(byte) 106, (byte) 27266};
            }
            int iB = b();
            C1852Ru2 c1852Ru2 = C1852Ru2.j;
            int i = (c1852Ru2 == null || (zn2 = c1852Ru2.c) == null || (abstractC6168mv3 = (AbstractC6168mv2) zn2.O.getValue()) == null || !abstractC6168mv3.a()) ? 0 : 1;
            AbstractC9172y73.d("hce select refusal=" + (iB != 0 ? AbstractC2951au1.k(iB).toLowerCase(Locale.ROOT) : "none") + " sending=" + i);
            byte[] bArr4 = AbstractC0913It2.a;
            boolean z = iB == 0 && i != 0;
            LS1 ls1 = new LS1(5);
            ls1.p(77);
            ls1.p(84);
            ls1.p(1);
            ls1.p(1);
            if (iB != 0) {
                ls1.p(1);
                ls1.p(AbstractC0094Ax.C(iB));
            } else if (z) {
                ls1.p(2);
            } else {
                ls1.p(0);
            }
            ls1.o(36864);
            return ((ByteArrayOutputStream) ls1.O).toByteArray();
        }
        if (!(c8035tt2 instanceof C8303ut2)) {
            if (c8035tt2 instanceof C8571vt2) {
                AbstractC9172y73.d("hce offer version=" + ((C8571vt2) c8035tt2).b);
                return AbstractC0913It2.c(new C7232qt2(6));
            }
            if (c8035tt2 instanceof C8035tt2) {
                C8035tt2 c8035tt3 = (C8035tt2) c8035tt2;
                AbstractC9172y73.d("hce malformed sw=" + Integer.toHexString(c8035tt3.b));
                byte[] bArr5 = AbstractC0913It2.a;
                int i2 = c8035tt3.b;
                bArr2 = new byte[]{(byte) (i2 >> 8), (byte) i2};
            } else {
                if (!(c8035tt2 instanceof C9107xt2)) {
                    throw new C6288nN();
                }
                byte[] bArr6 = AbstractC0913It2.a;
                int i3 = ((C9107xt2) c8035tt2).b;
                bArr2 = new byte[]{(byte) (i3 >> 8), (byte) i3};
            }
            return bArr2;
        }
        int iB2 = b();
        if (iB2 != 0) {
            return AbstractC0913It2.c(new C7232qt2(iB2));
        }
        byte[] bArr7 = AbstractC0913It2.a;
        C3487cu2 c3487cu2Q = C3487cu2.m.q(this);
        C0991Jn0 c0991Jn0 = ((C8303ut2) c8035tt2).b;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1852Ru2 c1852Ru3 = C1852Ru2.j;
        boolean z2 = (c1852Ru3 == null || (zn1 = c1852Ru3.c) == null || (abstractC6168mv2 = (AbstractC6168mv2) zn1.O.getValue()) == null || !abstractC6168mv2.a()) ? false : true;
        FA fa = c3487cu2Q.d;
        boolean z3 = z2 || ((AbstractC8575vu2) c3487cu2Q.b.getValue()).a();
        synchronized (fa) {
            try {
                try {
                    fa.d(jCurrentTimeMillis);
                    C2056Tt2 c2056Tt2 = (C2056Tt2) fa.c;
                    if (c2056Tt2 != null) {
                        if (Arrays.equals((byte[]) c2056Tt2.b.R, (byte[]) c0991Jn0.R)) {
                            int iC = AbstractC0094Ax.C(c2056Tt2.f);
                            if (iC == 0) {
                                c2160Ut2 = new C2368Wt2(c2056Tt2, fa.b(c2056Tt2, jCurrentTimeMillis, false));
                            } else if (iC == 1) {
                                c2160Ut2 = new C2368Wt2(c2056Tt2, fa.b(c2056Tt2, jCurrentTimeMillis, true));
                            } else {
                                if (iC != 2) {
                                    throw new C6288nN();
                                }
                                c2160Ut2 = new C2368Wt2(c2056Tt2, C7767st2.a);
                            }
                        } else if (z3) {
                            c2160Ut2 = new C2264Vt2();
                        } else if (c2056Tt2 != null || c2056Tt2.f == 3) {
                            byte[] bArr8 = new byte[8];
                            c3487cu2Q.f.nextBytes(bArr8);
                            String strD = AbstractC0450Ei.D(bArr8, "", null, null, C2248Vp2.U, 30);
                            LQ1 lq1 = C4282fs2.e;
                            SecureRandom secureRandom = c3487cu2Q.f;
                            String str3 = "DIRECT-" + A73.d(secureRandom, 2) + "-MayaTap" + A73.d(secureRandom, 4);
                            byte[] bArr9 = new byte[16];
                            secureRandom.nextBytes(bArr9);
                            C2056Tt2 c2056Tt3 = new C2056Tt2(strD, c0991Jn0, new C4282fs2(str3, A73.d(secureRandom, 20), secureRandom.nextInt(23000) + 42000, bArr9), jCurrentTimeMillis, fa.a + jCurrentTimeMillis);
                            fa.c = c2056Tt3;
                            j = jCurrentTimeMillis;
                            c2160Ut2 = new C2160Ut2(c2056Tt3, fa.b(c2056Tt3, j, false));
                        } else {
                            c2160Ut2 = new C2264Vt2();
                        }
                        j = jCurrentTimeMillis;
                    } else {
                        if (z3) {
                            c2160Ut2 = new C2264Vt2();
                        } else {
                            if (c2056Tt2 != null) {
                            }
                            byte[] bArr10 = new byte[8];
                            c3487cu2Q.f.nextBytes(bArr10);
                            String strD2 = AbstractC0450Ei.D(bArr10, "", null, null, C2248Vp2.U, 30);
                            LQ1 lq2 = C4282fs2.e;
                            SecureRandom secureRandom2 = c3487cu2Q.f;
                            String str4 = "DIRECT-" + A73.d(secureRandom2, 2) + "-MayaTap" + A73.d(secureRandom2, 4);
                            byte[] bArr11 = new byte[16];
                            secureRandom2.nextBytes(bArr11);
                            C2056Tt2 c2056Tt4 = new C2056Tt2(strD2, c0991Jn0, new C4282fs2(str4, A73.d(secureRandom2, 20), secureRandom2.nextInt(23000) + 42000, bArr11), jCurrentTimeMillis, fa.a + jCurrentTimeMillis);
                            fa.c = c2056Tt4;
                            j = jCurrentTimeMillis;
                            c2160Ut2 = new C2160Ut2(c2056Tt4, fa.b(c2056Tt4, j, false));
                        }
                        j = jCurrentTimeMillis;
                    }
                } catch (Throwable th) {
                    th = th;
                    r5 = fa;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
        if (c2160Ut2 instanceof C2160Ut2) {
            C2056Tt2 c2056Tt5 = ((C2160Ut2) c2160Ut2).a;
            C0584Fp1 c0584Fp1 = (C0584Fp1) c2056Tt5.b.Q;
            int i4 = c0584Fp1.b;
            long j2 = c0584Fp1.c;
            Set set = EnumC0635Gc0.P;
            AbstractC9172y73.d("recv offer new files=" + i4 + " bytes=" + j2 + " kinds=" + W73.h(c0584Fp1.d));
            c3487cu2Q.d(new C5360ju2(c2056Tt5.a, (C0584Fp1) c2056Tt5.b.Q, c2056Tt5.e));
            Context context = c3487cu2Q.a;
            String str5 = c2056Tt5.a;
            C0584Fp1 c0584Fp2 = (C0584Fp1) c2056Tt5.b.Q;
            long j3 = c2056Tt5.e - j;
            I73.b(context);
            String strH = c0584Fp2.a;
            if (AbstractC8011tn2.o(strH)) {
                strH = AbstractC8765wc3.h(context, R.string.system_tapsend_unknown_sender, new Object[0]);
            }
            int i5 = c0584Fp2.b;
            String strValueOf = String.valueOf(i5);
            LQ1 lq3 = AbstractC0817Hv2.a;
            String strG = AbstractC8765wc3.g(context, R.plurals.system_tapsend_offer_title, i5, strH, strValueOf, AbstractC0817Hv2.f(c0584Fp2.c));
            String strJ = AbstractC3708dj.j(AbstractC8765wc3.h(context, R.string.system_tapsend_offer_text, new Object[0]), c0584Fp2.d.contains(EnumC0635Gc0.APK) ? "\n".concat(AbstractC8765wc3.h(context, R.string.system_tapsend_app_file_warning, new Object[0])) : "");
            PendingIntent pendingIntentA = I73.a(62100001, context, "com.getmaya.android.tapsend.ACCEPT", str5);
            Intent action = new Intent(context, (Class<?>) TapActionReceiver.class).setAction("com.getmaya.android.tapsend.REJECT");
            if (str5 != null) {
                action.putExtra("tapsend_offer_id", str5);
            }
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 62100011, action, 201326592);
            PendingIntent pendingIntentA2 = I73.a(62100021, context, "com.getmaya.android.tapsend.SHOW", str5);
            C0892Io1 c0892Io1 = new C0892Io1(context, "maya_tapsend_offer");
            c0892Io1.B.icon = R.drawable.ic_stat_maya;
            c0892Io1.e = C0892Io1.c(strG);
            c0892Io1.f = C0892Io1.c(strJ);
            C0684Go1 c0684Go1 = new C0684Go1();
            c0684Go1.P = C0892Io1.c(strJ);
            c0892Io1.e(c0684Go1);
            c0892Io1.k = 1;
            c0892Io1.t = "recommendation";
            c0892Io1.d(16, true);
            c0892Io1.d(8, true);
            c0892Io1.g = pendingIntentA2;
            C0164Bo1 c0164Bo1 = new C0164Bo1(AbstractC8765wc3.h(context, R.string.system_tapsend_accept, new Object[0]), pendingIntentA);
            AbstractC3672db3.f(c0164Bo1);
            c0892Io1.b.add(c0164Bo1.a());
            c0892Io1.a(0, AbstractC8765wc3.h(context, R.string.system_tapsend_reject, new Object[0]), broadcast);
            c0892Io1.z = AbstractC9316yf3.c(j3, 1000L);
            AbstractC3672db3.e(context, c0892Io1, "maya_tapsend_offer");
            Notification notificationB = c0892Io1.b();
            try {
                NotificationManager notificationManagerD = I73.d(context);
                if (notificationManagerD != null) {
                    notificationManagerD.notify(62100001, notificationB);
                    nu1 = UG2.a;
                } else {
                    nu1 = null;
                }
            } catch (Throwable th3) {
                nu1 = new NU1(th3);
            }
            Throwable thA = OU1.a(nu1);
            if (thA != null) {
                AbstractC9172y73.d("offer_note_failed ".concat(thA.getClass().getSimpleName()));
            }
            String str6 = c2056Tt5.a;
            long j4 = c2056Tt5.e - j;
            C2020Tk2 c2020Tk2 = c3487cu2Q.h;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            c3487cu2Q.h = AbstractC5030if3.f(c3487cu2Q.e, null, 0, new C3220bu2(j4, c3487cu2Q, str6, null), 3);
        } else if (c2160Ut2 instanceof C2368Wt2) {
            int i6 = ((C2368Wt2) c2160Ut2).a.f;
            if (i6 == 1) {
                str2 = "PENDING";
            } else if (i6 == 2) {
                str2 = "ACCEPTED";
            } else {
                if (i6 != 3) {
                    throw null;
                }
                str2 = "REJECTED";
            }
            AbstractC9172y73.d("recv offer retap decision=".concat(str2.toLowerCase(Locale.ROOT)));
        } else if (c2160Ut2 instanceof C2264Vt2) {
            ?? r0 = C6964pt2.a;
            if (r0.equals(r0)) {
                str = "busy";
            } else {
                if (!r0.equals(C7767st2.a)) {
                    throw new C6288nN();
                }
                str = "rejected";
            }
            AbstractC9172y73.d("recv offer refused " + str);
        }
        return AbstractC0913It2.c(c2160Ut2.d());
    }

    public final int b() {
        NotificationChannel notificationChannelI;
        if (!getApplicationContext().getSharedPreferences("maya_tapsend", 0).getBoolean("tap_receive_enabled", true)) {
            return 2;
        }
        if (Build.VERSION.SDK_INT < 29) {
            return 3;
        }
        if (!((Boolean) this.O.getValue()).booleanValue()) {
            return 4;
        }
        NotificationManager notificationManager = new C2555Yo1(this).a;
        return (AbstractC2347Wo1.a(notificationManager) && ((notificationChannelI = AbstractC2451Xo1.i(notificationManager, "maya_tapsend_offer")) == null || notificationChannelI.getImportance() != 0)) ? 0 : 5;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            getApplicationContext().getSharedPreferences("maya_tapsend", 0);
        } catch (Throwable unused) {
        }
    }

    @Override // android.nfc.cardemulation.HostApduService
    public final void onDeactivated(int i) {
    }

    @Override // android.nfc.cardemulation.HostApduService
    public final byte[] processCommandApdu(byte[] bArr, Bundle bundle) {
        try {
            return a(bArr);
        } catch (Exception e) {
            AbstractC9172y73.d("hce error ".concat(e.getClass().getSimpleName()));
            byte[] bArr2 = AbstractC0913It2.a;
            return new byte[]{(byte) 105, (byte) 27013};
        }
    }
}
