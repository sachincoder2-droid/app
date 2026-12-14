package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.DashPathEffect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.tapsend.TapSendActivity;
import com.google.crypto.tink.subtle.Base64;
import com.google.firebase.components.ComponentRegistrar;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public final class Ki3 implements OU, EN, InterfaceC9364yr, InterfaceC4442gU, InterfaceC6916pi, E92, FN, InterfaceC6312nT, KM1 {
    public static Ki3 P;
    public static final Ki3 Q;
    public static final /* synthetic */ Ki3 S;
    public static final Ki3 T;
    public static final Ki3 U;
    public static final Ki3 V;
    public static volatile long W;
    public static volatile C3053bH0 X;
    public static volatile Ki3 Z;
    public static final Ki3 a0;
    public static final Ki3 b0;
    public static final Ki3 c0;
    public static final Ki3 e0;
    public static volatile boolean f0;
    public static final Ki3 g0;
    public static final /* synthetic */ Ki3 h0;
    public static final Ki3 i0;
    public final /* synthetic */ int O;
    public static final int[] R = {0, 125, 250, 375, 500, 625, 750, 875, 1000};
    public static final Object Y = new Object();
    public static final byte[] d0 = {77, 84, 65, 80};

    static {
        byte b = 0;
        Q = new Ki3(1, b);
        S = new Ki3(3, b);
        T = new Ki3(4, b);
        U = new Ki3(5, b);
        V = new Ki3(7, b);
        a0 = new Ki3(9, b);
        b0 = new Ki3(11, b);
        c0 = new Ki3(12, b);
        e0 = new Ki3(14, b);
        g0 = new Ki3(15, b);
        h0 = new Ki3(16, b);
        i0 = new Ki3(17, b);
    }

    public /* synthetic */ Ki3(int i, byte b) {
        this.O = i;
    }

    public static boolean A(char c) {
        return Character.isLetterOrDigit(c) || c == '_';
    }

    public static int B(long j, long j2, boolean z) {
        if (z) {
            return j >= j2 ? 1 : 2;
        }
        return 3;
    }

    public static boolean C(long j, long j2, long j3, boolean z, long j4, boolean z2, long j5) {
        long j6 = j - j2;
        if (j6 >= j4) {
            return false;
        }
        if (!z) {
            return true;
        }
        if (!z2 || j3 >= j2) {
            return j3 > 0 && j - j3 < j5;
        }
        return j6 < 1500;
    }

    public static AbstractC5218jN1 D(Context context, List list, List list2) {
        Object nu1;
        if (list.isEmpty()) {
            return new C4684hN1("no files");
        }
        String strO = o(list2);
        C7897tN1 c7897tN1B = AbstractC6637of3.b(context.getPackageName(), x(context, strO, list.size() > 1));
        Object nu2 = UG2.a;
        if (c7897tN1B != null) {
            Intent intentT = T(context, list, strO);
            String str = c7897tN1B.b;
            String str2 = c7897tN1B.a;
            try {
                context.startActivity(intentT.setComponent(new ComponentName(str2, str)));
                nu1 = nu2;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            boolean z = true ^ (nu1 instanceof NU1);
            String str3 = z ? "direct" : "direct_refused";
            String strL = L(str2);
            int size = list.size();
            StringBuilder sbN = AbstractC0094Ax.n("quickshare open=", str3, " pkg=", strL, " files=");
            sbN.append(size);
            AbstractC9172y73.d(sbN.toString());
            if (z) {
                return new C4952iN1(c7897tN1B.c);
            }
        }
        try {
            context.startActivity(Intent.createChooser(T(context, list, strO), null).addFlags(268435457));
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Throwable thA = OU1.a(nu2);
        if (thA != null) {
            AbstractC9172y73.d("quickshare open=failed ".concat(u(thA)));
            return new C4684hN1(u(thA));
        }
        AbstractC9172y73.d("quickshare open=chooser files=" + list.size());
        return C4416gN1.a;
    }

    public static int F(int i, String str) {
        int length = str.length();
        if (i > length) {
            i = length;
        }
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            if (str.charAt(i3) == '\n') {
                i2++;
            }
        }
        return i2;
    }

    public static void G(Socket socket) {
        int i;
        try {
            socket.shutdownOutput();
            socket.setSoTimeout(500);
            InputStream inputStream = socket.getInputStream();
            byte[] bArr = new byte[65536];
            long jNanoTime = 3000000000L + System.nanoTime();
            while (System.nanoTime() < jNanoTime) {
                try {
                    i = inputStream.read(bArr);
                } catch (SocketTimeoutException unused) {
                    i = 0;
                }
                if (i < 0) {
                    return;
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public static void H(Context context, String str, boolean z, boolean z2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z2) {
            long j = jCurrentTimeMillis - W;
            if (0 <= j && j < 2000) {
                return;
            }
        }
        W = jCurrentTimeMillis;
        try {
            context.getApplicationContext().getSharedPreferences("maya_conversation_cut", 0).edit().putLong("turn_at", jCurrentTimeMillis).putBoolean("live", true).putString("engine", str).putBoolean("licensed", z).putBoolean("minor_locked", z2).apply();
        } catch (Throwable unused) {
        }
    }

    public static ArrayList I(String str, String str2) {
        ArrayList arrayList = new ArrayList(2);
        int iL = AbstractC5868ln2.L(str, str2, 0, false, 6);
        while (iL >= 0) {
            boolean z = true;
            boolean z2 = (iL != 0 && A(AbstractC5868ln2.E(str2)) && A(str.charAt(iL + (-1)))) ? false : true;
            int length = str2.length() + iL;
            if (length < str.length() && A(AbstractC5868ln2.N(str2)) && A(str.charAt(length))) {
                z = false;
            }
            if (z2 && z) {
                arrayList.add(Integer.valueOf(iL));
            }
            iL = AbstractC5868ln2.L(str, str2, str2.length() + iL, false, 4);
        }
        return arrayList;
    }

    public static ArrayList J(String str) {
        if (str == null) {
            str = "";
        }
        List listD0 = AbstractC5868ln2.d0(str, new char[]{','}, 0, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            Long lK = AbstractC7743sn2.k(AbstractC5868ln2.s0((String) it.next()).toString());
            if (lK != null) {
                arrayList.add(lK);
            }
        }
        return arrayList;
    }

    public static YG0 K(Context context) {
        Object nu1;
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_conversation_cut", 0);
            long j = sharedPreferences.getLong("pending_exit_at", 0L);
            if (j <= 0) {
                nu1 = null;
            } else {
                long j2 = sharedPreferences.getLong("pending_until", 0L);
                String string = sharedPreferences.getString("pending_kind", "");
                nu1 = new YG0(j, j2, string == null ? "" : string);
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (YG0) (nu1 instanceof NU1 ? null : nu1);
    }

    public static String L(String str) {
        if (str.equals("com.google.android.gms")) {
            return "gms";
        }
        return str.equals("com.samsung.android.app.sharelive") ? "samsung" : "other";
    }

    public static boolean M(Context context, YG0 yg0) {
        Object nu1;
        NotificationManager notificationManager;
        try {
            Context applicationContext = context.getApplicationContext();
            boolean z = false;
            if (AbstractC2347Wo1.a(new C2555Yo1(applicationContext).a) && (notificationManager = (NotificationManager) applicationContext.getSystemService(NotificationManager.class)) != null) {
                notificationManager.createNotificationChannel(new NotificationChannel("maya_health", AbstractC8765wc3.h(applicationContext, R.string.system_channel_health, new Object[0]), 3));
                PendingIntent activity = PendingIntent.getActivity(applicationContext, 7371, new Intent(applicationContext, (Class<?>) MainActivity.class).putExtra("resume_cut", true).addFlags(335544320), 201326592);
                String strH = AbstractC8765wc3.h(applicationContext, R.string.system_kill_cut_text, new Object[0]);
                long jC = AbstractC9316yf3.c(yg0.b - System.currentTimeMillis(), 60000L);
                C0892Io1 c0892Io1 = new C0892Io1(applicationContext, "maya_health");
                c0892Io1.B.icon = android.R.drawable.ic_dialog_info;
                c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(applicationContext, R.string.system_kill_cut_title, new Object[0]));
                c0892Io1.f = C0892Io1.c(strH);
                C0684Go1 c0684Go1 = new C0684Go1();
                c0684Go1.P = C0892Io1.c(strH);
                c0892Io1.e(c0684Go1);
                c0892Io1.d(16, true);
                c0892Io1.d(8, true);
                c0892Io1.z = jC;
                c0892Io1.g = activity;
                notificationManager.notify(7371, c0892Io1.b());
                z = true;
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:190:0x0387  */
    /* JADX WARN: Code duplicated, block: B:191:0x038a  */
    /* JADX WARN: Code duplicated, block: B:198:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:199:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:227:0x03ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x03ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0391 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static AbstractC1336Mv2 N(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream, C3036bD c3036bD, C0016Ad1 c0016Ad1, C4956iO1 c4956iO1, C0317Da2 c0317Da2) throws Throwable {
        QJ qj;
        C7763ss2 c7763ss2;
        QJ qjA;
        AbstractC0493Es2 abstractC0493Es2;
        AbstractC0493Es2 abstractC0493Es3;
        int i;
        Object nu1;
        int unsignedShort;
        C3487cu2 c3487cu2;
        C5230jQ1 c5230jQ1;
        C5498kQ1 c5498kQ1;
        Object nu2;
        int i2;
        C7763ss2 c7763ss3 = C7763ss2.b;
        C0181Bs2 c0181Bs2 = C0181Bs2.b;
        C0077As2 c0077As2 = C0077As2.b;
        C6156ms2 c6156ms2 = C6156ms2.b;
        DataInputStream dataInputStream = new DataInputStream(bufferedInputStream);
        BufferedOutputStream bufferedOutputStream2 = bufferedOutputStream;
        DataOutputStream dataOutputStream = new DataOutputStream(bufferedOutputStream2);
        int i3 = 0;
        try {
            try {
                try {
                    try {
                        byte[] bArr = d0;
                        byte[] bArr2 = new byte[4];
                        dataInputStream.readFully(bArr2);
                        boolean zEquals = Arrays.equals(bArr2, bArr);
                        C5620ks2 c5620ks2 = C5620ks2.b;
                        try {
                            if (!zEquals) {
                                return new C1232Lv2(c5620ks2, 0);
                            }
                            int unsignedByte = dataInputStream.readUnsignedByte();
                            byte[] bArr3 = new byte[16];
                            dataInputStream.readFully(bArr3);
                            int unsignedShort2 = dataInputStream.readUnsignedShort();
                            long j = dataInputStream.readLong();
                            int i4 = 2;
                            if (unsignedByte != 1) {
                                return y(dataOutputStream, 2);
                            }
                            try {
                                C4282fs2 c4282fs2 = (C4282fs2) c3036bD.c;
                                c4282fs2.getClass();
                                if (!MessageDigest.isEqual(c4282fs2.d, bArr3)) {
                                    return y(dataOutputStream, 1);
                                }
                                if (unsignedShort2 == c3036bD.a) {
                                    C7763ss2 c7763ss4 = c7763ss3;
                                    try {
                                        if (j != c3036bD.b) {
                                            c7763ss2 = c7763ss4;
                                        } else {
                                            dataOutputStream.writeByte(72);
                                            dataOutputStream.writeByte(0);
                                            dataOutputStream.flush();
                                            byte[] bArr4 = new byte[65536];
                                            int i5 = 0;
                                            long j2 = 0;
                                            while (true) {
                                                try {
                                                    try {
                                                        int unsignedByte2 = dataInputStream.readUnsignedByte();
                                                        try {
                                                            if (unsignedByte2 == 69) {
                                                                if (i5 == unsignedShort2 && j2 == j) {
                                                                    dataOutputStream.writeByte(68);
                                                                    dataOutputStream.writeShort(i5);
                                                                    dataOutputStream.writeByte(0);
                                                                    dataOutputStream.flush();
                                                                    return new C1129Kv2(i5, j2);
                                                                }
                                                                try {
                                                                    dataOutputStream.writeByte(68);
                                                                    dataOutputStream.writeShort(i5);
                                                                    dataOutputStream.writeByte(3);
                                                                    dataOutputStream.flush();
                                                                } catch (Throwable unused) {
                                                                }
                                                                return new C1232Lv2(c5620ks2, i5);
                                                            }
                                                            if (unsignedByte2 != 70) {
                                                                if (unsignedByte2 != 88) {
                                                                    return new C1232Lv2(c5620ks2, i5);
                                                                }
                                                                try {
                                                                    nu1 = Integer.valueOf(dataInputStream.readUnsignedByte());
                                                                } catch (Throwable th) {
                                                                    nu1 = new NU1(th);
                                                                }
                                                                Object objValueOf = Integer.valueOf(i3);
                                                                if (nu1 instanceof NU1) {
                                                                    nu1 = objValueOf;
                                                                }
                                                                return new C1232Lv2(((Number) nu1).intValue() == i4 ? C6692os2.b : c6156ms2, i5);
                                                            }
                                                            if (i5 < unsignedShort2 && (unsignedShort = dataInputStream.readUnsignedShort()) <= 1024) {
                                                                byte[] bArr5 = new byte[unsignedShort];
                                                                dataInputStream.readFully(bArr5);
                                                                int unsignedByte3 = dataInputStream.readUnsignedByte();
                                                                if (unsignedByte3 > 127) {
                                                                    return d(dataOutputStream, i5, 3, c5620ks2, i5);
                                                                }
                                                                byte[] bArr6 = new byte[unsignedByte3];
                                                                dataInputStream.readFully(bArr6);
                                                                c7763ss2 = c7763ss4;
                                                                try {
                                                                    long j3 = dataInputStream.readLong();
                                                                    if (j3 < 0 || j3 > j - j2) {
                                                                        return d(dataOutputStream, i5, 3, c5620ks2, i5);
                                                                    }
                                                                    LQ1 lq1 = AbstractC0817Hv2.a;
                                                                    int i6 = unsignedShort2;
                                                                    try {
                                                                        qjA = c0016Ad1.a(j3, AbstractC0817Hv2.c(new String(bArr5, SD.a)), AbstractC0817Hv2.e(new String(bArr6, SD.b)));
                                                                        try {
                                                                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                                                            while (true) {
                                                                                c3487cu2 = (C3487cu2) c0317Da2.S;
                                                                                c5230jQ1 = (C5230jQ1) c0317Da2.R;
                                                                                c6156ms2 = c6156ms2;
                                                                                c5498kQ1 = (C5498kQ1) c0317Da2.Q;
                                                                                if (j3 > 0) {
                                                                                    try {
                                                                                        if (((Boolean) c4956iO1.a()).booleanValue()) {
                                                                                            throw new C1025Jv2();
                                                                                        }
                                                                                        c0181Bs2 = c0181Bs2;
                                                                                        c0077As2 = c0077As2;
                                                                                        bArr4 = bArr4;
                                                                                        int i7 = dataInputStream.read(bArr4, 0, (int) Math.min(j3, 65536));
                                                                                        if (i7 < 0) {
                                                                                            throw new EOFException();
                                                                                        }
                                                                                        if (i7 != 0) {
                                                                                            messageDigest.update(bArr4, 0, i7);
                                                                                            try {
                                                                                                qjA.e(i7, bArr4);
                                                                                                long j4 = i7;
                                                                                                long j5 = j3 - j4;
                                                                                                j2 += j4;
                                                                                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                                                                                if (jElapsedRealtime - c5498kQ1.O >= 150 || i5 != c5230jQ1.O || j2 == j) {
                                                                                                    c5498kQ1.O = jElapsedRealtime;
                                                                                                    c5230jQ1.O = i5;
                                                                                                    i2 = i6;
                                                                                                    c3487cu2.d(new C5628ku2(i5, i2, i5, j2, j));
                                                                                                } else {
                                                                                                    i2 = i6;
                                                                                                }
                                                                                                i6 = i2;
                                                                                                j3 = j5;
                                                                                            } catch (C1544Ov2 unused2) {
                                                                                                qjA.a();
                                                                                                return d(dataOutputStream, i5, 2, c0181Bs2, i5);
                                                                                            } catch (Exception unused3) {
                                                                                                qjA.a();
                                                                                                return d(dataOutputStream, i5, 4, c0077As2, i5);
                                                                                            }
                                                                                        }
                                                                                    } catch (C1025Jv2 unused4) {
                                                                                        i3 = i5;
                                                                                        C1232Lv2 c1232Lv2 = new C1232Lv2(c6156ms2, i3);
                                                                                        if (qjA != null) {
                                                                                            try {
                                                                                                qjA.a();
                                                                                            } catch (Throwable unused5) {
                                                                                            }
                                                                                        }
                                                                                        return c1232Lv2;
                                                                                    } catch (IOException unused6) {
                                                                                        i3 = i5;
                                                                                        if (((Boolean) c4956iO1.a()).booleanValue()) {
                                                                                            abstractC0493Es3 = c6156ms2;
                                                                                        } else {
                                                                                            abstractC0493Es3 = c7763ss2;
                                                                                        }
                                                                                        C1232Lv2 c1232Lv3 = new C1232Lv2(abstractC0493Es3, i3);
                                                                                        if (qjA != null) {
                                                                                            try {
                                                                                                qjA.a();
                                                                                            } catch (Throwable unused7) {
                                                                                            }
                                                                                        }
                                                                                        return c1232Lv3;
                                                                                    } catch (RuntimeException unused8) {
                                                                                        i3 = i5;
                                                                                        if (((Boolean) c4956iO1.a()).booleanValue()) {
                                                                                            abstractC0493Es2 = c6156ms2;
                                                                                        } else {
                                                                                            abstractC0493Es2 = c7763ss2;
                                                                                        }
                                                                                        C1232Lv2 c1232Lv4 = new C1232Lv2(abstractC0493Es2, i3);
                                                                                        if (qjA != null) {
                                                                                            try {
                                                                                                qjA.a();
                                                                                            } catch (Throwable unused9) {
                                                                                            }
                                                                                        }
                                                                                        return c1232Lv4;
                                                                                    }
                                                                                }
                                                                            }
                                                                            C0181Bs2 c0181Bs3 = c0181Bs2;
                                                                            C0077As2 c0077As3 = c0077As2;
                                                                            int i8 = i6;
                                                                            byte[] bArr7 = bArr4;
                                                                            byte[] bArr8 = new byte[32];
                                                                            dataInputStream.readFully(bArr8);
                                                                            if (!MessageDigest.isEqual(messageDigest.digest(), bArr8)) {
                                                                                qjA.a();
                                                                                return d(dataOutputStream, i5, 1, C0285Cs2.b, i5);
                                                                            }
                                                                            try {
                                                                                nu2 = Boolean.valueOf(qjA.d());
                                                                            } catch (Throwable th2) {
                                                                                nu2 = new NU1(th2);
                                                                            }
                                                                            Object obj = Boolean.FALSE;
                                                                            if (nu2 instanceof NU1) {
                                                                                nu2 = obj;
                                                                            }
                                                                            if (!((Boolean) nu2).booleanValue()) {
                                                                                qjA.a();
                                                                                return d(dataOutputStream, i5, 4, c0077As3, i5);
                                                                            }
                                                                            int i9 = i5 + 1;
                                                                            try {
                                                                                dataOutputStream.writeByte(65);
                                                                                dataOutputStream.writeShort(i5);
                                                                                dataOutputStream.writeByte(0);
                                                                                dataOutputStream.flush();
                                                                                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                                                                long j6 = j2;
                                                                                if (jElapsedRealtime2 - c5498kQ1.O >= 150 || i9 != c5230jQ1.O || j6 == j) {
                                                                                    c5498kQ1.O = jElapsedRealtime2;
                                                                                    c5230jQ1.O = i9;
                                                                                    c3487cu2.d(new C5628ku2(i5, i8, i9, j6, j));
                                                                                }
                                                                                i5 = i9;
                                                                                unsignedShort2 = i8;
                                                                                bArr4 = bArr7;
                                                                                c6156ms2 = c6156ms2;
                                                                                j2 = j6;
                                                                                i4 = 2;
                                                                                i3 = 0;
                                                                                c0077As2 = c0077As3;
                                                                                c0181Bs2 = c0181Bs3;
                                                                                c7763ss4 = c7763ss2;
                                                                            } catch (C1025Jv2 unused10) {
                                                                                i3 = i9;
                                                                            } catch (IOException unused11) {
                                                                                i3 = i9;
                                                                            } catch (RuntimeException unused12) {
                                                                                i3 = i9;
                                                                                qjA = null;
                                                                                if (((Boolean) c4956iO1.a()).booleanValue()) {
                                                                                    abstractC0493Es2 = c6156ms2;
                                                                                } else {
                                                                                    abstractC0493Es2 = c7763ss2;
                                                                                }
                                                                                C1232Lv2 c1232Lv5 = new C1232Lv2(abstractC0493Es2, i3);
                                                                                if (qjA != null) {
                                                                                    qjA.a();
                                                                                }
                                                                                return c1232Lv5;
                                                                            }
                                                                        } catch (C1025Jv2 unused13) {
                                                                            c6156ms2 = c6156ms2;
                                                                        } catch (IOException unused14) {
                                                                            c6156ms2 = c6156ms2;
                                                                        } catch (RuntimeException unused15) {
                                                                            c6156ms2 = c6156ms2;
                                                                        }
                                                                    } catch (C1544Ov2 unused16) {
                                                                        return d(dataOutputStream, i5, 2, c0181Bs2, i5);
                                                                    } catch (Exception unused17) {
                                                                        return d(dataOutputStream, i5, 4, c0077As2, i5);
                                                                    }
                                                                } catch (IOException unused18) {
                                                                    c6156ms2 = c6156ms2;
                                                                    i3 = i5;
                                                                } catch (RuntimeException unused19) {
                                                                    c6156ms2 = c6156ms2;
                                                                    i3 = i5;
                                                                    qjA = null;
                                                                    if (((Boolean) c4956iO1.a()).booleanValue()) {
                                                                        abstractC0493Es2 = c6156ms2;
                                                                    } else {
                                                                        abstractC0493Es2 = c7763ss2;
                                                                    }
                                                                    C1232Lv2 c1232Lv6 = new C1232Lv2(abstractC0493Es2, i3);
                                                                    if (qjA != null) {
                                                                        qjA.a();
                                                                    }
                                                                    return c1232Lv6;
                                                                }
                                                            }
                                                            return d(dataOutputStream, i5, 3, c5620ks2, i5);
                                                        } catch (C1025Jv2 unused20) {
                                                            i3 = i5;
                                                        } catch (IOException unused21) {
                                                        } catch (RuntimeException unused22) {
                                                        }
                                                    } catch (IOException unused23) {
                                                        c6156ms2 = c6156ms2;
                                                        c7763ss2 = c7763ss4;
                                                    } catch (RuntimeException unused24) {
                                                        c6156ms2 = c6156ms2;
                                                        c7763ss2 = c7763ss4;
                                                    }
                                                } catch (C1025Jv2 unused25) {
                                                    c6156ms2 = c6156ms2;
                                                }
                                            }
                                        }
                                    } catch (IOException unused26) {
                                        c6156ms2 = c6156ms2;
                                        c7763ss2 = c7763ss4;
                                    } catch (RuntimeException unused27) {
                                        c6156ms2 = c6156ms2;
                                        c7763ss2 = c7763ss4;
                                    }
                                    qjA = null;
                                    if (((Boolean) c4956iO1.a()).booleanValue()) {
                                        abstractC0493Es3 = c6156ms2;
                                    } else {
                                        abstractC0493Es3 = c7763ss2;
                                    }
                                    C1232Lv2 c1232Lv7 = new C1232Lv2(abstractC0493Es3, i3);
                                    if (qjA != null) {
                                        qjA.a();
                                    }
                                    return c1232Lv7;
                                }
                                c7763ss2 = c7763ss3;
                                try {
                                    return y(dataOutputStream, 3);
                                } catch (C1025Jv2 unused28) {
                                    i3 = i3;
                                    qjA = null;
                                    C1232Lv2 c1232Lv8 = new C1232Lv2(c6156ms2, i3);
                                    if (qjA != null) {
                                        qjA.a();
                                    }
                                    return c1232Lv8;
                                } catch (IOException unused29) {
                                    i3 = i3;
                                    qjA = null;
                                    if (((Boolean) c4956iO1.a()).booleanValue()) {
                                        abstractC0493Es3 = c6156ms2;
                                    } else {
                                        abstractC0493Es3 = c7763ss2;
                                    }
                                    C1232Lv2 c1232Lv9 = new C1232Lv2(abstractC0493Es3, i3);
                                    if (qjA != null) {
                                        qjA.a();
                                    }
                                    return c1232Lv9;
                                } catch (RuntimeException unused30) {
                                    i3 = i;
                                    qjA = null;
                                    if (((Boolean) c4956iO1.a()).booleanValue()) {
                                        abstractC0493Es2 = c6156ms2;
                                    } else {
                                        abstractC0493Es2 = c7763ss2;
                                    }
                                    C1232Lv2 c1232Lv10 = new C1232Lv2(abstractC0493Es2, i3);
                                    if (qjA != null) {
                                        qjA.a();
                                    }
                                    return c1232Lv10;
                                }
                            } catch (C1025Jv2 unused31) {
                                c6156ms2 = c6156ms2;
                                i3 = 0;
                            } catch (IOException unused32) {
                                c7763ss2 = c7763ss3;
                                c6156ms2 = c6156ms2;
                                i3 = 0;
                            } catch (RuntimeException unused33) {
                                c7763ss2 = c7763ss3;
                                c6156ms2 = c6156ms2;
                                i = 0;
                            }
                        } catch (C1025Jv2 unused34) {
                            c6156ms2 = c6156ms2;
                        } catch (IOException unused35) {
                            c7763ss2 = c7763ss3;
                            c6156ms2 = c6156ms2;
                        } catch (RuntimeException unused36) {
                            c7763ss2 = c7763ss3;
                            c6156ms2 = c6156ms2;
                        }
                    } catch (IOException unused37) {
                        c7763ss2 = c7763ss3;
                        c6156ms2 = c6156ms2;
                    } catch (RuntimeException unused38) {
                        c7763ss2 = c7763ss3;
                        c6156ms2 = c6156ms2;
                    }
                } catch (C1025Jv2 unused39) {
                    c6156ms2 = c6156ms2;
                }
            } catch (Throwable th3) {
                th = th3;
                qj = 0;
                if (qj != 0) {
                    try {
                        qj.a();
                    } catch (Throwable unused40) {
                    }
                }
                throw th;
            }
            qjA = null;
            C1232Lv2 c1232Lv11 = new C1232Lv2(c6156ms2, i3);
            if (qjA != null) {
                qjA.a();
            }
            return c1232Lv11;
        } catch (Throwable th4) {
            th = th4;
            qj = bufferedOutputStream2;
        }
    }

    public static ZG0 Q(Context context) {
        Object nu1;
        String str = "";
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_conversation_cut", 0);
            long j = sharedPreferences.getLong("turn_at", 0L);
            boolean z = sharedPreferences.getBoolean("live", false);
            String string = sharedPreferences.getString("engine", "");
            if (string != null) {
                str = string;
            }
            nu1 = new ZG0(j, z, str, sharedPreferences.getBoolean("licensed", false), sharedPreferences.getBoolean("minor_locked", false), sharedPreferences.getInt("auto_resumes", 0), sharedPreferences.getLong("handled_exit_at", 0L));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object zg0 = new ZG0(0L, false, "", false, false, 0, 0L);
        if (nu1 instanceof NU1) {
            nu1 = zg0;
        }
        return (ZG0) nu1;
    }

    public static S53 R(S53 s53, boolean z) {
        if (!z || !(s53 instanceof A40)) {
            return s53;
        }
        A40 a40 = (A40) s53;
        return new A40(a40.d, a40.e, a40.f, AbstractC8011tn2.r(a40.c, "\n", "\r\n", false));
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11051. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static defpackage.AbstractC1336Mv2 S(java.io.BufferedInputStream r35, java.io.BufferedOutputStream r36, byte[] r37, java.util.ArrayList r38, defpackage.C4956iO1 r39, defpackage.C0317Da2 r40) {
        /*
            Method dump skipped, instruction units count: 1105
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Ki3.S(java.io.BufferedInputStream, java.io.BufferedOutputStream, byte[], java.util.ArrayList, iO1, Da2):Mv2");
    }

    public static Intent T(Context context, List list, String str) {
        boolean z = list.size() > 1;
        Intent type = new Intent(z ? "android.intent.action.SEND_MULTIPLE" : "android.intent.action.SEND").setType(str);
        if (z) {
            type.putParcelableArrayListExtra("android.intent.extra.STREAM", new ArrayList<>(list));
        } else {
            type.putExtra("android.intent.extra.STREAM", (Parcelable) AbstractC6552oM.I(list));
        }
        ClipData clipDataNewUri = ClipData.newUri(context.getContentResolver(), "files", (Uri) AbstractC6552oM.I(list));
        Iterator it = AbstractC6552oM.D(list, 1).iterator();
        while (it.hasNext()) {
            clipDataNewUri.addItem(new ClipData.Item((Uri) it.next()));
        }
        type.setClipData(clipDataNewUri);
        type.addFlags(268435457);
        return type;
    }

    public static String U(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public static void W(String str, String str2, YG0 yg0) {
        File file = AbstractC3806e6.a;
        long jC = AbstractC9316yf3.c(System.currentTimeMillis() - yg0.a, 0L);
        StringBuilder sbN = AbstractC0094Ax.n("KILL resume how=", str, " why=", str2, " after_ms=");
        sbN.append(jC);
        sbN.append(" kill=");
        AbstractC0094Ax.y(sbN, yg0.c);
    }

    public static String X(String str) {
        int i;
        if (!AbstractC5868ln2.y(str, '\\')) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i2 = 0;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\\' && (i = i2 + 1) < str.length()) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 == 'n') {
                    sb.append('\n');
                } else if (cCharAt2 == 't') {
                    sb.append('\t');
                } else if (cCharAt2 != 'r') {
                    if (cCharAt2 == '\"') {
                        sb.append('\"');
                    } else if (cCharAt2 == '\\') {
                        sb.append('\\');
                    }
                }
                i2 += 2;
            }
            sb.append(cCharAt);
            i2++;
        }
        return sb.toString();
    }

    public static final EnumC4511gj Z(long j, long j2) {
        Set set = AbstractC4779hj.a;
        long j3 = j - 500;
        ArrayList arrayListA = C4272fq0.a.a(j3);
        EnumC4511gj enumC4511gj = EnumC4511gj.R;
        if (j <= 0 || j2 < j) {
            return enumC4511gj;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListA) {
            C4004eq0 c4004eq0 = (C4004eq0) obj;
            if (Math.min(c4004eq0.b, j2) - Math.max(c4004eq0.a, j) >= 300) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((C4004eq0) it.next()).c == 1) {
                    return EnumC4511gj.O;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            C4004eq0 c4004eq1 = (C4004eq0) obj2;
            if (c4004eq1.a >= j3) {
                if (c4004eq1.b <= j2 + 500) {
                    arrayList2.add(obj2);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return enumC4511gj;
        }
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (((C4004eq0) it2.next()).c == 4) {
                    return enumC4511gj;
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (((C4004eq0) it3.next()).c != 3) {
                    return EnumC4511gj.P;
                }
            }
        }
        return EnumC4511gj.Q;
    }

    public static final long a(int i, int i2, int i3) {
        if (i2 >= 8388608) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return (((long) i2) << 20) | (((long) i) << 43) | ((long) i3);
    }

    public static synchronized void a0() {
        if (P == null) {
            P = new Ki3(0, (byte) 0);
        }
    }

    public static C1232Lv2 d(DataOutputStream dataOutputStream, int i, int i2, AbstractC0493Es2 abstractC0493Es2, int i3) {
        try {
            dataOutputStream.writeByte(65);
            dataOutputStream.writeShort(i);
            dataOutputStream.writeByte(i2);
            dataOutputStream.flush();
        } catch (Throwable unused) {
        }
        return new C1232Lv2(abstractC0493Es2, i3);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0277  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.List] */
    public static S53 f(String str, String str2, String str3, boolean z) {
        S53 a40;
        boolean z2;
        ArrayList arrayList;
        S53 a41;
        boolean z3;
        Object obj;
        List list;
        ArrayList arrayList2;
        List list2;
        int length = str2.length();
        B40 b40 = B40.c;
        if (length == 0) {
            return b40;
        }
        int i = 0;
        boolean zX = AbstractC5868ln2.x(str, "\r\n", false);
        String strR = AbstractC8011tn2.r(str, "\r\n", "\n", false);
        String strR2 = AbstractC8011tn2.r(str2, "\r\n", "\n", false);
        String strR3 = AbstractC8011tn2.r(str3, "\r\n", "\n", false);
        if (strR2.equals(strR3)) {
            return C40.c;
        }
        ?? I = I(strR, strR2);
        if (I.isEmpty()) {
            a40 = null;
        } else if (I.size() <= 1 || z) {
            if (!z) {
                I = Collections.singletonList(AbstractC6552oM.I(I));
            }
            StringBuilder sb = new StringBuilder(strR.length());
            Iterator it = I.iterator();
            int length2 = 0;
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                sb.append((CharSequence) strR, length2, iIntValue);
                sb.append(strR3);
                length2 = strR2.length() + iIntValue;
            }
            sb.append((CharSequence) strR, length2, strR.length());
            a40 = new A40(I.size(), F(((Number) AbstractC6552oM.I(I)).intValue(), strR), 1, sb.toString());
        } else {
            a40 = new C9422z40(I.size());
        }
        if (a40 != null) {
            return R(a40, zX);
        }
        List listE0 = AbstractC5868ln2.e0(strR, new String[]{"\n"});
        List listE1 = AbstractC5868ln2.e0(strR2, new String[]{"\n"});
        if (listE1.size() > listE0.size()) {
            a41 = null;
        } else {
            ArrayList arrayList3 = new ArrayList(2);
            int size = listE0.size() - listE1.size();
            int i2 = 0;
            while (i2 <= size) {
                int size2 = listE1.size();
                int i3 = i;
                while (true) {
                    if (i3 >= size2) {
                        arrayList3.add(Integer.valueOf(i2));
                        break;
                    }
                    if (!AbstractC2894ag3.b(AbstractC5868ln2.u0((String) listE0.get(i2 + i3)).toString(), AbstractC5868ln2.u0((String) listE1.get(i3)).toString())) {
                        break;
                    }
                    i3++;
                }
                i2++;
                i = 0;
            }
            if (arrayList3.isEmpty()) {
                ArrayList arrayList4 = new ArrayList(2);
                int size3 = listE0.size() - listE1.size();
                for (int i4 = 0; i4 <= size3; i4++) {
                    int size4 = listE1.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size4) {
                            arrayList4.add(Integer.valueOf(i4));
                            break;
                        }
                        if (!AbstractC2894ag3.b(AbstractC5868ln2.s0((String) listE0.get(i4 + i5)).toString(), AbstractC5868ln2.s0((String) listE1.get(i5)).toString())) {
                            break;
                        }
                        i5++;
                    }
                }
                z2 = true;
                arrayList = arrayList4;
            } else {
                z2 = false;
                arrayList = arrayList3;
            }
            if (arrayList.isEmpty()) {
                a41 = null;
            } else if (arrayList.size() <= 1 || z) {
                List listE2 = AbstractC5868ln2.e0(strR3, new String[]{"\n"});
                ArrayList arrayList5 = new ArrayList(listE2.size() + listE0.size());
                List listSingletonList = arrayList;
                if (!z) {
                    listSingletonList = Collections.singletonList(AbstractC6552oM.I(arrayList));
                }
                int size5 = 0;
                List<String> list3 = listE2;
                while (size5 < listE0.size()) {
                    if (listSingletonList.contains(Integer.valueOf(size5))) {
                        if (z2) {
                            String strZ = z((String) listE0.get(size5));
                            String strZ2 = z((String) listE1.get(0));
                            if (strZ.equals(strZ2)) {
                                z3 = z2;
                                List list4 = list3;
                                list = list4;
                                obj = list4;
                            } else {
                                if (AbstractC8011tn2.u(strZ, strZ2, false)) {
                                    String strSubstring = strZ.substring(strZ2.length());
                                    arrayList2 = new ArrayList(AbstractC7088qM.r(list3, 10));
                                    for (String strJ : list3) {
                                        if (!AbstractC8011tn2.o(strJ)) {
                                            strJ = AbstractC3708dj.j(strSubstring, strJ);
                                        }
                                        arrayList2.add(strJ);
                                    }
                                } else if (AbstractC8011tn2.u(strZ2, strZ, false)) {
                                    int length3 = strZ2.length() - strZ.length();
                                    arrayList2 = new ArrayList(AbstractC7088qM.r(list3, 10));
                                    list3 = list3;
                                    for (String strSubstring2 : list3) {
                                        if (AbstractC8011tn2.o(strSubstring2)) {
                                            list2 = list3;
                                        } else {
                                            int i6 = 0;
                                            List list5 = list3;
                                            while (true) {
                                                list2 = list5;
                                                if (i6 >= length3 || i6 >= strSubstring2.length() || !Qg3.j(strSubstring2.charAt(i6))) {
                                                    break;
                                                }
                                                i6++;
                                                list5 = list2;
                                            }
                                            strSubstring2 = strSubstring2.substring(i6);
                                        }
                                        arrayList2.add(strSubstring2);
                                        z2 = z2;
                                        list3 = list2;
                                    }
                                } else {
                                    z3 = z2;
                                    List list6 = list3;
                                    obj = list6;
                                    list = list6;
                                }
                                z3 = z2;
                                list = list3;
                                obj = arrayList2;
                            }
                        } else {
                            z3 = z2;
                            List list7 = list3;
                            obj = list7;
                            list = list7;
                        }
                        arrayList5.addAll(obj);
                        size5 += listE1.size();
                        z2 = z3;
                        list3 = list;
                    } else {
                        arrayList5.add(listE0.get(size5));
                        size5++;
                        z2 = z2;
                    }
                    list3 = list3;
                }
                a41 = new A40(listSingletonList.size(), ((Number) AbstractC6552oM.I(listSingletonList)).intValue() + 1, 2, AbstractC6552oM.Q(arrayList5, "\n", null, null, null, 62));
            } else {
                a41 = new C9422z40(arrayList.size());
            }
        }
        if (a41 != null) {
            return R(a41, zX);
        }
        if (!AbstractC5868ln2.y(strR2, '\n') && AbstractC5868ln2.x(strR2, "\\n", false)) {
            String strX = X(strR2);
            String strX2 = X(strR3);
            ArrayList arrayListI = I(strR, strX);
            if (!strX.equals(strR2) && arrayListI.size() == 1) {
                int iIntValue2 = ((Number) AbstractC6552oM.I(arrayListI)).intValue();
                return R(new A40(1, F(iIntValue2, strR), 3, NK.g(strR.substring(0, iIntValue2), strX2, strR.substring(strX.length() + iIntValue2))), zX);
            }
        }
        return b40;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x046d  */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x04e1, code lost:
    
        if (r1 == null) goto L185;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.HA i(defpackage.C8387vC r50, int r51, defpackage.EnumC4366gB r52, defpackage.XW2 r53, boolean r54, int r55) {
        /*
            Method dump skipped, instruction units count: 1345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Ki3.i(vC, int, gB, XW2, boolean, int):HA");
    }

    public static String o(List list) {
        ArrayList<String> arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (true) {
            String str = "*/*";
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (str2 != null) {
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                if (!AbstractC5868ln2.y(lowerCase, '/')) {
                    lowerCase = null;
                }
                if (lowerCase != null) {
                    str = lowerCase;
                }
            }
            arrayList.add(str);
        }
        if (arrayList.isEmpty()) {
            return "*/*";
        }
        if (AbstractC6552oM.C(arrayList).size() == 1) {
            return (String) AbstractC6552oM.I(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        for (String str3 : arrayList) {
            arrayList2.add(AbstractC5868ln2.l0(str3, '/', str3));
        }
        List listC = AbstractC6552oM.C(arrayList2);
        if (listC.size() != 1 || AbstractC2894ag3.b(AbstractC6552oM.I(listC), "*")) {
            return "*/*";
        }
        return AbstractC6552oM.I(listC) + "/*";
    }

    public static C1565Pb q(float[] fArr) {
        return new C1565Pb(new DashPathEffect(fArr, 0.0f));
    }

    public static C1232Lv2 r(DataInputStream dataInputStream, int i, int i2) throws IOException {
        int unsignedByte = dataInputStream.readUnsignedByte();
        AbstractC0493Es2 abstractC0493Es2 = C5620ks2.b;
        if (unsignedByte != 65) {
            return new C1232Lv2(abstractC0493Es2, i2);
        }
        int unsignedShort = dataInputStream.readUnsignedShort();
        int unsignedByte2 = dataInputStream.readUnsignedByte();
        if (unsignedShort != i || unsignedByte2 == 0) {
            return new C1232Lv2(abstractC0493Es2, i2);
        }
        if (unsignedByte2 == 1) {
            abstractC0493Es2 = C0285Cs2.b;
        } else if (unsignedByte2 == 2) {
            abstractC0493Es2 = C0181Bs2.b;
        } else if (unsignedByte2 == 4) {
            abstractC0493Es2 = C0077As2.b;
        }
        return new C1232Lv2(abstractC0493Es2, i2);
    }

    public static int s(C8387vC c8387vC, int i) {
        int i2 = i == 0 ? 0 : 9;
        int i3 = i2 + 9;
        int i4 = 0;
        while (i2 < i3) {
            if (c8387vC.c[i2]) {
                long jMin = Long.MAX_VALUE;
                for (int i5 = 0; i5 < 4; i5++) {
                    long j = ((long) c8387vC.a[i2]) - AbstractC1743Qt1.a[i5];
                    long j2 = ((long) c8387vC.b[i2]) - AbstractC1743Qt1.b[i5];
                    long j3 = (j2 * j2) + (j * j);
                    long jNumberOfLeadingZeros = 0;
                    if (j3 > 0) {
                        jNumberOfLeadingZeros = 1 << ((65 - Long.numberOfLeadingZeros(j3)) / 2);
                        while (true) {
                            long j4 = ((j3 / jNumberOfLeadingZeros) + jNumberOfLeadingZeros) >> 1;
                            if (j4 >= jNumberOfLeadingZeros) {
                                break;
                            }
                            jNumberOfLeadingZeros = j4;
                        }
                    }
                    jMin = Math.min(jMin, jNumberOfLeadingZeros);
                }
                if (jMin < 819200) {
                    i4 += ((int) ((819200 - jMin) / 163840)) + 1;
                }
            }
            i2++;
        }
        return i4;
    }

    public static String u(Throwable th) {
        if (th instanceof SecurityException) {
            return "security";
        }
        return th instanceof ActivityNotFoundException ? "not_found" : "other";
    }

    public static Ki3 w() {
        Ki3 ki3;
        synchronized (Y) {
            try {
                if (Z == null) {
                    Z = new Ki3(3);
                }
                ki3 = Z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ki3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [NU1] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static List x(Context context, String str, boolean z) {
        ?? nu1;
        Object nu2;
        try {
            PackageManager packageManager = context.getPackageManager();
            Intent type = new Intent(z ? "android.intent.action.SEND_MULTIPLE" : "android.intent.action.SEND").setType(str);
            List<ResolveInfo> listQueryIntentActivities = Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(type, PackageManager.ResolveInfoFlags.of(65536L)) : packageManager.queryIntentActivities(type, 65536);
            nu1 = new ArrayList();
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                Object c7897tN1 = null;
                if (activityInfo != null && activityInfo.exported) {
                    try {
                        CharSequence charSequenceLoadLabel = resolveInfo.loadLabel(packageManager);
                        nu2 = charSequenceLoadLabel != null ? charSequenceLoadLabel.toString() : null;
                    } catch (Throwable th) {
                        nu2 = new NU1(th);
                    }
                    if (!(nu2 instanceof NU1)) {
                        c7897tN1 = nu2;
                    }
                    String str2 = (String) c7897tN1;
                    if (str2 == null) {
                        str2 = "";
                    }
                    c7897tN1 = new C7897tN1(activityInfo.packageName, activityInfo.name, str2);
                }
                if (c7897tN1 != null) {
                    nu1.add(c7897tN1);
                }
            }
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        Q50 q50 = Q50.O;
        boolean z2 = nu1 instanceof NU1;
        ?? r6 = nu1;
        if (z2) {
            r6 = q50;
        }
        return (List) r6;
    }

    public static C1232Lv2 y(DataOutputStream dataOutputStream, int i) {
        try {
            dataOutputStream.writeByte(72);
            dataOutputStream.writeByte(i);
            dataOutputStream.flush();
        } catch (Throwable unused) {
        }
        return new C1232Lv2(C5620ks2.b, 0);
    }

    public static String z(String str) {
        int i = 0;
        while (i < str.length() && (str.charAt(i) == ' ' || str.charAt(i) == '\t')) {
            i++;
        }
        return str.substring(0, i);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0222  */
    /* JADX WARN: Code duplicated, block: B:113:0x023f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0243  */
    /* JADX WARN: Code duplicated, block: B:118:0x0248  */
    /* JADX WARN: Code duplicated, block: B:119:0x024b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0251 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:143:0x029a  */
    /* JADX WARN: Code duplicated, block: B:145:0x029e  */
    /* JADX WARN: Code duplicated, block: B:146:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:150:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:158:0x022a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0277 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0289 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x015a  */
    /* JADX WARN: Code duplicated, block: B:61:0x015e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0166  */
    /* JADX WARN: Code duplicated, block: B:64:0x016a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0176  */
    /* JADX WARN: Code duplicated, block: B:67:0x017a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0184  */
    /* JADX WARN: Code duplicated, block: B:70:0x018c  */
    /* JADX WARN: Code duplicated, block: B:73:0x019a  */
    /* JADX WARN: Code duplicated, block: B:74:0x019d  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:86:0x01be  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:91:0x01df  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:95:0x01eb  */
    public Object E(Context context, List list, List list2, InterfaceC4174fU interfaceC4174fU) {
        C7361rN1 c7361rN1;
        Object objH;
        Ki3 ki3;
        String str;
        List list3;
        Context context2;
        boolean z;
        CharSequence charSequence;
        String str2;
        String str3;
        Ki3 ki4;
        Context context3;
        String str4;
        String str5;
        Ki3 ki5;
        List list4;
        C7897tN1 c7897tN1;
        List list5;
        Ki3 ki6;
        Object objF;
        Object obj;
        MayaAccessibilityService mayaAccessibilityService;
        boolean z2;
        Object nu1;
        Object obj2;
        int i;
        boolean z3;
        Intent intentAddFlags;
        Object nu2;
        boolean z4;
        String str6;
        Object nu3;
        Object c6022mN1;
        String str7;
        if (interfaceC4174fU instanceof C7361rN1) {
            c7361rN1 = (C7361rN1) interfaceC4174fU;
            int i2 = c7361rN1.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7361rN1.Y = i2 - Integer.MIN_VALUE;
            } else {
                c7361rN1 = new C7361rN1(this, interfaceC4174fU);
            }
        } else {
            c7361rN1 = new C7361rN1(this, interfaceC4174fU);
        }
        C7361rN1 c7361rN2 = c7361rN1;
        Object obj3 = c7361rN2.W;
        XU xu = XU.O;
        int i3 = c7361rN2.Y;
        C5486kN1 c5486kN1 = C5486kN1.a;
        C5754lN1 c5754lN1 = C5754lN1.a;
        try {
            if (i3 == 0) {
                Gg3.i(obj3);
                if (list.isEmpty()) {
                    return new C6022mN1("no files");
                }
                String strO = o(list2);
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C7629sN1 c7629sN1 = new C7629sN1(context, list, strO, null);
                c7361rN2.R = this;
                c7361rN2.S = context;
                c7361rN2.T = list;
                c7361rN2.U = strO;
                c7361rN2.Y = 1;
                objH = AbstractC5030if3.h(executorC8203uX, c7629sN1, c7361rN2);
                if (objH == xu) {
                    return xu;
                }
                ki3 = this;
                str = strO;
                list3 = list;
                context2 = context;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C7897tN1 c7897tN2 = c7361rN2.V;
                    str4 = c7361rN2.U;
                    list5 = c7361rN2.T;
                    context3 = c7361rN2.S;
                    ki6 = c7361rN2.R;
                    try {
                        Gg3.i(obj3);
                        objF = obj3;
                        z = true;
                        str2 = "chooser";
                        str3 = "failed";
                        c7897tN1 = c7897tN2;
                        charSequence = null;
                        try {
                            obj = (AbstractC9049xg) objF;
                        } catch (Exception e) {
                            e = e;
                            String str8 = c7897tN1.a;
                            ki6.getClass();
                            AbstractC9172y73.d("quickshare voice=direct_refused pkg=" + L(str8) + " " + u(e));
                            obj = charSequence;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        c7897tN1 = c7897tN2;
                        z = true;
                        charSequence = null;
                        str2 = "chooser";
                        str3 = "failed";
                        String str9 = c7897tN1.a;
                        ki6.getClass();
                        AbstractC9172y73.d("quickshare voice=direct_refused pkg=" + L(str9) + " " + u(e));
                        obj = charSequence;
                        if (obj != null) {
                            if (obj instanceof C7977tg) {
                                c6022mN1 = new C6558oN1(c7897tN1.c);
                            } else if (obj instanceof C8781wg) {
                                C8781wg c8781wg = (C8781wg) obj;
                                c6022mN1 = new C6826pN1(c8781wg.b, c8781wg.c);
                            } else if (obj instanceof C8513vg) {
                                c6022mN1 = new C6290nN1(((C8513vg) obj).a);
                            } else {
                                if (!obj.equals(C8245ug.a)) {
                                    throw new C6288nN();
                                }
                                c6022mN1 = new C6022mN1("no_launch");
                            }
                            ki6.getClass();
                            if (c6022mN1 instanceof C6558oN1) {
                                str7 = "shown";
                            } else if (c6022mN1 instanceof C6826pN1) {
                                str7 = "unseen";
                            } else if (c6022mN1 instanceof C6290nN1) {
                                str7 = "not_shown";
                            } else if (c6022mN1.equals(c5754lN1)) {
                                str7 = str2;
                            } else if (c6022mN1.equals(c5486kN1)) {
                                str7 = "blocked";
                            } else {
                                if (!(c6022mN1 instanceof C6022mN1)) {
                                    throw new C6288nN();
                                }
                                str7 = str3;
                            }
                            String strL = L(c7897tN1.a);
                            int size = list5.size();
                            StringBuilder sbN = AbstractC0094Ax.n("quickshare voice=", str7, " pkg=", strL, " files=");
                            sbN.append(size);
                            AbstractC9172y73.d(sbN.toString());
                            return c6022mN1;
                        }
                        list3 = list5;
                        ki4 = ki6;
                        C3775e c3775e = C3775e.a;
                        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
                        mayaAccessibilityService = MayaAccessibilityService.V;
                        C7324rE0 c7324rE0 = MainActivity.n0;
                        if (MainActivity.o0) {
                            z2 = z;
                        } else {
                            z2 = z;
                        }
                        if (Build.VERSION.SDK_INT >= 29) {
                            try {
                                nu1 = Boolean.valueOf(Settings.canDrawOverlays(context3));
                            } catch (Throwable th) {
                                nu1 = new NU1(th);
                            }
                            if (nu1 instanceof NU1) {
                                nu1 = charSequence;
                            }
                            obj2 = (Boolean) nu1;
                        } else {
                            obj2 = charSequence;
                        }
                        i = Build.VERSION.SDK_INT;
                        if (mayaAccessibilityService != null) {
                            z3 = z;
                        } else {
                            z3 = false;
                        }
                        ki4.getClass();
                        if (i < 29) {
                        }
                        intentAddFlags = Intent.createChooser(T(context3, list3, str4), charSequence).addFlags(268435457);
                        nu2 = UG2.a;
                        if (mayaAccessibilityService != null) {
                            try {
                                mayaAccessibilityService.startActivity(intentAddFlags);
                                nu3 = nu2;
                            } catch (Throwable th2) {
                                nu3 = new NU1(th2);
                            }
                            if (!(!(nu3 instanceof NU1))) {
                                try {
                                    context3.startActivity(intentAddFlags);
                                } catch (Throwable th3) {
                                    nu2 = new NU1(th3);
                                }
                                z4 = (nu2 instanceof NU1) ^ true ? z : false;
                            }
                        } else {
                            context3.startActivity(intentAddFlags);
                            if ((nu2 instanceof NU1) ^ true) {
                            }
                        }
                        if (z4) {
                            str6 = str2;
                        } else {
                            str6 = str3;
                        }
                        AbstractC9172y73.d("quickshare voice=" + str6 + " files=" + list3.size());
                        if (z4) {
                            return c5754lN1;
                        }
                        return new C6022mN1(str2);
                    }
                    if (obj != null) {
                        if (obj instanceof C7977tg) {
                            c6022mN1 = new C6558oN1(c7897tN1.c);
                        } else if (obj instanceof C8781wg) {
                            C8781wg c8781wg2 = (C8781wg) obj;
                            c6022mN1 = new C6826pN1(c8781wg2.b, c8781wg2.c);
                        } else if (obj instanceof C8513vg) {
                            c6022mN1 = new C6290nN1(((C8513vg) obj).a);
                        } else {
                            if (!obj.equals(C8245ug.a)) {
                                throw new C6288nN();
                            }
                            c6022mN1 = new C6022mN1("no_launch");
                        }
                        ki6.getClass();
                        if (c6022mN1 instanceof C6558oN1) {
                            str7 = "shown";
                        } else if (c6022mN1 instanceof C6826pN1) {
                            str7 = "unseen";
                        } else if (c6022mN1 instanceof C6290nN1) {
                            str7 = "not_shown";
                        } else if (c6022mN1.equals(c5754lN1)) {
                            str7 = str2;
                        } else if (c6022mN1.equals(c5486kN1)) {
                            str7 = "blocked";
                        } else {
                            if (!(c6022mN1 instanceof C6022mN1)) {
                                throw new C6288nN();
                            }
                            str7 = str3;
                        }
                        String strL2 = L(c7897tN1.a);
                        int size2 = list5.size();
                        StringBuilder sbN2 = AbstractC0094Ax.n("quickshare voice=", str7, " pkg=", strL2, " files=");
                        sbN2.append(size2);
                        AbstractC9172y73.d(sbN2.toString());
                        return c6022mN1;
                    }
                    list3 = list5;
                    ki4 = ki6;
                    C3775e c3775e2 = C3775e.a;
                    MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.V;
                    mayaAccessibilityService = MayaAccessibilityService.V;
                    C7324rE0 c7324rE1 = MainActivity.n0;
                    if (MainActivity.o0 || ((Boolean) TapSendActivity.p0.O.getValue()).booleanValue()) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        nu1 = Boolean.valueOf(Settings.canDrawOverlays(context3));
                        if (nu1 instanceof NU1) {
                            nu1 = charSequence;
                        }
                        obj2 = (Boolean) nu1;
                    } else {
                        obj2 = charSequence;
                    }
                    i = Build.VERSION.SDK_INT;
                    if (mayaAccessibilityService != null) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                    ki4.getClass();
                    if (i < 29 && !z3 && !z2 && !AbstractC2894ag3.b(obj2, Boolean.TRUE)) {
                        AbstractC9172y73.d("quickshare voice=blocked chooser=1");
                        return c5486kN1;
                    }
                    intentAddFlags = Intent.createChooser(T(context3, list3, str4), charSequence).addFlags(268435457);
                    nu2 = UG2.a;
                    if (mayaAccessibilityService != null) {
                        mayaAccessibilityService.startActivity(intentAddFlags);
                        nu3 = nu2;
                        if (!(!(nu3 instanceof NU1))) {
                            context3.startActivity(intentAddFlags);
                            if ((nu2 instanceof NU1) ^ true) {
                            }
                        }
                    } else {
                        context3.startActivity(intentAddFlags);
                        if ((nu2 instanceof NU1) ^ true) {
                        }
                    }
                    if (z4) {
                        str6 = str2;
                    } else {
                        str6 = str3;
                    }
                    AbstractC9172y73.d("quickshare voice=" + str6 + " files=" + list3.size());
                    if (z4) {
                        return c5754lN1;
                    }
                    return new C6022mN1(str2);
                }
                String str10 = c7361rN2.U;
                List list6 = c7361rN2.T;
                Context context4 = c7361rN2.S;
                Ki3 ki7 = c7361rN2.R;
                Gg3.i(obj3);
                ki3 = ki7;
                str = str10;
                list3 = list6;
                context2 = context4;
                objH = obj3;
            }
            C7897tN1 c7897tN3 = (C7897tN1) objH;
            if (c7897tN3 != null) {
                ki3.getClass();
                Intent component = T(context2, list3, str).setComponent(new ComponentName(c7897tN3.a, c7897tN3.b));
                try {
                    C0130Bg c0130Bg = C0130Bg.a;
                    String str11 = c7897tN3.a;
                    str3 = "failed";
                    ki5 = ki3;
                    try {
                        c7361rN2.R = ki5;
                        c7361rN2.S = context2;
                        c7361rN2.T = list3;
                        c7361rN2.U = str;
                        c7361rN2.V = c7897tN3;
                        list4 = list3;
                        try {
                            c7361rN2.Y = 2;
                            c7897tN1 = c7897tN3;
                            str5 = str;
                            Context context5 = context2;
                            z = true;
                            context2 = context2;
                            charSequence = null;
                            str2 = "chooser";
                            try {
                                objF = c0130Bg.f(context5, str11, component, "quickshare", c7361rN2);
                                if (objF == xu) {
                                    return xu;
                                }
                                list5 = list4;
                                context3 = context2;
                                ki6 = ki5;
                                str4 = str5;
                                obj = (AbstractC9049xg) objF;
                                if (obj != null) {
                                    if (obj instanceof C7977tg) {
                                        c6022mN1 = new C6558oN1(c7897tN1.c);
                                    } else if (obj instanceof C8781wg) {
                                        C8781wg c8781wg3 = (C8781wg) obj;
                                        c6022mN1 = new C6826pN1(c8781wg3.b, c8781wg3.c);
                                    } else if (obj instanceof C8513vg) {
                                        c6022mN1 = new C6290nN1(((C8513vg) obj).a);
                                    } else {
                                        if (!obj.equals(C8245ug.a)) {
                                            throw new C6288nN();
                                        }
                                        c6022mN1 = new C6022mN1("no_launch");
                                    }
                                    ki6.getClass();
                                    if (c6022mN1 instanceof C6558oN1) {
                                        str7 = "shown";
                                    } else if (c6022mN1 instanceof C6826pN1) {
                                        str7 = "unseen";
                                    } else if (c6022mN1 instanceof C6290nN1) {
                                        str7 = "not_shown";
                                    } else if (c6022mN1.equals(c5754lN1)) {
                                        str7 = str2;
                                    } else if (c6022mN1.equals(c5486kN1)) {
                                        str7 = "blocked";
                                    } else {
                                        if (!(c6022mN1 instanceof C6022mN1)) {
                                            throw new C6288nN();
                                        }
                                        str7 = str3;
                                    }
                                    String strL3 = L(c7897tN1.a);
                                    int size3 = list5.size();
                                    StringBuilder sbN3 = AbstractC0094Ax.n("quickshare voice=", str7, " pkg=", strL3, " files=");
                                    sbN3.append(size3);
                                    AbstractC9172y73.d(sbN3.toString());
                                    return c6022mN1;
                                }
                                list3 = list5;
                                ki4 = ki6;
                            } catch (Exception e3) {
                                e = e3;
                                list5 = list4;
                                context3 = context2;
                                ki6 = ki5;
                                str4 = str5;
                                String str12 = c7897tN1.a;
                                ki6.getClass();
                                AbstractC9172y73.d("quickshare voice=direct_refused pkg=" + L(str12) + " " + u(e));
                                obj = charSequence;
                                if (obj != null) {
                                    if (obj instanceof C7977tg) {
                                        c6022mN1 = new C6558oN1(c7897tN1.c);
                                    } else if (obj instanceof C8781wg) {
                                        C8781wg c8781wg4 = (C8781wg) obj;
                                        c6022mN1 = new C6826pN1(c8781wg4.b, c8781wg4.c);
                                    } else if (obj instanceof C8513vg) {
                                        c6022mN1 = new C6290nN1(((C8513vg) obj).a);
                                    } else {
                                        if (!obj.equals(C8245ug.a)) {
                                            throw new C6288nN();
                                        }
                                        c6022mN1 = new C6022mN1("no_launch");
                                    }
                                    ki6.getClass();
                                    if (c6022mN1 instanceof C6558oN1) {
                                        str7 = "shown";
                                    } else if (c6022mN1 instanceof C6826pN1) {
                                        str7 = "unseen";
                                    } else if (c6022mN1 instanceof C6290nN1) {
                                        str7 = "not_shown";
                                    } else if (c6022mN1.equals(c5754lN1)) {
                                        str7 = str2;
                                    } else if (c6022mN1.equals(c5486kN1)) {
                                        str7 = "blocked";
                                    } else {
                                        if (!(c6022mN1 instanceof C6022mN1)) {
                                            throw new C6288nN();
                                        }
                                        str7 = str3;
                                    }
                                    String strL4 = L(c7897tN1.a);
                                    int size4 = list5.size();
                                    StringBuilder sbN4 = AbstractC0094Ax.n("quickshare voice=", str7, " pkg=", strL4, " files=");
                                    sbN4.append(size4);
                                    AbstractC9172y73.d(sbN4.toString());
                                    return c6022mN1;
                                }
                                list3 = list5;
                                ki4 = ki6;
                                C3775e c3775e3 = C3775e.a;
                                MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.V;
                                mayaAccessibilityService = MayaAccessibilityService.V;
                                C7324rE0 c7324rE2 = MainActivity.n0;
                                if (MainActivity.o0) {
                                    z2 = z;
                                } else {
                                    z2 = z;
                                }
                                if (Build.VERSION.SDK_INT >= 29) {
                                    nu1 = Boolean.valueOf(Settings.canDrawOverlays(context3));
                                    if (nu1 instanceof NU1) {
                                        nu1 = charSequence;
                                    }
                                    obj2 = (Boolean) nu1;
                                } else {
                                    obj2 = charSequence;
                                }
                                i = Build.VERSION.SDK_INT;
                                if (mayaAccessibilityService != null) {
                                    z3 = z;
                                } else {
                                    z3 = false;
                                }
                                ki4.getClass();
                                if (i < 29) {
                                }
                                intentAddFlags = Intent.createChooser(T(context3, list3, str4), charSequence).addFlags(268435457);
                                nu2 = UG2.a;
                                if (mayaAccessibilityService != null) {
                                    mayaAccessibilityService.startActivity(intentAddFlags);
                                    nu3 = nu2;
                                    if (!(!(nu3 instanceof NU1))) {
                                        context3.startActivity(intentAddFlags);
                                        if ((nu2 instanceof NU1) ^ true) {
                                        }
                                    }
                                } else {
                                    context3.startActivity(intentAddFlags);
                                    if ((nu2 instanceof NU1) ^ true) {
                                    }
                                }
                                if (z4) {
                                    str6 = str2;
                                } else {
                                    str6 = str3;
                                }
                                AbstractC9172y73.d("quickshare voice=" + str6 + " files=" + list3.size());
                                if (z4) {
                                    return c5754lN1;
                                }
                                return new C6022mN1(str2);
                            }
                        } catch (Exception e4) {
                            e = e4;
                            c7897tN1 = c7897tN3;
                            str5 = str;
                            str2 = "chooser";
                            charSequence = null;
                            z = true;
                            list5 = list4;
                            context3 = context2;
                            ki6 = ki5;
                            str4 = str5;
                            String str13 = c7897tN1.a;
                            ki6.getClass();
                            AbstractC9172y73.d("quickshare voice=direct_refused pkg=" + L(str13) + " " + u(e));
                            obj = charSequence;
                            if (obj != null) {
                                if (obj instanceof C7977tg) {
                                    c6022mN1 = new C6558oN1(c7897tN1.c);
                                } else if (obj instanceof C8781wg) {
                                    C8781wg c8781wg5 = (C8781wg) obj;
                                    c6022mN1 = new C6826pN1(c8781wg5.b, c8781wg5.c);
                                } else if (obj instanceof C8513vg) {
                                    c6022mN1 = new C6290nN1(((C8513vg) obj).a);
                                } else {
                                    if (!obj.equals(C8245ug.a)) {
                                        throw new C6288nN();
                                    }
                                    c6022mN1 = new C6022mN1("no_launch");
                                }
                                ki6.getClass();
                                if (c6022mN1 instanceof C6558oN1) {
                                    str7 = "shown";
                                } else if (c6022mN1 instanceof C6826pN1) {
                                    str7 = "unseen";
                                } else if (c6022mN1 instanceof C6290nN1) {
                                    str7 = "not_shown";
                                } else if (c6022mN1.equals(c5754lN1)) {
                                    str7 = str2;
                                } else if (c6022mN1.equals(c5486kN1)) {
                                    str7 = "blocked";
                                } else {
                                    if (!(c6022mN1 instanceof C6022mN1)) {
                                        throw new C6288nN();
                                    }
                                    str7 = str3;
                                }
                                String strL5 = L(c7897tN1.a);
                                int size5 = list5.size();
                                StringBuilder sbN5 = AbstractC0094Ax.n("quickshare voice=", str7, " pkg=", strL5, " files=");
                                sbN5.append(size5);
                                AbstractC9172y73.d(sbN5.toString());
                                return c6022mN1;
                            }
                            list3 = list5;
                            ki4 = ki6;
                            C3775e c3775e4 = C3775e.a;
                            MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.V;
                            mayaAccessibilityService = MayaAccessibilityService.V;
                            C7324rE0 c7324rE3 = MainActivity.n0;
                            if (MainActivity.o0) {
                                z2 = z;
                            } else {
                                z2 = z;
                            }
                            if (Build.VERSION.SDK_INT >= 29) {
                                nu1 = Boolean.valueOf(Settings.canDrawOverlays(context3));
                                if (nu1 instanceof NU1) {
                                    nu1 = charSequence;
                                }
                                obj2 = (Boolean) nu1;
                            } else {
                                obj2 = charSequence;
                            }
                            i = Build.VERSION.SDK_INT;
                            if (mayaAccessibilityService != null) {
                                z3 = z;
                            } else {
                                z3 = false;
                            }
                            ki4.getClass();
                            if (i < 29) {
                            }
                            intentAddFlags = Intent.createChooser(T(context3, list3, str4), charSequence).addFlags(268435457);
                            nu2 = UG2.a;
                            if (mayaAccessibilityService != null) {
                                mayaAccessibilityService.startActivity(intentAddFlags);
                                nu3 = nu2;
                                if (!(!(nu3 instanceof NU1))) {
                                    context3.startActivity(intentAddFlags);
                                    if ((nu2 instanceof NU1) ^ true) {
                                    }
                                }
                            } else {
                                context3.startActivity(intentAddFlags);
                                if ((nu2 instanceof NU1) ^ true) {
                                }
                            }
                            if (z4) {
                                str6 = str2;
                            } else {
                                str6 = str3;
                            }
                            AbstractC9172y73.d("quickshare voice=" + str6 + " files=" + list3.size());
                            if (z4) {
                                return c5754lN1;
                            }
                            return new C6022mN1(str2);
                        }
                    } catch (Exception e5) {
                        e = e5;
                        list4 = list3;
                    }
                } catch (Exception e6) {
                    e = e6;
                    context2 = context2;
                    str5 = str;
                    str2 = "chooser";
                    str3 = "failed";
                    charSequence = null;
                    z = true;
                    ki5 = ki3;
                    list4 = list3;
                    c7897tN1 = c7897tN3;
                }
            } else {
                Context context6 = context2;
                String str14 = str;
                z = true;
                charSequence = null;
                str2 = "chooser";
                str3 = "failed";
                ki4 = ki3;
                context3 = context6;
                str4 = str14;
            }
            C3775e c3775e5 = C3775e.a;
            MayaAccessibilityService mayaAccessibilityService6 = MayaAccessibilityService.V;
            mayaAccessibilityService = MayaAccessibilityService.V;
            C7324rE0 c7324rE4 = MainActivity.n0;
            if (MainActivity.o0) {
                z2 = z;
            } else {
                z2 = z;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                nu1 = Boolean.valueOf(Settings.canDrawOverlays(context3));
                if (nu1 instanceof NU1) {
                    nu1 = charSequence;
                }
                obj2 = (Boolean) nu1;
            } else {
                obj2 = charSequence;
            }
            i = Build.VERSION.SDK_INT;
            if (mayaAccessibilityService != null) {
                z3 = z;
            } else {
                z3 = false;
            }
            ki4.getClass();
            if (i < 29) {
            }
            intentAddFlags = Intent.createChooser(T(context3, list3, str4), charSequence).addFlags(268435457);
            nu2 = UG2.a;
            if (mayaAccessibilityService != null) {
                mayaAccessibilityService.startActivity(intentAddFlags);
                nu3 = nu2;
                if (!(!(nu3 instanceof NU1))) {
                    context3.startActivity(intentAddFlags);
                    if ((nu2 instanceof NU1) ^ true) {
                    }
                }
            } else {
                context3.startActivity(intentAddFlags);
                if ((nu2 instanceof NU1) ^ true) {
                }
            }
            if (z4) {
                str6 = str2;
            } else {
                str6 = str3;
            }
            AbstractC9172y73.d("quickshare voice=" + str6 + " files=" + list3.size());
            if (z4) {
                return c5754lN1;
            }
            return new C6022mN1(str2);
        } catch (CancellationException e7) {
            throw e7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0126  */
    /* JADX WARN: Code duplicated, block: B:31:0x0155  */
    /* JADX WARN: Code duplicated, block: B:33:0x017b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x017c  */
    /* JADX WARN: Code duplicated, block: B:37:0x01ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x01af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x01af -> B:39:0x01be). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object O(java.lang.String r37, long r38, defpackage.InterfaceC0139Bi0 r40, defpackage.InterfaceC0139Bi0 r41, defpackage.InterfaceC0035Ai0 r42, defpackage.InterfaceC0035Ai0 r43, boolean r44, long r45, defpackage.InterfaceC0035Ai0 r47, defpackage.InterfaceC4174fU r48) {
        /*
            Method dump skipped, instruction units count: 539
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Ki3.O(java.lang.String, long, Bi0, Bi0, Ai0, Ai0, boolean, long, Ai0, fU):java.lang.Object");
    }

    public TG0 V(Context context, int i) {
        EnumC2785aH0 enumC2785aH0;
        C7866tF2 c7866tF2;
        boolean z;
        Context applicationContext = context.getApplicationContext();
        synchronized (this) {
            YG0 yg0K = K(applicationContext);
            C3320cH0 c3320cH0 = C3320cH0.a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (yg0K != null) {
                long j = yg0K.a;
                if (j <= 0) {
                    enumC2785aH0 = EnumC2785aH0.NONE;
                } else if (jCurrentTimeMillis > yg0K.b || jCurrentTimeMillis < j) {
                    enumC2785aH0 = EnumC2785aH0.EXPIRED;
                } else {
                    switch (i) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                            z = true;
                            break;
                        case 6:
                            z = false;
                            break;
                        default:
                            throw null;
                    }
                    enumC2785aH0 = !z ? EnumC2785aH0.DROPPED : EnumC2785aH0.CONTINUE;
                }
            } else {
                enumC2785aH0 = EnumC2785aH0.NONE;
            }
            if (enumC2785aH0 == EnumC2785aH0.NONE || yg0K == null) {
                try {
                    SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("maya_conversation_cut", 0);
                    if (sharedPreferences.getInt("auto_resumes", 0) != 0) {
                        sharedPreferences.edit().putInt("auto_resumes", 0).apply();
                    }
                } catch (Throwable unused) {
                }
                c7866tF2 = null;
            } else {
                ZG0 zg0Q = Q(applicationContext);
                try {
                    SharedPreferences.Editor editorRemove = applicationContext.getApplicationContext().getSharedPreferences("maya_conversation_cut", 0).edit().remove("pending_exit_at").remove("pending_until").remove("pending_kind").remove("pending_shown");
                    if (enumC2785aH0 != EnumC2785aH0.CONTINUE) {
                        editorRemove.putInt("auto_resumes", 0);
                    }
                    editorRemove.apply();
                } catch (Throwable unused2) {
                }
                c7866tF2 = new C7866tF2(enumC2785aH0, yg0K, zg0Q);
            }
        }
        if (c7866tF2 == null) {
            return null;
        }
        EnumC2785aH0 enumC2785aH1 = (EnumC2785aH0) c7866tF2.O;
        YG0 yg0 = (YG0) c7866tF2.P;
        ZG0 zg0 = (ZG0) c7866tF2.Q;
        try {
            new C2555Yo1(applicationContext.getApplicationContext()).a.cancel(null, 7371);
        } catch (Throwable unused3) {
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - yg0.a;
        if (UG0.a[enumC2785aH1.ordinal()] != 1) {
            File file = AbstractC3806e6.a;
            String str = enumC2785aH1.O;
            String strH = AbstractC0707Gu0.h(i);
            String str2 = yg0.c;
            StringBuilder sbN = AbstractC0094Ax.n("KILL resume ", str, " by=", strH, " after_ms=");
            sbN.append(jCurrentTimeMillis2);
            sbN.append(" kill=");
            sbN.append(str2);
            AbstractC0094Ax.y(sbN, " (a new conversation)");
            return null;
        }
        File file2 = AbstractC3806e6.a;
        String strH2 = AbstractC0707Gu0.h(i);
        String str3 = yg0.c;
        String str4 = zg0.c;
        if (AbstractC8011tn2.o(str4)) {
            str4 = "-";
        }
        StringBuilder sbM = AbstractC0094Ax.m("KILL resumed by=", strH2, " after_ms=", jCurrentTimeMillis2);
        sbM.append(" kill=");
        sbM.append(str3);
        sbM.append(" engine_was=");
        sbM.append((Object) str4);
        AbstractC3806e6.c(sbM.toString());
        return new TG0(i, jCurrentTimeMillis2, zg0.e);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x009d -> B:39:0x00a0). Please report as a decompilation issue!!! */
    public Enum Y(long j, long j2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        C5046ij c5046ij;
        C1496Oj2 c1496Oj2;
        long j3;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        Future future;
        C5046ij c5046ij2;
        long j4;
        if (interfaceC4174fU instanceof C5046ij) {
            c5046ij = (C5046ij) interfaceC4174fU;
            int i = c5046ij.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5046ij.X = i - Integer.MIN_VALUE;
            } else {
                c5046ij = new C5046ij(this, interfaceC4174fU);
            }
        } else {
            c5046ij = new C5046ij(this, interfaceC4174fU);
        }
        Object obj = c5046ij.V;
        XU xu = XU.O;
        int i2 = c5046ij.X;
        EnumC4511gj enumC4511gj = EnumC4511gj.O;
        EnumC4511gj enumC4511gj2 = EnumC4511gj.R;
        if (i2 == 0) {
            Gg3.i(obj);
            if (!C9238yN2.F() || !C9238yN2.y()) {
                return EnumC4511gj.S;
            }
            if (j <= 0 || (c1496Oj2 = C1496Oj2.u) == null) {
                return enumC4511gj2;
            }
            if (Z(j, j2) == enumC4511gj) {
                return enumC4511gj;
            }
            Future futureB = c1496Oj2.b();
            if (futureB == null) {
                return Z(j, j2);
            }
            j3 = j2;
            interfaceC0035Ai1 = interfaceC0035Ai0;
            future = futureB;
            c5046ij2 = c5046ij;
            j4 = j;
            if (!future.isDone() || !((Boolean) interfaceC0035Ai1.a()).booleanValue()) {
                EnumC4511gj enumC4511gjZ = Z(j4, j3);
                return (!future.isDone() || enumC4511gjZ == enumC4511gj) ? enumC4511gjZ : enumC4511gj2;
            }
            c5046ij2.T = interfaceC0035Ai1;
            c5046ij2.U = future;
            c5046ij2.R = j4;
            c5046ij2.S = j3;
            c5046ij2.X = 1;
            if (R03.b(40L, c5046ij2) == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = c5046ij.S;
            long j5 = c5046ij.R;
            Future future2 = c5046ij.U;
            InterfaceC0035Ai0 interfaceC0035Ai2 = c5046ij.T;
            Gg3.i(obj);
            c5046ij2 = c5046ij;
            future = future2;
            j4 = j5;
            interfaceC0035Ai1 = interfaceC0035Ai2;
        }
        if (Z(j4, j3) == enumC4511gj) {
            return enumC4511gj;
        }
        if (!future.isDone()) {
        }
        EnumC4511gj enumC4511gjZ2 = Z(j4, j3);
        if (future.isDone()) {
        }
    }

    @Override // defpackage.FN
    public List c(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (C7092qN c7092qN : componentRegistrar.getComponents()) {
            String str = c7092qN.a;
            if (str != null) {
                C1445Nx c1445Nx = new C1445Nx(3, str, c7092qN);
                c7092qN = new C7092qN(str, c7092qN.b, c7092qN.c, c7092qN.d, c7092qN.e, c1445Nx, c7092qN.g);
            }
            arrayList.add(c7092qN);
        }
        return arrayList;
    }

    @Override // defpackage.InterfaceC6312nT
    public long e(long j, long j2) {
        float fMin = Math.min(C2088Ub2.d(j2) / C2088Ub2.d(j), C2088Ub2.b(j2) / C2088Ub2.b(j));
        return AbstractC4773hh3.a(fMin, fMin);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object g(Context context, InterfaceC4174fU interfaceC4174fU) {
        VG0 vg0;
        Context applicationContext;
        Ki3 ki3;
        if (interfaceC4174fU instanceof VG0) {
            vg0 = (VG0) interfaceC4174fU;
            int i = vg0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                vg0.V = i - Integer.MIN_VALUE;
            } else {
                vg0 = new VG0(this, interfaceC4174fU);
            }
        } else {
            vg0 = new VG0(this, interfaceC4174fU);
        }
        Object obj = vg0.T;
        XU xu = XU.O;
        int i2 = vg0.V;
        UG2 ug2 = UG2.a;
        if (i2 == 0) {
            Gg3.i(obj);
            applicationContext = context.getApplicationContext();
            try {
                applicationContext.getApplicationContext().getSharedPreferences("maya_conversation_cut", 0).getLong("turn_at", 0L);
            } catch (Throwable unused) {
            }
            if (!t(applicationContext).e) {
                return ug2;
            }
            vg0.R = this;
            vg0.S = applicationContext;
            vg0.V = 1;
            if (R03.b(10000L, vg0) == xu) {
                return xu;
            }
            ki3 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            applicationContext = vg0.S;
            ki3 = vg0.R;
            Gg3.i(obj);
        }
        YG0 yg0M = ki3.m(applicationContext);
        if (yg0M == null) {
            return ug2;
        }
        if (C1799Rh1.A(applicationContext)) {
            W("none", "storm", yg0M);
        } else {
            C7324rE0 c7324rE0 = MainActivity.n0;
            if (MainActivity.o0) {
                W("none", "app_open_no_service", yg0M);
            } else {
                boolean zM = M(applicationContext, yg0M);
                W(zM ? "notification" : "none", zM ? "no_service" : "notifications_off", yg0M);
            }
        }
        return ug2;
    }

    @Override // defpackage.KM1
    public /* bridge */ /* synthetic */ Object get() {
        return "com.google.android.datatransport.events";
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        return AbstractC5421k73.b((Executor) c8890x5.h(new C3345cN1(InterfaceC7628sN0.class, Executor.class)));
    }

    @Override // defpackage.InterfaceC6916pi
    public void j(GY gy, int i, int[] iArr, EnumC8144uI0 enumC8144uI0, int[] iArr2) {
        if (enumC8144uI0 == EnumC8144uI0.O) {
            AbstractC8255ui.b(iArr, iArr2, false);
        } else {
            AbstractC8255ui.c(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.InterfaceC4442gU
    public Object k(C8795wi3 c8795wi3) {
        Intent intent = (Intent) ((Bundle) c8795wi3.g()).getParcelable("notification_data");
        if (intent != null) {
            return new C8679wI(intent);
        }
        return null;
    }

    @Override // defpackage.InterfaceC9364yr
    public long l(N22 n22, int i) {
        return n22.f.l(i);
    }

    public synchronized YG0 m(Context context) {
        Context applicationContext = context.getApplicationContext();
        YG0 yg0K = K(applicationContext);
        if (yg0K == null) {
            return null;
        }
        SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("maya_conversation_cut", 0);
        if (sharedPreferences.getBoolean("pending_shown", false)) {
            return null;
        }
        if (System.currentTimeMillis() > yg0K.b) {
            return null;
        }
        sharedPreferences.edit().putBoolean("pending_shown", true).apply();
        return yg0K;
    }

    @Override // defpackage.E92
    public AbstractC2959aw1 n(long j, EnumC8144uI0 enumC8144uI0, GY gy) {
        float fV = gy.V(AbstractC6000mI.a);
        return new C2583Yv1(new C6298nP1(0.0f, -fV, C2088Ub2.d(j), C2088Ub2.b(j) + fV));
    }

    public void p(InterfaceC4343g60 interfaceC4343g60) {
        interfaceC4343g60.b(Wf3.class, Ab3.a);
        interfaceC4343g60.b(Zh3.class, C9579ze3.a);
        interfaceC4343g60.b(Xf3.class, Cb3.a);
        interfaceC4343g60.b(AbstractC2894ag3.class, Gb3.a);
        interfaceC4343g60.b(Yf3.class, Eb3.a);
        interfaceC4343g60.b(Zf3.class, Hb3.a);
        interfaceC4343g60.b(AbstractC4763hf3.class, C5006ia3.a);
        interfaceC4343g60.b(AbstractC4495gf3.class, C4202fa3.a);
        interfaceC4343g60.b(Ef3.class, C3939eb3.a);
        interfaceC4343g60.b(Mh3.class, C3954ee3.a);
        interfaceC4343g60.b(AbstractC4227ff3.class, C3667da3.a);
        interfaceC4343g60.b(AbstractC3959ef3.class, C2864aa3.a);
        interfaceC4343g60.b(Qg3.class, C3147bd3.a);
        interfaceC4343g60.b(AbstractC9331yi3.class, Qa3.a);
        interfaceC4343g60.b(Af3.class, Wa3.a);
        interfaceC4343g60.b(AbstractC9048xf3.class, Oa3.a);
        interfaceC4343g60.b(Sg3.class, C3414cd3.a);
        interfaceC4343g60.b(Jh3.class, C3152be3.a);
        interfaceC4343g60.b(Kh3.class, C3419ce3.a);
        interfaceC4343g60.b(Ih3.class, C2884ae3.a);
        interfaceC4343g60.b(C4768hg3.class, Zb3.a);
        interfaceC4343g60.b(C7991ti3.class, C4629h93.a);
        interfaceC4343g60.b(C5035ig3.class, C3142bc3.a);
        interfaceC4343g60.b(AbstractC3434ch3.class, C6359nd3.a);
        interfaceC4343g60.b(AbstractC4237fh3.class, C7698sd3.a);
        interfaceC4343g60.b(AbstractC3969eh3.class, C7430rd3.a);
        interfaceC4343g60.b(AbstractC3702dh3.class, C6895pd3.a);
        interfaceC4343g60.b(AbstractC6647oh3.class, Jd3.a);
        interfaceC4343g60.b(AbstractC6915ph3.class, Kd3.a);
        interfaceC4343g60.b(AbstractC7450rh3.class, Md3.a);
        interfaceC4343g60.b(AbstractC7183qh3.class, Ld3.a);
        interfaceC4343g60.b(AbstractC3697dg3.class, Xb3.a);
        interfaceC4343g60.b(AbstractC7718sh3.class, Nd3.a);
        interfaceC4343g60.b(AbstractC7986th3.class, Od3.a);
        interfaceC4343g60.b(AbstractC8254uh3.class, Pd3.a);
        interfaceC4343g60.b(AbstractC8522vh3.class, Qd3.a);
        interfaceC4343g60.b(Ch3.class, Td3.a);
        interfaceC4343g60.b(Bh3.class, Ud3.a);
        interfaceC4343g60.b(AbstractC6379nh3.class, C9574zd3.a);
        interfaceC4343g60.b(If3.class, C6617ob3.a);
        interfaceC4343g60.b(AbstractC5843lh3.class, Hd3.a);
        interfaceC4343g60.b(AbstractC5575kh3.class, Ad3.a);
        interfaceC4343g60.b(AbstractC6111mh3.class, Id3.a);
        interfaceC4343g60.b(Lh3.class, C3687de3.a);
        interfaceC4343g60.b(AbstractC4242fi3.class, Fe3.a);
        interfaceC4343g60.b(Ue3.class, A93.a);
        interfaceC4343g60.b(Se3.class, C6503o93.a);
        interfaceC4343g60.b(Re3.class, C5699l93.a);
        interfaceC4343g60.b(Te3.class, C8914x93.a);
        interfaceC4343g60.b(We3.class, F93.a);
        interfaceC4343g60.b(Ve3.class, C93.a);
        interfaceC4343g60.b(Xe3.class, H93.a);
        interfaceC4343g60.b(Ye3.class, K93.a);
        interfaceC4343g60.b(Ze3.class, M93.a);
        interfaceC4343g60.b(C4401gJ2.class, P93.a);
        interfaceC4343g60.b(AbstractC2889af3.class, R93.a);
        interfaceC4343g60.b(AbstractC4083f73.class, Z83.a);
        interfaceC4343g60.b(AbstractC5421k73.class, C3825e93.a);
        interfaceC4343g60.b(AbstractC4887i73.class, C3023b93.a);
        interfaceC4343g60.b(Gf3.class, C5545kb3.a);
        interfaceC4343g60.b(AbstractC5030if3.class, C5540ka3.a);
        interfaceC4343g60.b(AbstractC3538d53.class, C7029q73.a);
        interfaceC4343g60.b(AbstractC2735a53.class, C7564s73.a);
        interfaceC4343g60.b(C8512vf3.class, La3.a);
        interfaceC4343g60.b(AbstractC5143j53.class, C8100u73.a);
        interfaceC4343g60.b(AbstractC4341g53.class, C8636w73.a);
        interfaceC4343g60.b(X53.class, X73.a);
        interfaceC4343g60.b(V53.class, Z73.a);
        interfaceC4343g60.b(C8358v53.class, C9440z73.a);
        interfaceC4343g60.b(C7019q53.class, B73.a);
        interfaceC4343g60.b(AbstractC5952m63.class, C6498o83.a);
        interfaceC4343g60.b(AbstractC5416k63.class, C6766p83.a);
        interfaceC4343g60.b(AbstractC7827t63.class, C8641w83.a);
        interfaceC4343g60.b(AbstractC7291r63.class, C9177y83.a);
        interfaceC4343g60.b(AbstractC3548d73.class, V83.a);
        interfaceC4343g60.b(AbstractC3013b73.class, X83.a);
        interfaceC4343g60.b(AbstractC9167y63.class, A83.a);
        interfaceC4343g60.b(AbstractC8363v63.class, C83.a);
        interfaceC4343g60.b(D63.class, F83.a);
        interfaceC4343g60.b(A63.class, H83.a);
        interfaceC4343g60.b(AbstractC6384ni3.class, C6096me3.a);
        interfaceC4343g60.b(AbstractC4510gi3.class, C6076ma3.a);
        interfaceC4343g60.b(AbstractC5580ki3.class, Vb3.a);
        interfaceC4343g60.b(AbstractC5312ji3.class, Tb3.a);
        interfaceC4343g60.b(AbstractC4778hi3.class, Sa3.a);
        interfaceC4343g60.b(AbstractC6116mi3.class, C4490ge3.a);
        interfaceC4343g60.b(AbstractC5848li3.class, C4222fe3.a);
        interfaceC4343g60.b(AbstractC6652oi3.class, C6364ne3.a);
        interfaceC4343g60.b(AbstractC5045ii3.class, C4475gb3.a);
        interfaceC4343g60.b(AbstractC7455ri3.class, He3.a);
        interfaceC4343g60.b(AbstractC7188qi3.class, Ie3.a);
        interfaceC4343g60.b(AbstractC6920pi3.class, Ge3.a);
        interfaceC4343g60.b(Nh3.class, C6900pe3.a);
        interfaceC4343g60.b(Ff3.class, C5011ib3.a);
        interfaceC4343g60.b(Jf3.class, C7153qb3.a);
        interfaceC4343g60.b(Ke3.class, C5163j93.a);
        interfaceC4343g60.b(Bf3.class, Ya3.a);
        interfaceC4343g60.b(Hf3.class, C6081mb3.a);
        interfaceC4343g60.b(AbstractC8780wf3.class, Na3.a);
        interfaceC4343g60.b(AbstractC5565kf3.class, C7415ra3.a);
        interfaceC4343g60.b(AbstractC5833lf3.class, C8219ua3.a);
        interfaceC4343g60.b(AbstractC5297jf3.class, C6880pa3.a);
        interfaceC4343g60.b(AbstractC6101mf3.class, C9023xa3.a);
        interfaceC4343g60.b(AbstractC3429cg3.class, Rb3.a);
        interfaceC4343g60.b(AbstractC3162bg3.class, Pb3.a);
        interfaceC4343g60.b(Y43.class, C6225n73.a);
        interfaceC4343g60.b(AbstractC3439ci3.class, Ce3.a);
        interfaceC4343g60.b(AbstractC3974ei3.class, Ee3.a);
        interfaceC4343g60.b(AbstractC3707di3.class, De3.a);
        interfaceC4343g60.b(Je3.class, C4361g93.a);
        interfaceC4343g60.b(AbstractC3692df3.class, Y93.a);
        interfaceC4343g60.b(AbstractC3424cf3.class, W93.a);
        interfaceC4343g60.b(AbstractC3157bf3.class, U93.a);
        interfaceC4343g60.b(Lg3.class, Wc3.a);
        interfaceC4343g60.b(Og3.class, Zc3.a);
        interfaceC4343g60.b(Ng3.class, Yc3.a);
        interfaceC4343g60.b(S53.class, S73.a);
        interfaceC4343g60.b(P53.class, V73.a);
        interfaceC4343g60.b(Tg3.class, C3949ed3.a);
        interfaceC4343g60.b(Yg3.class, C5021id3.a);
        interfaceC4343g60.b(Ug3.class, C4217fd3.a);
        interfaceC4343g60.b(Vg3.class, C4485gd3.a);
        interfaceC4343g60.b(AbstractC3543d63.class, C3285c83.a);
        interfaceC4343g60.b(AbstractC2740a63.class, C3820e83.a);
        interfaceC4343g60.b(Sh3.class, C8239ue3.a);
        interfaceC4343g60.b(Rh3.class, C7971te3.a);
        interfaceC4343g60.b(AbstractC2904ai3.class, Ae3.a);
        interfaceC4343g60.b(AbstractC3172bi3.class, Be3.a);
        interfaceC4343g60.b(AbstractC4505gh3.class, C7966td3.a);
        interfaceC4343g60.b(AbstractC5307jh3.class, C9306yd3.a);
        interfaceC4343g60.b(AbstractC4773hh3.class, C8502vd3.a);
        interfaceC4343g60.b(AbstractC5040ih3.class, C9038xd3.a);
        interfaceC4343g60.b(Df3.class, C3404cb3.a);
        interfaceC4343g60.b(AbstractC6756p63.class, C7569s83.a);
        interfaceC4343g60.b(AbstractC6136mn2.class, C8105u83.a);
        interfaceC4343g60.b(Cf3.class, C2869ab3.a);
        interfaceC4343g60.b(AbstractC9316yf3.class, Ua3.a);
        interfaceC4343g60.b(Zg3.class, C5287jd3.a);
        interfaceC4343g60.b(AbstractC3167bh3.class, C6091md3.a);
        interfaceC4343g60.b(AbstractC2899ah3.class, C5555kd3.a);
        interfaceC4343g60.b(AbstractC4882i63.class, C4356g83.a);
        interfaceC4343g60.b(AbstractC4346g63.class, C4892i83.a);
        interfaceC4343g60.b(Bg3.class, Dc3.a);
        interfaceC4343g60.b(Cg3.class, Fc3.a);
        interfaceC4343g60.b(Dg3.class, Gc3.a);
        interfaceC4343g60.b(F53.class, J73.a);
        interfaceC4343g60.b(D53.class, L73.a);
        interfaceC4343g60.b(AbstractC9053xg3.class, C9033xc3.a);
        interfaceC4343g60.b(AbstractC9321yg3.class, C9569zc3.a);
        interfaceC4343g60.b(AbstractC9589zg3.class, Bc3.a);
        interfaceC4343g60.b(B53.class, E73.a);
        interfaceC4343g60.b(AbstractC9162y53.class, G73.a);
        interfaceC4343g60.b(Eg3.class, Ic3.a);
        interfaceC4343g60.b(Fg3.class, Jc3.a);
        interfaceC4343g60.b(Gg3.class, Kc3.a);
        interfaceC4343g60.b(Hg3.class, Rc3.a);
        interfaceC4343g60.b(N53.class, O73.a);
        interfaceC4343g60.b(K53.class, Q73.a);
        interfaceC4343g60.b(Ph3.class, C7168qe3.a);
        interfaceC4343g60.b(Oh3.class, C7435re3.a);
        interfaceC4343g60.b(Kf3.class, C7688sb3.a);
        interfaceC4343g60.b(Mf3.class, C8760wb3.a);
        interfaceC4343g60.b(Lf3.class, C8224ub3.a);
        interfaceC4343g60.b(Nf3.class, C9296yb3.a);
        interfaceC4343g60.b(Dh3.class, Vd3.a);
        interfaceC4343g60.b(Eh3.class, Wd3.a);
        interfaceC4343g60.b(O63.class, O83.a);
        interfaceC4343g60.b(L63.class, P83.a);
        interfaceC4343g60.b(AbstractC2734a52.class, C8507ve3.a);
        interfaceC4343g60.b(AbstractC8790wh3.class, Rd3.a);
        interfaceC4343g60.b(AbstractC9058xh3.class, Sd3.a);
        interfaceC4343g60.b(I63.class, J83.a);
        interfaceC4343g60.b(F63.class, M83.a);
        interfaceC4343g60.b(Qh3.class, C7703se3.a);
        interfaceC4343g60.b(AbstractC8785wg3.class, C4212fc3.a);
        interfaceC4343g60.b(AbstractC8517vg3.class, C8497vc3.a);
        interfaceC4343g60.b(AbstractC7713sg3.class, C6890pc3.a);
        interfaceC4343g60.b(AbstractC6642og3.class, C6354nc3.a);
        interfaceC4343g60.b(AbstractC7981tg3.class, C7425rc3.a);
        interfaceC4343g60.b(AbstractC8249ug3.class, C7961tc3.a);
        interfaceC4343g60.b(AbstractC6374ng3.class, C5818lc3.a);
        interfaceC4343g60.b(AbstractC5570kg3.class, C3677dc3.a);
        interfaceC4343g60.b(AbstractC6106mg3.class, C5282jc3.a);
        interfaceC4343g60.b(AbstractC5838lg3.class, C4748hc3.a);
        interfaceC4343g60.b(Jg3.class, Uc3.a);
        interfaceC4343g60.b(AbstractC6905pf3.class, Da3.a);
        interfaceC4343g60.b(Ig3.class, Sc3.a);
        interfaceC4343g60.b(Kg3.class, Vc3.a);
        interfaceC4343g60.b(AbstractC6637of3.class, Ba3.a);
        interfaceC4343g60.b(AbstractC8244uf3.class, Fa3.a);
        interfaceC4343g60.b(AbstractC6820pM.class, C6632oe3.a);
        interfaceC4343g60.b(Fh3.class, Xd3.a);
        interfaceC4343g60.b(Yh3.class, C9311ye3.a);
        interfaceC4343g60.b(Hh3.class, Zd3.a);
        interfaceC4343g60.b(Gh3.class, Yd3.a);
        interfaceC4343g60.b(B52.class, C8775we3.a);
        interfaceC4343g60.b(U63.class, S83.a);
        interfaceC4343g60.b(R63.class, T83.a);
        interfaceC4343g60.b(Th3.class, C9043xe3.a);
        interfaceC4343g60.b(AbstractC6369nf3.class, C9559za3.a);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0285 A[Catch: all -> 0x03d9, TryCatch #2 {all -> 0x03d9, blocks: (B:86:0x01e0, B:87:0x020d, B:89:0x021c, B:97:0x022f, B:105:0x024b, B:108:0x0253, B:111:0x025b, B:112:0x025f, B:114:0x0265, B:118:0x0279, B:123:0x0285, B:132:0x0296, B:133:0x029b, B:137:0x02a7, B:153:0x02d1, B:154:0x02f8, B:157:0x0304), top: B:170:0x01e0 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x028b  */
    /* JADX WARN: Code duplicated, block: B:127:0x028e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0291  */
    /* JADX WARN: Code duplicated, block: B:131:0x0294 A[EDGE_INSN: B:131:0x0294->B:160:0x03d9 BREAK  A[LOOP:0: B:112:0x025f->B:159:0x03cd]] */
    /* JADX WARN: Code duplicated, block: B:132:0x0296 A[Catch: all -> 0x03d9, TryCatch #2 {all -> 0x03d9, blocks: (B:86:0x01e0, B:87:0x020d, B:89:0x021c, B:97:0x022f, B:105:0x024b, B:108:0x0253, B:111:0x025b, B:112:0x025f, B:114:0x0265, B:118:0x0279, B:123:0x0285, B:132:0x0296, B:133:0x029b, B:137:0x02a7, B:153:0x02d1, B:154:0x02f8, B:157:0x0304), top: B:170:0x01e0 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x029c  */
    /* JADX WARN: Code duplicated, block: B:135:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:140:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:144:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:146:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:147:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:149:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:150:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:151:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:153:0x02d1 A[Catch: all -> 0x03d9, EDGE_INSN: B:153:0x02d1->B:160:0x03d9 BREAK  A[LOOP:0: B:112:0x025f->B:159:0x03cd], TRY_ENTER, TryCatch #2 {all -> 0x03d9, blocks: (B:86:0x01e0, B:87:0x020d, B:89:0x021c, B:97:0x022f, B:105:0x024b, B:108:0x0253, B:111:0x025b, B:112:0x025f, B:114:0x0265, B:118:0x0279, B:123:0x0285, B:132:0x0296, B:133:0x029b, B:137:0x02a7, B:153:0x02d1, B:154:0x02f8, B:157:0x0304), top: B:170:0x01e0 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02f8 A[Catch: all -> 0x03d9, TryCatch #2 {all -> 0x03d9, blocks: (B:86:0x01e0, B:87:0x020d, B:89:0x021c, B:97:0x022f, B:105:0x024b, B:108:0x0253, B:111:0x025b, B:112:0x025f, B:114:0x0265, B:118:0x0279, B:123:0x0285, B:132:0x0296, B:133:0x029b, B:137:0x02a7, B:153:0x02d1, B:154:0x02f8, B:157:0x0304), top: B:170:0x01e0 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0302 A[EDGE_INSN: B:156:0x0302->B:160:0x03d9 BREAK  A[LOOP:0: B:112:0x025f->B:159:0x03cd]] */
    /* JADX WARN: Code duplicated, block: B:157:0x0304 A[Catch: all -> 0x03d9, EDGE_INSN: B:157:0x0304->B:160:0x03d9 BREAK  A[LOOP:0: B:112:0x025f->B:159:0x03cd], TRY_LEAVE, TryCatch #2 {all -> 0x03d9, blocks: (B:86:0x01e0, B:87:0x020d, B:89:0x021c, B:97:0x022f, B:105:0x024b, B:108:0x0253, B:111:0x025b, B:112:0x025f, B:114:0x0265, B:118:0x0279, B:123:0x0285, B:132:0x0296, B:133:0x029b, B:137:0x02a7, B:153:0x02d1, B:154:0x02f8, B:157:0x0304), top: B:170:0x01e0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:153:0x02d1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:157:0x0304, please report this as an issue */
    public C3053bH0 t(Context context) {
        Object nu1;
        WG0 wg0;
        Object next;
        Object nu2;
        C5911ly1 c5911ly1;
        int i;
        int i2;
        int i3;
        long j;
        int iC;
        int i4;
        boolean zA;
        String str;
        NotificationManager notificationManager;
        C3053bH0 c3053bH0 = X;
        if (c3053bH0 != null) {
            return c3053bH0;
        }
        Context applicationContext = context.getApplicationContext();
        if (Build.VERSION.SDK_INT < 30) {
            wg0 = null;
        } else {
            try {
                ActivityManager activityManager = (ActivityManager) applicationContext.getSystemService("activity");
                String packageName = applicationContext.getPackageName();
                Iterator it = activityManager.getHistoricalProcessExitReasons(packageName, 0, 8).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC2894ag3.b(AbstractC4311g.d(next).getProcessName(), packageName));
                ApplicationExitInfo applicationExitInfoD = AbstractC4311g.d(next);
                if (applicationExitInfoD != null) {
                    nu1 = new WG0(applicationExitInfoD.getReason(), applicationExitInfoD.getImportance(), applicationExitInfoD.getTimestamp(), applicationExitInfoD.getDescription());
                } else {
                    nu1 = null;
                }
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            wg0 = (WG0) nu1;
        }
        synchronized (this) {
            try {
                C3053bH0 c3053bH1 = X;
                if (c3053bH1 != null) {
                    c5911ly1 = new C5911ly1(c3053bH1, Boolean.FALSE);
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ZG0 zg0Q = Q(applicationContext);
                    try {
                        nu2 = Boolean.valueOf(Log.isLoggable("MayaKillSim", 2));
                    } catch (Throwable th2) {
                        nu2 = new NU1(th2);
                    }
                    Object obj = Boolean.FALSE;
                    if (nu2 instanceof NU1) {
                        nu2 = obj;
                    }
                    boolean zBooleanValue = ((Boolean) nu2).booleanValue();
                    C3320cH0 c3320cH0 = C3320cH0.a;
                    C3053bH0 c3053bH0A = C3320cH0.a(zg0Q, wg0, C1799Rh1.w(jCurrentTimeMillis, applicationContext) >= 6, zBooleanValue);
                    X = c3053bH0A;
                    if (!c3053bH0A.a || wg0 == null) {
                        c5911ly1 = new C5911ly1(c3053bH0A, obj);
                    } else {
                        File file = AbstractC3806e6.a;
                        Set set = C5767lQ2.a;
                        AbstractC3806e6.c(C3320cH0.d(c3053bH0A, wg0, C5767lQ2.d(wg0.a), zg0Q.c) + (zBooleanValue ? " (test handle: a crash is read as a kill)" : ""));
                        int i5 = c3053bH0A.b;
                        if (i5 == 0) {
                            i5 = 13;
                        }
                        long j2 = wg0.c;
                        long j3 = j2 + 600000;
                        String strG = AbstractC0707Gu0.g(i5);
                        boolean z = c3053bH0A.e;
                        boolean z2 = z && jCurrentTimeMillis <= j3;
                        if (z && !z2) {
                            AbstractC3806e6.c("KILL resume how=none why=restart_after_window after_ms=" + AbstractC9316yf3.c(System.currentTimeMillis() - j2, 0L) + " kill=" + strG);
                        }
                        try {
                            SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("maya_conversation_cut", 0);
                            SharedPreferences.Editor editorPutLong = sharedPreferences.edit().putLong("handled_exit_at", wg0.c);
                            if (zg0Q.b) {
                                editorPutLong.putBoolean("live", false);
                            }
                            if (c3053bH0A.e) {
                                editorPutLong.putString("kill_times", AbstractC6552oM.Q(C3320cH0.b(AbstractC6552oM.d0(Long.valueOf(wg0.c), J(sharedPreferences.getString("kill_times", null))), jCurrentTimeMillis), ",", null, null, null, 62));
                            }
                            if (z2) {
                                editorPutLong.putLong("pending_exit_at", j2).putLong("pending_until", j3).putString("pending_kind", strG).putBoolean("pending_shown", false);
                            }
                            editorPutLong.apply();
                        } catch (Throwable unused) {
                        }
                        c5911ly1 = new C5911ly1(c3053bH0A, Boolean.valueOf(c3053bH0A.e));
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        C3053bH0 c3053bH2 = (C3053bH0) c5911ly1.O;
        if (((Boolean) c5911ly1.P).booleanValue()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            try {
                SharedPreferences sharedPreferences2 = applicationContext.getApplicationContext().getSharedPreferences("maya_conversation_cut", 0);
                C3320cH0 c3320cH1 = C3320cH0.a;
                int iC2 = C3320cH0.c(Build.MANUFACTURER, Build.BRAND);
                List listB = C3320cH0.b(J(sharedPreferences2.getString("kill_times", null)), jCurrentTimeMillis2);
                long j4 = sharedPreferences2.getLong("guide_at", 0L);
                int i6 = sharedPreferences2.getInt("guides", 0);
                try {
                    i = iC2;
                    try {
                        j = applicationContext.getApplicationContext().getSharedPreferences("maya_restart_guard", 0).getLong("notice_at", 0L);
                        i2 = i;
                        i3 = 4;
                    } catch (Exception unused2) {
                        i2 = i;
                        i3 = 4;
                        j = 0;
                    }
                } catch (Exception unused3) {
                    i = iC2;
                }
                if (i2 != i3 && i6 < 3) {
                    List listB2 = C3320cH0.b(listB, jCurrentTimeMillis2);
                    if (listB2.size() >= 2) {
                        if (jCurrentTimeMillis2 < j4) {
                            j4 = 0;
                        }
                        if ((j4 == 0 || jCurrentTimeMillis2 - j4 >= 86400000) && !listB2.isEmpty()) {
                            Iterator it2 = listB2.iterator();
                            while (it2.hasNext()) {
                                if (((Number) it2.next()).longValue() > j4) {
                                    if (j <= 0) {
                                        iC = AbstractC0094Ax.C(i2);
                                        if (iC != 0) {
                                            i4 = R.string.system_kill_guide_coloros;
                                        } else if (iC != 1) {
                                            i4 = R.string.system_kill_guide_miui;
                                        } else {
                                            if (iC != 2) {
                                                if (iC != 3) {
                                                    throw new C6288nN();
                                                }
                                                break;
                                                break;
                                            }
                                            i4 = R.string.system_kill_guide_vivo;
                                        }
                                        zA = AbstractC2347Wo1.a(new C2555Yo1(applicationContext).a);
                                        if (i2 != 1) {
                                            str = "coloros";
                                        } else if (i2 != 2) {
                                            str = "miui";
                                        } else if (i2 != 3) {
                                            str = "vivo";
                                        } else {
                                            if (i2 == 4) {
                                                throw null;
                                            }
                                            str = "other";
                                        }
                                        if (zA) {
                                            File file2 = AbstractC3806e6.a;
                                            AbstractC3806e6.c("KILL guide not shown rom=" + str + " kills_7d=" + listB.size() + " (notifications are off)");
                                            break;
                                        }
                                        notificationManager = (NotificationManager) applicationContext.getSystemService(NotificationManager.class);
                                        if (notificationManager == null) {
                                            notificationManager.createNotificationChannel(new NotificationChannel("maya_health", AbstractC8765wc3.h(applicationContext, R.string.system_channel_health, new Object[0]), 3));
                                            PendingIntent activity = PendingIntent.getActivity(applicationContext, 7372, new Intent(applicationContext, (Class<?>) MainActivity.class).putExtra("open_route", "permissions").putExtra("kill_guide", str).addFlags(335544320), 201326592);
                                            String strH = AbstractC8765wc3.h(applicationContext, i4, String.valueOf(listB.size()));
                                            C0892Io1 c0892Io1 = new C0892Io1(applicationContext, "maya_health");
                                            c0892Io1.B.icon = android.R.drawable.ic_dialog_info;
                                            c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(applicationContext, R.string.system_kill_guide_title, new Object[0]));
                                            c0892Io1.f = C0892Io1.c(strH);
                                            C0684Go1 c0684Go1 = new C0684Go1();
                                            c0684Go1.P = C0892Io1.c(strH);
                                            c0892Io1.e(c0684Go1);
                                            c0892Io1.d(16, true);
                                            c0892Io1.g = activity;
                                            notificationManager.notify(7372, c0892Io1.b());
                                            int i7 = i6 + 1;
                                            sharedPreferences2.edit().putLong("guide_at", jCurrentTimeMillis2).putInt("guides", i7).apply();
                                            File file3 = AbstractC3806e6.a;
                                            AbstractC3806e6.c("KILL guide shown rom=" + str + " kills_7d=" + listB.size() + " n=" + i7);
                                            break;
                                        }
                                        break;
                                        break;
                                    }
                                    long j5 = jCurrentTimeMillis2 - j;
                                    if (0 <= j5 && j5 < 86400000) {
                                        break;
                                    }
                                    iC = AbstractC0094Ax.C(i2);
                                    if (iC != 0) {
                                        i4 = R.string.system_kill_guide_coloros;
                                    } else if (iC != 1) {
                                        i4 = R.string.system_kill_guide_miui;
                                    } else {
                                        if (iC != 2) {
                                            if (iC != 3) {
                                                break;
                                            }
                                            throw new C6288nN();
                                        }
                                        i4 = R.string.system_kill_guide_vivo;
                                    }
                                    zA = AbstractC2347Wo1.a(new C2555Yo1(applicationContext).a);
                                    if (i2 != 1) {
                                        str = "coloros";
                                    } else if (i2 != 2) {
                                        str = "miui";
                                    } else if (i2 != 3) {
                                        str = "vivo";
                                    } else {
                                        if (i2 == 4) {
                                            throw null;
                                        }
                                        str = "other";
                                    }
                                    if (zA) {
                                        notificationManager = (NotificationManager) applicationContext.getSystemService(NotificationManager.class);
                                        if (notificationManager == null) {
                                            notificationManager.createNotificationChannel(new NotificationChannel("maya_health", AbstractC8765wc3.h(applicationContext, R.string.system_channel_health, new Object[0]), 3));
                                            PendingIntent activity2 = PendingIntent.getActivity(applicationContext, 7372, new Intent(applicationContext, (Class<?>) MainActivity.class).putExtra("open_route", "permissions").putExtra("kill_guide", str).addFlags(335544320), 201326592);
                                            String strH2 = AbstractC8765wc3.h(applicationContext, i4, String.valueOf(listB.size()));
                                            C0892Io1 c0892Io2 = new C0892Io1(applicationContext, "maya_health");
                                            c0892Io2.B.icon = android.R.drawable.ic_dialog_info;
                                            c0892Io2.e = C0892Io1.c(AbstractC8765wc3.h(applicationContext, R.string.system_kill_guide_title, new Object[0]));
                                            c0892Io2.f = C0892Io1.c(strH2);
                                            C0684Go1 c0684Go2 = new C0684Go1();
                                            c0684Go2.P = C0892Io1.c(strH2);
                                            c0892Io2.e(c0684Go2);
                                            c0892Io2.d(16, true);
                                            c0892Io2.g = activity2;
                                            notificationManager.notify(7372, c0892Io2.b());
                                            int i8 = i6 + 1;
                                            sharedPreferences2.edit().putLong("guide_at", jCurrentTimeMillis2).putInt("guides", i8).apply();
                                            File file4 = AbstractC3806e6.a;
                                            AbstractC3806e6.c("KILL guide shown rom=" + str + " kills_7d=" + listB.size() + " n=" + i8);
                                            break;
                                        }
                                        break;
                                    }
                                    File file5 = AbstractC3806e6.a;
                                    AbstractC3806e6.c("KILL guide not shown rom=" + str + " kills_7d=" + listB.size() + " (notifications are off)");
                                    break;
                                }
                                j4 = j4;
                            }
                        }
                    }
                }
            } catch (Throwable unused4) {
            }
        }
        return c3053bH2;
    }

    public String toString() {
        switch (this.O) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return "Arrangement#Start";
            case 29:
                return "Metadata{mIsReversedHorizontal=false, mIsReversedVertical=false, mLocation=null}";
            default:
                return super.toString();
        }
    }

    public C0378Dq v(Context context) {
        C0378Dq c0378Dq = C0378Dq.h;
        if (c0378Dq == null) {
            synchronized (this) {
                c0378Dq = C0378Dq.h;
                if (c0378Dq == null) {
                    c0378Dq = new C0378Dq(context.getApplicationContext());
                    C0378Dq.h = c0378Dq;
                }
            }
        }
        return c0378Dq;
    }

    public Ki3(int i) {
        this.O = 8;
    }
}
