package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.PowerManager;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: pD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6787pD2 {
    public final Context a;
    public final WU b;
    public final C5930m21 c;
    public volatile boolean e;
    public volatile int f;
    public volatile boolean g;
    public volatile MediaPlayer h;
    public volatile C2020Tk2 i;
    public volatile C2020Tk2 j;
    public volatile Integer k;
    public volatile boolean n;
    public final C3208br2 d = new C3208br2(new C8918xA2(this, 4));
    public final C1945Ss l = new C1945Ss(this, 3);
    public final C5715lD2 m = new C5715lD2(this);

    public C6787pD2(Context context, WU wu, C5930m21 c5930m21) {
        this.a = context;
        this.b = wu;
        this.c = c5930m21;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0307  */
    /* JADX WARN: Code duplicated, block: B:116:0x036d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0379  */
    /* JADX WARN: Code duplicated, block: B:119:0x037d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0389 A[Catch: all -> 0x03aa, TRY_LEAVE, TryCatch #5 {all -> 0x03aa, blocks: (B:122:0x0381, B:124:0x0389), top: B:183:0x0381 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x03a4 A[LOOP:1: B:123:0x0387->B:127:0x03a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:137:0x03be  */
    /* JADX WARN: Code duplicated, block: B:138:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:139:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:142:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:145:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:147:0x0406  */
    /* JADX WARN: Code duplicated, block: B:158:0x045f  */
    /* JADX WARN: Code duplicated, block: B:164:0x049c A[Catch: all -> 0x04a6, LOOP:0: B:162:0x0494->B:164:0x049c, LOOP_END, TryCatch #3 {all -> 0x04a6, blocks: (B:161:0x0487, B:162:0x0494, B:164:0x049c, B:167:0x04a8), top: B:179:0x0487 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x02f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0487 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x0381 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x03ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x03a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x012e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0137  */
    /* JADX WARN: Code duplicated, block: B:36:0x0139  */
    /* JADX WARN: Code duplicated, block: B:40:0x014e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0159  */
    /* JADX WARN: Code duplicated, block: B:47:0x016d  */
    /* JADX WARN: Code duplicated, block: B:49:0x018c  */
    /* JADX WARN: Code duplicated, block: B:52:0x019b  */
    /* JADX WARN: Code duplicated, block: B:55:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:61:0x01f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:67:0x0201  */
    /* JADX WARN: Code duplicated, block: B:68:0x0206  */
    /* JADX WARN: Code duplicated, block: B:70:0x0209 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x020d  */
    /* JADX WARN: Code duplicated, block: B:76:0x024e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x0253  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0258  */
    /* JADX WARN: Code duplicated, block: B:85:0x0299  */
    /* JADX WARN: Code duplicated, block: B:87:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:89:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:91:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:93:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:96:0x02db  */
    /* JADX WARN: Code duplicated, block: B:98:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:99:0x02f1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r0v75 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [pD2] */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r12v10, types: [android.media.AudioManager] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16, types: [android.hardware.camera2.CameraManager] */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v4, types: [PU, fU] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r1v2, types: [pD2] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v30, types: [pD2] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34, types: [pD2] */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r9v12, types: [pD2] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object, pD2] */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final Object a(C6787pD2 c6787pD2, EnumC8662wD2 enumC8662wD2, long j, InterfaceC4174fU interfaceC4174fU) {
        C5179jD2 c5179jD2;
        boolean zA;
        long j2;
        boolean z;
        EnumC8662wD2 enumC8662wD3;
        ?? r1;
        Object nu1;
        Object obj;
        ?? r0;
        Object objC;
        ?? r10;
        EnumC8662wD2 enumC8662wD4;
        long j3;
        boolean z2;
        ?? r2;
        C3306cD2 c3306cD2;
        C5179jD2 c5179jD3;
        long j4;
        int i;
        boolean zI;
        boolean z3;
        EnumC8126uD2 enumC8126uD2;
        int i2;
        int i3;
        EnumC8126uD2 enumC8126uD3;
        EnumC8126uD2 enumC8126uD4;
        EnumC8126uD2 enumC8126uD5;
        List list;
        String strF;
        int i4;
        C5179jD2 c5179jD4;
        Throwable th;
        int i5;
        C3306cD2 c3306cD3;
        ?? r5;
        ?? r9;
        EnumC8662wD2 enumC8662wD5;
        long j5;
        int size;
        EnumC8662wD2 enumC8662wD6;
        ?? r17;
        ?? r11;
        int i6;
        boolean z4;
        long j6;
        ?? r6;
        List list2;
        EnumC8126uD2 enumC8126uD6;
        int i7;
        ?? r12;
        EnumC8662wD2 enumC8662wD7;
        C5179jD2 c5179jD5;
        XU xu;
        int i8;
        EnumC8662wD2 enumC8662wD8;
        C3306cD2 c3306cD4;
        FD2 fd2E;
        int iH;
        int i9;
        Object systemService;
        ?? r13;
        Throwable th2;
        int i10;
        int i11;
        ?? r14;
        Object systemService2;
        ?? r15;
        Object nu2;
        String str;
        String[] cameraIdList;
        int length;
        int i12;
        String str2;
        String[] strArr;
        AssetFileDescriptor assetFileDescriptorOpenRawResourceFd;
        ?? r16;
        Object objH;
        int i13;
        EnumC8662wD2 enumC8662wD9;
        List list3;
        long j7;
        ?? r4;
        EnumC8126uD2 enumC8126uD7;
        ?? r18;
        FD2 fd2E2;
        ED2 ed2;
        ArrayList arrayList;
        C6787pD2 c6787pD3 = c6787pD2;
        EnumC8662wD2 enumC8662wD10 = enumC8662wD2;
        c6787pD2.getClass();
        if (interfaceC4174fU instanceof C5179jD2) {
            c5179jD2 = (C5179jD2) interfaceC4174fU;
            int i14 = c5179jD2.d0;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c5179jD2.d0 = i14 - Integer.MIN_VALUE;
            } else {
                c5179jD2 = new C5179jD2(c6787pD3, interfaceC4174fU);
            }
        } else {
            c5179jD2 = new C5179jD2(c6787pD3, interfaceC4174fU);
        }
        Object objF = c5179jD2.b0;
        XU xu2 = XU.O;
        switch (c5179jD2.d0) {
            case 0:
                Gg3.i(objF);
                zA = c6787pD2.e().a();
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("TOUCHGUARD trip " + enumC8662wD10.O + " god=" + zA);
                if (c6787pD2.e().b.getBoolean("relock", true)) {
                    c5179jD2.R = c6787pD3;
                    c5179jD2.S = enumC8662wD10;
                    j2 = j;
                    c5179jD2.W = j2;
                    c5179jD2.X = zA;
                    c5179jD2.d0 = 1;
                    if (c6787pD3.h(c5179jD2) == xu2) {
                        return xu2;
                    }
                } else {
                    j2 = j;
                }
                z = zA;
                enumC8662wD3 = enumC8662wD10;
                r1 = c6787pD3;
                if (!z) {
                    try {
                        nu1 = Boolean.valueOf(C0835Ia0.b.m(r1.a).a.getBoolean("touch_guard_face", false));
                    } catch (Throwable th3) {
                        nu1 = new NU1(th3);
                    }
                    obj = Boolean.FALSE;
                    if (nu1 instanceof NU1) {
                        nu1 = obj;
                    }
                    if (((Boolean) nu1).booleanValue()) {
                        r0 = 1;
                    } else {
                        r0 = 0;
                    }
                    break;
                } else {
                    r0 = 0;
                }
                c5179jD2.R = r1;
                c5179jD2.S = enumC8662wD3;
                c5179jD2.W = j2;
                c5179jD2.X = z;
                c5179jD2.Y = r0;
                c5179jD2.d0 = 2;
                objC = r1.c(r0, c5179jD2);
                if (objC == xu2) {
                    return xu2;
                }
                r10 = r1;
                enumC8662wD4 = enumC8662wD3;
                j3 = j2;
                z2 = z;
                objF = objC;
                r2 = r0;
                c3306cD2 = (C3306cD2) objF;
                if (c3306cD2.e) {
                    c5179jD2.R = null;
                    c5179jD2.S = null;
                    c5179jD2.d0 = 3;
                    if (r10.i(c3306cD2, c5179jD2) == xu2) {
                        return xu2;
                    }
                    return UG2.a;
                }
                FD2 fd2E3 = r10.e();
                C8930xD2 c8930xD2 = C8930xD2.a;
                SharedPreferences sharedPreferences = fd2E3.b;
                int i15 = sharedPreferences.getInt("strike", 0);
                c5179jD3 = c5179jD2;
                j4 = fd2E3.b.getLong("last_trip", 0L);
                if (j4 > 0 || j3 - j4 > 600000) {
                    i = 1;
                } else {
                    i = i15 + 1;
                }
                sharedPreferences.edit().putInt("strike", i).putLong("last_trip", j3).putInt("since_armed", fd2E3.b.getInt("since_armed", 0) + 1).apply();
                C8930xD2 c8930xD3 = C8930xD2.a;
                zI = r10.e().i();
                z3 = r10.e().b.getBoolean("warn_first", true);
                boolean z5 = r10.e().b.getBoolean("alert_contacts", false);
                enumC8126uD2 = EnumC8126uD2.Q;
                EnumC8126uD2 enumC8126uD8 = EnumC8126uD2.R;
                if (!z2) {
                    if (zI) {
                        enumC8126uD5 = EnumC8126uD2.O;
                    } else {
                        if (z3) {
                            i3 = i;
                            i2 = 1;
                        } else {
                            i2 = 1;
                            i3 = i + 1;
                        }
                        if (i3 <= i2) {
                            enumC8126uD3 = EnumC8126uD2.P;
                        } else if (i3 >= 3 || !z5) {
                            enumC8126uD3 = enumC8126uD2;
                        } else {
                            enumC8126uD3 = enumC8126uD8;
                        }
                        enumC8126uD4 = enumC8126uD3;
                    }
                    File file2 = AbstractC3806e6.a;
                    AbstractC3806e6.c("TOUCHGUARD strike=" + i + " stage=" + enumC8126uD4 + " faces=" + c3306cD2.b.size() + "+" + c3306cD2.c);
                    list = c3306cD2.a;
                    strF = C8930xD2.f(c3306cD2.c, c3306cD2.b);
                    if (enumC8126uD4 != enumC8126uD2 || enumC8126uD4 == enumC8126uD8) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                    if (enumC8126uD4 != EnumC8126uD2.O) {
                        size = list.size();
                        c5179jD3.R = r10;
                        c5179jD3.S = enumC8662wD4;
                        c5179jD3.T = c3306cD2;
                        c5179jD3.U = enumC8126uD4;
                        c5179jD3.V = list;
                        c5179jD3.W = j3;
                        c5179jD3.Y = r2;
                        c5179jD3.Z = i;
                        c5179jD3.a0 = i4;
                        c5179jD3.d0 = 4;
                        c5179jD4 = c5179jD3;
                        enumC8662wD6 = enumC8662wD4;
                        i5 = 4;
                        r17 = r10;
                        r11 = i4;
                        i6 = i4;
                        z4 = z2;
                        j6 = j3;
                        th = null;
                        if (r10.b(enumC8662wD4, i, size, enumC8126uD4, r11, z4, strF, c5179jD4) == xu2) {
                            return xu2;
                        }
                        c3306cD3 = c3306cD2;
                        r6 = r2;
                        list2 = list;
                        enumC8126uD6 = enumC8126uD4;
                        i7 = i6;
                        r12 = r17;
                        enumC8662wD7 = enumC8662wD6;
                        j5 = j6;
                        i4 = i7;
                        list = list2;
                        enumC8126uD4 = enumC8126uD6;
                        r9 = r12;
                        enumC8662wD5 = enumC8662wD7;
                        r5 = r6;
                    } else {
                        EnumC8662wD2 enumC8662wD11 = enumC8662wD4;
                        c5179jD4 = c5179jD3;
                        th = null;
                        i5 = 4;
                        ?? r19 = r10;
                        c3306cD3 = c3306cD2;
                        r5 = r2;
                        r9 = r19;
                        enumC8662wD5 = enumC8662wD11;
                        j5 = j3;
                    }
                    if (i4 != 0) {
                        fd2E = r9.e();
                        if (fd2E.a()) {
                            iH = 7;
                        } else {
                            iH = fd2E.h();
                        }
                        i9 = iH;
                        if (i9 <= 0) {
                            xu2 = xu2;
                        } else {
                            r9.j();
                            r9.n = true;
                            systemService = r9.a.getSystemService("audio");
                            if (systemService instanceof AudioManager) {
                                r13 = (AudioManager) systemService;
                            } else {
                                r13 = th;
                            }
                            if (r13 != 0) {
                                try {
                                    r9.k = Integer.valueOf(r13.getStreamVolume(i5));
                                    r13.setStreamVolume(i5, r13.getStreamMaxVolume(i5), 0);
                                } catch (Exception unused) {
                                }
                            }
                            MediaPlayer mediaPlayer = new MediaPlayer();
                            assetFileDescriptorOpenRawResourceFd = r9.a.getResources().openRawResourceFd(R.raw.siren);
                            try {
                                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                                AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, th);
                                mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(i5).setContentType(i5).build());
                                mediaPlayer.setLooping(true);
                                mediaPlayer.setOnPreparedListener(new C0765Hi2(mediaPlayer, 1));
                                mediaPlayer.prepareAsync();
                                r9.h = mediaPlayer;
                                if (r9.e().b.getBoolean("torch", true)) {
                                    systemService2 = r9.a.getSystemService("camera");
                                    if (systemService2 instanceof CameraManager) {
                                        r15 = (CameraManager) systemService2;
                                    } else {
                                        r15 = th;
                                    }
                                    if (r15 == 0) {
                                        th2 = th;
                                        i10 = 3;
                                    } else {
                                        try {
                                            cameraIdList = r15.getCameraIdList();
                                            length = cameraIdList.length;
                                            i12 = 0;
                                            while (true) {
                                                if (i12 < length) {
                                                    str2 = cameraIdList[i12];
                                                    strArr = cameraIdList;
                                                    if (AbstractC2894ag3.b(r15.getCameraCharacteristics(str2).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                                                        nu2 = str2;
                                                    } else {
                                                        i12++;
                                                        cameraIdList = strArr;
                                                    }
                                                } else {
                                                    nu2 = null;
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            nu2 = new NU1(th4);
                                        }
                                        if (nu2 instanceof NU1) {
                                            nu2 = null;
                                        }
                                        str = (String) nu2;
                                        if (str == null) {
                                            i10 = 3;
                                            th2 = null;
                                        } else {
                                            r9.n = true;
                                            WU wu = r9.b;
                                            r14 = 0;
                                            C6519oD2 c6519oD2 = new C6519oD2(r15, str, null);
                                            xu2 = xu2;
                                            i10 = 3;
                                            i11 = 0;
                                            r9.j = AbstractC5030if3.f(wu, null, 0, c6519oD2, 3);
                                        }
                                    }
                                    i11 = 0;
                                    r14 = th2;
                                } else {
                                    th2 = th;
                                    i10 = 3;
                                    i11 = 0;
                                    r14 = th2;
                                }
                                r9.i = AbstractC5030if3.f(r9.b, r14, i11, new C6251nD2(i9, r9, r14), i10);
                            } catch (Throwable th5) {
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, th5);
                                    throw th6;
                                }
                            }
                        }
                    } else {
                        xu2 = xu2;
                    }
                    if (enumC8126uD4 == EnumC8126uD2.R) {
                        r9.getClass();
                        AbstractC5030if3.f(r9.b, AbstractC5651l00.b, 0, new C3574dD2(r9, null), 2);
                    }
                    if (r5 == 0 || !(!c3306cD3.a.isEmpty())) {
                        c5179jD5 = c5179jD4;
                        xu = xu2;
                        i8 = i;
                        enumC8662wD8 = enumC8662wD5;
                        c3306cD4 = c3306cD3;
                        r16 = r9;
                        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                        C5447kD2 c5447kD2 = new C5447kD2(r16, null);
                        c5179jD5.R = r16;
                        c5179jD5.S = enumC8662wD8;
                        c5179jD5.T = c3306cD4;
                        c5179jD5.U = enumC8126uD4;
                        c5179jD5.V = list;
                        c5179jD5.W = j5;
                        c5179jD5.Y = i8;
                        c5179jD5.d0 = 6;
                        objH = AbstractC5030if3.h(executorC8203uX, c5447kD2, c5179jD5);
                        if (objH != xu) {
                            i13 = i8;
                            enumC8662wD9 = enumC8662wD8;
                            list3 = list;
                            j7 = j5;
                            r4 = r16;
                            enumC8126uD7 = enumC8126uD4;
                            objF = objH;
                            fd2E2 = r4.e();
                            ed2 = new ED2(j7, enumC8662wD9, i13, enumC8126uD7, list3, (String) objF, AbstractC6552oM.C(c3306cD4.b), c3306cD4.c);
                            synchronized (FD2.d) {
                                try {
                                    arrayList = new ArrayList(fd2E2.d());
                                    arrayList.add(0, ed2);
                                    while (arrayList.size() > 60) {
                                        arrayList.remove(arrayList.size() - 1);
                                    }
                                    fd2E2.k(arrayList);
                                } catch (Throwable th7) {
                                    throw th7;
                                }
                            }
                            return UG2.a;
                        }
                    } else {
                        c5179jD5 = c5179jD4;
                        c5179jD5.R = r9;
                        c5179jD5.S = enumC8662wD5;
                        c5179jD5.T = enumC8126uD4;
                        c5179jD5.U = list;
                        c5179jD5.V = null;
                        c5179jD5.W = j5;
                        c5179jD5.Y = i;
                        c5179jD5.d0 = 5;
                        objF = r9.f(c3306cD3, c5179jD5);
                        xu = xu2;
                        if (objF != xu) {
                            i8 = i;
                            r18 = r9;
                            EnumC8662wD2 enumC8662wD12 = enumC8662wD5;
                            c3306cD4 = (C3306cD2) objF;
                            enumC8662wD8 = enumC8662wD12;
                            r16 = r18;
                            ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                            C5447kD2 c5447kD3 = new C5447kD2(r16, null);
                            c5179jD5.R = r16;
                            c5179jD5.S = enumC8662wD8;
                            c5179jD5.T = c3306cD4;
                            c5179jD5.U = enumC8126uD4;
                            c5179jD5.V = list;
                            c5179jD5.W = j5;
                            c5179jD5.Y = i8;
                            c5179jD5.d0 = 6;
                            objH = AbstractC5030if3.h(executorC8203uX2, c5447kD3, c5179jD5);
                            if (objH != xu) {
                                i13 = i8;
                                enumC8662wD9 = enumC8662wD8;
                                list3 = list;
                                j7 = j5;
                                r4 = r16;
                                enumC8126uD7 = enumC8126uD4;
                                objF = objH;
                                fd2E2 = r4.e();
                                ed2 = new ED2(j7, enumC8662wD9, i13, enumC8126uD7, list3, (String) objF, AbstractC6552oM.C(c3306cD4.b), c3306cD4.c);
                                synchronized (FD2.d) {
                                    arrayList = new ArrayList(fd2E2.d());
                                    arrayList.add(0, ed2);
                                    while (arrayList.size() > 60) {
                                        arrayList.remove(arrayList.size() - 1);
                                    }
                                    fd2E2.k(arrayList);
                                    return UG2.a;
                                }
                            }
                        }
                    }
                    return xu;
                }
                if (i >= 3 || !z5) {
                    enumC8126uD5 = enumC8126uD2;
                } else {
                    enumC8126uD5 = enumC8126uD8;
                }
                enumC8126uD4 = enumC8126uD5;
                File file3 = AbstractC3806e6.a;
                AbstractC3806e6.c("TOUCHGUARD strike=" + i + " stage=" + enumC8126uD4 + " faces=" + c3306cD2.b.size() + "+" + c3306cD2.c);
                list = c3306cD2.a;
                strF = C8930xD2.f(c3306cD2.c, c3306cD2.b);
                if (enumC8126uD4 != enumC8126uD2) {
                    i4 = 1;
                } else {
                    i4 = 1;
                }
                if (enumC8126uD4 != EnumC8126uD2.O) {
                    size = list.size();
                    c5179jD3.R = r10;
                    c5179jD3.S = enumC8662wD4;
                    c5179jD3.T = c3306cD2;
                    c5179jD3.U = enumC8126uD4;
                    c5179jD3.V = list;
                    c5179jD3.W = j3;
                    c5179jD3.Y = r2;
                    c5179jD3.Z = i;
                    c5179jD3.a0 = i4;
                    c5179jD3.d0 = 4;
                    c5179jD4 = c5179jD3;
                    enumC8662wD6 = enumC8662wD4;
                    i5 = 4;
                    r17 = r10;
                    r11 = i4;
                    i6 = i4;
                    z4 = z2;
                    j6 = j3;
                    th = null;
                    if (r10.b(enumC8662wD4, i, size, enumC8126uD4, r11, z4, strF, c5179jD4) == xu2) {
                        return xu2;
                    }
                    c3306cD3 = c3306cD2;
                    r6 = r2;
                    list2 = list;
                    enumC8126uD6 = enumC8126uD4;
                    i7 = i6;
                    r12 = r17;
                    enumC8662wD7 = enumC8662wD6;
                    j5 = j6;
                    i4 = i7;
                    list = list2;
                    enumC8126uD4 = enumC8126uD6;
                    r9 = r12;
                    enumC8662wD5 = enumC8662wD7;
                    r5 = r6;
                } else {
                    EnumC8662wD2 enumC8662wD13 = enumC8662wD4;
                    c5179jD4 = c5179jD3;
                    th = null;
                    i5 = 4;
                    ?? r110 = r10;
                    c3306cD3 = c3306cD2;
                    r5 = r2;
                    r9 = r110;
                    enumC8662wD5 = enumC8662wD13;
                    j5 = j3;
                }
                if (i4 != 0) {
                    fd2E = r9.e();
                    if (fd2E.a()) {
                        iH = 7;
                    } else {
                        iH = fd2E.h();
                    }
                    i9 = iH;
                    if (i9 <= 0) {
                        xu2 = xu2;
                    } else {
                        r9.j();
                        r9.n = true;
                        systemService = r9.a.getSystemService("audio");
                        if (systemService instanceof AudioManager) {
                            r13 = (AudioManager) systemService;
                        } else {
                            r13 = th;
                        }
                        if (r13 != 0) {
                            r9.k = Integer.valueOf(r13.getStreamVolume(i5));
                            r13.setStreamVolume(i5, r13.getStreamMaxVolume(i5), 0);
                        }
                        MediaPlayer mediaPlayer2 = new MediaPlayer();
                        assetFileDescriptorOpenRawResourceFd = r9.a.getResources().openRawResourceFd(R.raw.siren);
                        mediaPlayer2.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                        AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, th);
                        mediaPlayer2.setAudioAttributes(new AudioAttributes.Builder().setUsage(i5).setContentType(i5).build());
                        mediaPlayer2.setLooping(true);
                        mediaPlayer2.setOnPreparedListener(new C0765Hi2(mediaPlayer2, 1));
                        mediaPlayer2.prepareAsync();
                        r9.h = mediaPlayer2;
                        if (r9.e().b.getBoolean("torch", true)) {
                            systemService2 = r9.a.getSystemService("camera");
                            if (systemService2 instanceof CameraManager) {
                                r15 = (CameraManager) systemService2;
                            } else {
                                r15 = th;
                            }
                            if (r15 == 0) {
                                th2 = th;
                                i10 = 3;
                            } else {
                                cameraIdList = r15.getCameraIdList();
                                length = cameraIdList.length;
                                i12 = 0;
                                while (true) {
                                    if (i12 < length) {
                                        str2 = cameraIdList[i12];
                                        strArr = cameraIdList;
                                        if (AbstractC2894ag3.b(r15.getCameraCharacteristics(str2).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                                            nu2 = str2;
                                        } else {
                                            i12++;
                                            cameraIdList = strArr;
                                        }
                                    } else {
                                        nu2 = null;
                                    }
                                }
                                if (nu2 instanceof NU1) {
                                    nu2 = null;
                                }
                                str = (String) nu2;
                                if (str == null) {
                                    i10 = 3;
                                    th2 = null;
                                } else {
                                    r9.n = true;
                                    WU wu2 = r9.b;
                                    r14 = 0;
                                    C6519oD2 c6519oD3 = new C6519oD2(r15, str, null);
                                    xu2 = xu2;
                                    i10 = 3;
                                    i11 = 0;
                                    r9.j = AbstractC5030if3.f(wu2, null, 0, c6519oD3, 3);
                                }
                            }
                            i11 = 0;
                            r14 = th2;
                        } else {
                            th2 = th;
                            i10 = 3;
                            i11 = 0;
                            r14 = th2;
                        }
                        r9.i = AbstractC5030if3.f(r9.b, r14, i11, new C6251nD2(i9, r9, r14), i10);
                    }
                } else {
                    xu2 = xu2;
                }
                if (enumC8126uD4 == EnumC8126uD2.R) {
                    r9.getClass();
                    AbstractC5030if3.f(r9.b, AbstractC5651l00.b, 0, new C3574dD2(r9, null), 2);
                }
                if (r5 == 0) {
                }
                c5179jD5 = c5179jD4;
                xu = xu2;
                i8 = i;
                enumC8662wD8 = enumC8662wD5;
                c3306cD4 = c3306cD3;
                r16 = r9;
                ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
                C5447kD2 c5447kD4 = new C5447kD2(r16, null);
                c5179jD5.R = r16;
                c5179jD5.S = enumC8662wD8;
                c5179jD5.T = c3306cD4;
                c5179jD5.U = enumC8126uD4;
                c5179jD5.V = list;
                c5179jD5.W = j5;
                c5179jD5.Y = i8;
                c5179jD5.d0 = 6;
                objH = AbstractC5030if3.h(executorC8203uX3, c5447kD4, c5179jD5);
                if (objH != xu) {
                    i13 = i8;
                    enumC8662wD9 = enumC8662wD8;
                    list3 = list;
                    j7 = j5;
                    r4 = r16;
                    enumC8126uD7 = enumC8126uD4;
                    objF = objH;
                    fd2E2 = r4.e();
                    ed2 = new ED2(j7, enumC8662wD9, i13, enumC8126uD7, list3, (String) objF, AbstractC6552oM.C(c3306cD4.b), c3306cD4.c);
                    synchronized (FD2.d) {
                        arrayList = new ArrayList(fd2E2.d());
                        arrayList.add(0, ed2);
                        while (arrayList.size() > 60) {
                            arrayList.remove(arrayList.size() - 1);
                        }
                        fd2E2.k(arrayList);
                        return UG2.a;
                    }
                }
                return xu;
            case 1:
                boolean z6 = c5179jD2.X;
                j2 = c5179jD2.W;
                enumC8662wD10 = c5179jD2.S;
                C6787pD2 c6787pD4 = c5179jD2.R;
                Gg3.i(objF);
                zA = z6;
                c6787pD3 = c6787pD4;
                z = zA;
                enumC8662wD3 = enumC8662wD10;
                r1 = c6787pD3;
                if (!z) {
                    nu1 = Boolean.valueOf(C0835Ia0.b.m(r1.a).a.getBoolean("touch_guard_face", false));
                    obj = Boolean.FALSE;
                    if (nu1 instanceof NU1) {
                        nu1 = obj;
                    }
                    if (((Boolean) nu1).booleanValue()) {
                        r0 = 1;
                    } else {
                        r0 = 0;
                    }
                } else {
                    r0 = 0;
                }
                c5179jD2.R = r1;
                c5179jD2.S = enumC8662wD3;
                c5179jD2.W = j2;
                c5179jD2.X = z;
                c5179jD2.Y = r0;
                c5179jD2.d0 = 2;
                objC = r1.c(r0, c5179jD2);
                if (objC == xu2) {
                    return xu2;
                }
                r10 = r1;
                enumC8662wD4 = enumC8662wD3;
                j3 = j2;
                z2 = z;
                objF = objC;
                r2 = r0;
                c3306cD2 = (C3306cD2) objF;
                if (c3306cD2.e) {
                    c5179jD2.R = null;
                    c5179jD2.S = null;
                    c5179jD2.d0 = 3;
                    if (r10.i(c3306cD2, c5179jD2) == xu2) {
                        return xu2;
                    }
                    return UG2.a;
                }
                FD2 fd2E4 = r10.e();
                C8930xD2 c8930xD4 = C8930xD2.a;
                SharedPreferences sharedPreferences2 = fd2E4.b;
                int i16 = sharedPreferences2.getInt("strike", 0);
                c5179jD3 = c5179jD2;
                j4 = fd2E4.b.getLong("last_trip", 0L);
                if (j4 > 0) {
                    i = 1;
                } else {
                    i = 1;
                }
                sharedPreferences2.edit().putInt("strike", i).putLong("last_trip", j3).putInt("since_armed", fd2E4.b.getInt("since_armed", 0) + 1).apply();
                C8930xD2 c8930xD5 = C8930xD2.a;
                zI = r10.e().i();
                z3 = r10.e().b.getBoolean("warn_first", true);
                boolean z7 = r10.e().b.getBoolean("alert_contacts", false);
                enumC8126uD2 = EnumC8126uD2.Q;
                EnumC8126uD2 enumC8126uD9 = EnumC8126uD2.R;
                if (!z2) {
                    if (zI) {
                        enumC8126uD5 = EnumC8126uD2.O;
                    } else {
                        if (z3) {
                            i3 = i;
                            i2 = 1;
                        } else {
                            i2 = 1;
                            i3 = i + 1;
                        }
                        if (i3 <= i2) {
                            enumC8126uD3 = EnumC8126uD2.P;
                        } else if (i3 >= 3) {
                            enumC8126uD3 = enumC8126uD2;
                        } else {
                            enumC8126uD3 = enumC8126uD2;
                        }
                        enumC8126uD4 = enumC8126uD3;
                    }
                    File file4 = AbstractC3806e6.a;
                    AbstractC3806e6.c("TOUCHGUARD strike=" + i + " stage=" + enumC8126uD4 + " faces=" + c3306cD2.b.size() + "+" + c3306cD2.c);
                    list = c3306cD2.a;
                    strF = C8930xD2.f(c3306cD2.c, c3306cD2.b);
                    if (enumC8126uD4 != enumC8126uD2) {
                        i4 = 1;
                    } else {
                        i4 = 1;
                    }
                    if (enumC8126uD4 != EnumC8126uD2.O) {
                        size = list.size();
                        c5179jD3.R = r10;
                        c5179jD3.S = enumC8662wD4;
                        c5179jD3.T = c3306cD2;
                        c5179jD3.U = enumC8126uD4;
                        c5179jD3.V = list;
                        c5179jD3.W = j3;
                        c5179jD3.Y = r2;
                        c5179jD3.Z = i;
                        c5179jD3.a0 = i4;
                        c5179jD3.d0 = 4;
                        c5179jD4 = c5179jD3;
                        enumC8662wD6 = enumC8662wD4;
                        i5 = 4;
                        r17 = r10;
                        r11 = i4;
                        i6 = i4;
                        z4 = z2;
                        j6 = j3;
                        th = null;
                        if (r10.b(enumC8662wD4, i, size, enumC8126uD4, r11, z4, strF, c5179jD4) == xu2) {
                            return xu2;
                        }
                        c3306cD3 = c3306cD2;
                        r6 = r2;
                        list2 = list;
                        enumC8126uD6 = enumC8126uD4;
                        i7 = i6;
                        r12 = r17;
                        enumC8662wD7 = enumC8662wD6;
                        j5 = j6;
                        i4 = i7;
                        list = list2;
                        enumC8126uD4 = enumC8126uD6;
                        r9 = r12;
                        enumC8662wD5 = enumC8662wD7;
                        r5 = r6;
                    } else {
                        EnumC8662wD2 enumC8662wD14 = enumC8662wD4;
                        c5179jD4 = c5179jD3;
                        th = null;
                        i5 = 4;
                        ?? r111 = r10;
                        c3306cD3 = c3306cD2;
                        r5 = r2;
                        r9 = r111;
                        enumC8662wD5 = enumC8662wD14;
                        j5 = j3;
                    }
                    if (i4 != 0) {
                        fd2E = r9.e();
                        if (fd2E.a()) {
                            iH = 7;
                        } else {
                            iH = fd2E.h();
                        }
                        i9 = iH;
                        if (i9 <= 0) {
                            xu2 = xu2;
                        } else {
                            r9.j();
                            r9.n = true;
                            systemService = r9.a.getSystemService("audio");
                            if (systemService instanceof AudioManager) {
                                r13 = (AudioManager) systemService;
                            } else {
                                r13 = th;
                            }
                            if (r13 != 0) {
                                r9.k = Integer.valueOf(r13.getStreamVolume(i5));
                                r13.setStreamVolume(i5, r13.getStreamMaxVolume(i5), 0);
                            }
                            MediaPlayer mediaPlayer3 = new MediaPlayer();
                            assetFileDescriptorOpenRawResourceFd = r9.a.getResources().openRawResourceFd(R.raw.siren);
                            mediaPlayer3.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                            AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, th);
                            mediaPlayer3.setAudioAttributes(new AudioAttributes.Builder().setUsage(i5).setContentType(i5).build());
                            mediaPlayer3.setLooping(true);
                            mediaPlayer3.setOnPreparedListener(new C0765Hi2(mediaPlayer3, 1));
                            mediaPlayer3.prepareAsync();
                            r9.h = mediaPlayer3;
                            if (r9.e().b.getBoolean("torch", true)) {
                                systemService2 = r9.a.getSystemService("camera");
                                if (systemService2 instanceof CameraManager) {
                                    r15 = (CameraManager) systemService2;
                                } else {
                                    r15 = th;
                                }
                                if (r15 == 0) {
                                    th2 = th;
                                    i10 = 3;
                                } else {
                                    cameraIdList = r15.getCameraIdList();
                                    length = cameraIdList.length;
                                    i12 = 0;
                                    while (true) {
                                        if (i12 < length) {
                                            str2 = cameraIdList[i12];
                                            strArr = cameraIdList;
                                            if (AbstractC2894ag3.b(r15.getCameraCharacteristics(str2).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                                                nu2 = str2;
                                            } else {
                                                i12++;
                                                cameraIdList = strArr;
                                            }
                                        } else {
                                            nu2 = null;
                                        }
                                    }
                                    if (nu2 instanceof NU1) {
                                        nu2 = null;
                                    }
                                    str = (String) nu2;
                                    if (str == null) {
                                        i10 = 3;
                                        th2 = null;
                                    } else {
                                        r9.n = true;
                                        WU wu3 = r9.b;
                                        r14 = 0;
                                        C6519oD2 c6519oD4 = new C6519oD2(r15, str, null);
                                        xu2 = xu2;
                                        i10 = 3;
                                        i11 = 0;
                                        r9.j = AbstractC5030if3.f(wu3, null, 0, c6519oD4, 3);
                                    }
                                }
                                i11 = 0;
                                r14 = th2;
                            } else {
                                th2 = th;
                                i10 = 3;
                                i11 = 0;
                                r14 = th2;
                            }
                            r9.i = AbstractC5030if3.f(r9.b, r14, i11, new C6251nD2(i9, r9, r14), i10);
                        }
                    } else {
                        xu2 = xu2;
                    }
                    if (enumC8126uD4 == EnumC8126uD2.R) {
                        r9.getClass();
                        AbstractC5030if3.f(r9.b, AbstractC5651l00.b, 0, new C3574dD2(r9, null), 2);
                    }
                    if (r5 == 0) {
                        break;
                    }
                    c5179jD5 = c5179jD4;
                    xu = xu2;
                    i8 = i;
                    enumC8662wD8 = enumC8662wD5;
                    c3306cD4 = c3306cD3;
                    r16 = r9;
                    ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
                    C5447kD2 c5447kD5 = new C5447kD2(r16, null);
                    c5179jD5.R = r16;
                    c5179jD5.S = enumC8662wD8;
                    c5179jD5.T = c3306cD4;
                    c5179jD5.U = enumC8126uD4;
                    c5179jD5.V = list;
                    c5179jD5.W = j5;
                    c5179jD5.Y = i8;
                    c5179jD5.d0 = 6;
                    objH = AbstractC5030if3.h(executorC8203uX4, c5447kD5, c5179jD5);
                    if (objH != xu) {
                        i13 = i8;
                        enumC8662wD9 = enumC8662wD8;
                        list3 = list;
                        j7 = j5;
                        r4 = r16;
                        enumC8126uD7 = enumC8126uD4;
                        objF = objH;
                        fd2E2 = r4.e();
                        ed2 = new ED2(j7, enumC8662wD9, i13, enumC8126uD7, list3, (String) objF, AbstractC6552oM.C(c3306cD4.b), c3306cD4.c);
                        synchronized (FD2.d) {
                            arrayList = new ArrayList(fd2E2.d());
                            arrayList.add(0, ed2);
                            while (arrayList.size() > 60) {
                                arrayList.remove(arrayList.size() - 1);
                            }
                            fd2E2.k(arrayList);
                            return UG2.a;
                        }
                    }
                    return xu;
                }
                if (i >= 3) {
                    enumC8126uD5 = enumC8126uD2;
                } else {
                    enumC8126uD5 = enumC8126uD2;
                }
                enumC8126uD4 = enumC8126uD5;
                File file5 = AbstractC3806e6.a;
                AbstractC3806e6.c("TOUCHGUARD strike=" + i + " stage=" + enumC8126uD4 + " faces=" + c3306cD2.b.size() + "+" + c3306cD2.c);
                list = c3306cD2.a;
                strF = C8930xD2.f(c3306cD2.c, c3306cD2.b);
                if (enumC8126uD4 != enumC8126uD2) {
                    i4 = 1;
                } else {
                    i4 = 1;
                }
                if (enumC8126uD4 != EnumC8126uD2.O) {
                    size = list.size();
                    c5179jD3.R = r10;
                    c5179jD3.S = enumC8662wD4;
                    c5179jD3.T = c3306cD2;
                    c5179jD3.U = enumC8126uD4;
                    c5179jD3.V = list;
                    c5179jD3.W = j3;
                    c5179jD3.Y = r2;
                    c5179jD3.Z = i;
                    c5179jD3.a0 = i4;
                    c5179jD3.d0 = 4;
                    c5179jD4 = c5179jD3;
                    enumC8662wD6 = enumC8662wD4;
                    i5 = 4;
                    r17 = r10;
                    r11 = i4;
                    i6 = i4;
                    z4 = z2;
                    j6 = j3;
                    th = null;
                    if (r10.b(enumC8662wD4, i, size, enumC8126uD4, r11, z4, strF, c5179jD4) == xu2) {
                        return xu2;
                    }
                    c3306cD3 = c3306cD2;
                    r6 = r2;
                    list2 = list;
                    enumC8126uD6 = enumC8126uD4;
                    i7 = i6;
                    r12 = r17;
                    enumC8662wD7 = enumC8662wD6;
                    j5 = j6;
                    i4 = i7;
                    list = list2;
                    enumC8126uD4 = enumC8126uD6;
                    r9 = r12;
                    enumC8662wD5 = enumC8662wD7;
                    r5 = r6;
                } else {
                    EnumC8662wD2 enumC8662wD15 = enumC8662wD4;
                    c5179jD4 = c5179jD3;
                    th = null;
                    i5 = 4;
                    ?? r112 = r10;
                    c3306cD3 = c3306cD2;
                    r5 = r2;
                    r9 = r112;
                    enumC8662wD5 = enumC8662wD15;
                    j5 = j3;
                }
                if (i4 != 0) {
                    fd2E = r9.e();
                    if (fd2E.a()) {
                        iH = 7;
                    } else {
                        iH = fd2E.h();
                    }
                    i9 = iH;
                    if (i9 <= 0) {
                        xu2 = xu2;
                    } else {
                        r9.j();
                        r9.n = true;
                        systemService = r9.a.getSystemService("audio");
                        if (systemService instanceof AudioManager) {
                            r13 = (AudioManager) systemService;
                        } else {
                            r13 = th;
                        }
                        if (r13 != 0) {
                            r9.k = Integer.valueOf(r13.getStreamVolume(i5));
                            r13.setStreamVolume(i5, r13.getStreamMaxVolume(i5), 0);
                        }
                        MediaPlayer mediaPlayer4 = new MediaPlayer();
                        assetFileDescriptorOpenRawResourceFd = r9.a.getResources().openRawResourceFd(R.raw.siren);
                        mediaPlayer4.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                        AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, th);
                        mediaPlayer4.setAudioAttributes(new AudioAttributes.Builder().setUsage(i5).setContentType(i5).build());
                        mediaPlayer4.setLooping(true);
                        mediaPlayer4.setOnPreparedListener(new C0765Hi2(mediaPlayer4, 1));
                        mediaPlayer4.prepareAsync();
                        r9.h = mediaPlayer4;
                        if (r9.e().b.getBoolean("torch", true)) {
                            systemService2 = r9.a.getSystemService("camera");
                            if (systemService2 instanceof CameraManager) {
                                r15 = (CameraManager) systemService2;
                            } else {
                                r15 = th;
                            }
                            if (r15 == 0) {
                                th2 = th;
                                i10 = 3;
                            } else {
                                cameraIdList = r15.getCameraIdList();
                                length = cameraIdList.length;
                                i12 = 0;
                                while (true) {
                                    if (i12 < length) {
                                        str2 = cameraIdList[i12];
                                        strArr = cameraIdList;
                                        if (AbstractC2894ag3.b(r15.getCameraCharacteristics(str2).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                                            nu2 = str2;
                                        } else {
                                            i12++;
                                            cameraIdList = strArr;
                                        }
                                    } else {
                                        nu2 = null;
                                    }
                                }
                                if (nu2 instanceof NU1) {
                                    nu2 = null;
                                }
                                str = (String) nu2;
                                if (str == null) {
                                    i10 = 3;
                                    th2 = null;
                                } else {
                                    r9.n = true;
                                    WU wu4 = r9.b;
                                    r14 = 0;
                                    C6519oD2 c6519oD5 = new C6519oD2(r15, str, null);
                                    xu2 = xu2;
                                    i10 = 3;
                                    i11 = 0;
                                    r9.j = AbstractC5030if3.f(wu4, null, 0, c6519oD5, 3);
                                }
                            }
                            i11 = 0;
                            r14 = th2;
                        } else {
                            th2 = th;
                            i10 = 3;
                            i11 = 0;
                            r14 = th2;
                        }
                        r9.i = AbstractC5030if3.f(r9.b, r14, i11, new C6251nD2(i9, r9, r14), i10);
                    }
                } else {
                    xu2 = xu2;
                }
                if (enumC8126uD4 == EnumC8126uD2.R) {
                    r9.getClass();
                    AbstractC5030if3.f(r9.b, AbstractC5651l00.b, 0, new C3574dD2(r9, null), 2);
                }
                if (r5 == 0) {
                    break;
                }
                c5179jD5 = c5179jD4;
                xu = xu2;
                i8 = i;
                enumC8662wD8 = enumC8662wD5;
                c3306cD4 = c3306cD3;
                r16 = r9;
                ExecutorC8203uX executorC8203uX5 = AbstractC5651l00.b;
                C5447kD2 c5447kD6 = new C5447kD2(r16, null);
                c5179jD5.R = r16;
                c5179jD5.S = enumC8662wD8;
                c5179jD5.T = c3306cD4;
                c5179jD5.U = enumC8126uD4;
                c5179jD5.V = list;
                c5179jD5.W = j5;
                c5179jD5.Y = i8;
                c5179jD5.d0 = 6;
                objH = AbstractC5030if3.h(executorC8203uX5, c5447kD6, c5179jD5);
                if (objH != xu) {
                    i13 = i8;
                    enumC8662wD9 = enumC8662wD8;
                    list3 = list;
                    j7 = j5;
                    r4 = r16;
                    enumC8126uD7 = enumC8126uD4;
                    objF = objH;
                    fd2E2 = r4.e();
                    ed2 = new ED2(j7, enumC8662wD9, i13, enumC8126uD7, list3, (String) objF, AbstractC6552oM.C(c3306cD4.b), c3306cD4.c);
                    synchronized (FD2.d) {
                        arrayList = new ArrayList(fd2E2.d());
                        arrayList.add(0, ed2);
                        while (arrayList.size() > 60) {
                            arrayList.remove(arrayList.size() - 1);
                        }
                        fd2E2.k(arrayList);
                        return UG2.a;
                    }
                }
                return xu;
            case 2:
                int i17 = c5179jD2.Y;
                z2 = c5179jD2.X;
                long j8 = c5179jD2.W;
                EnumC8662wD2 enumC8662wD16 = c5179jD2.S;
                C6787pD2 c6787pD5 = c5179jD2.R;
                Gg3.i(objF);
                j3 = j8;
                enumC8662wD4 = enumC8662wD16;
                r10 = c6787pD5;
                r2 = i17;
                c3306cD2 = (C3306cD2) objF;
                if (c3306cD2.e) {
                    c5179jD2.R = null;
                    c5179jD2.S = null;
                    c5179jD2.d0 = 3;
                    if (r10.i(c3306cD2, c5179jD2) == xu2) {
                        return xu2;
                    }
                    return UG2.a;
                }
                FD2 fd2E5 = r10.e();
                C8930xD2 c8930xD6 = C8930xD2.a;
                SharedPreferences sharedPreferences3 = fd2E5.b;
                int i18 = sharedPreferences3.getInt("strike", 0);
                c5179jD3 = c5179jD2;
                j4 = fd2E5.b.getLong("last_trip", 0L);
                if (j4 > 0) {
                    i = 1;
                } else {
                    i = 1;
                }
                sharedPreferences3.edit().putInt("strike", i).putLong("last_trip", j3).putInt("since_armed", fd2E5.b.getInt("since_armed", 0) + 1).apply();
                C8930xD2 c8930xD7 = C8930xD2.a;
                zI = r10.e().i();
                z3 = r10.e().b.getBoolean("warn_first", true);
                boolean z8 = r10.e().b.getBoolean("alert_contacts", false);
                enumC8126uD2 = EnumC8126uD2.Q;
                EnumC8126uD2 enumC8126uD10 = EnumC8126uD2.R;
                if (!z2) {
                    if (zI) {
                        enumC8126uD5 = EnumC8126uD2.O;
                    } else {
                        if (z3) {
                            i3 = i;
                            i2 = 1;
                        } else {
                            i2 = 1;
                            i3 = i + 1;
                        }
                        if (i3 <= i2) {
                            enumC8126uD3 = EnumC8126uD2.P;
                        } else if (i3 >= 3) {
                            enumC8126uD3 = enumC8126uD2;
                        } else {
                            enumC8126uD3 = enumC8126uD2;
                        }
                        enumC8126uD4 = enumC8126uD3;
                    }
                    File file6 = AbstractC3806e6.a;
                    AbstractC3806e6.c("TOUCHGUARD strike=" + i + " stage=" + enumC8126uD4 + " faces=" + c3306cD2.b.size() + "+" + c3306cD2.c);
                    list = c3306cD2.a;
                    strF = C8930xD2.f(c3306cD2.c, c3306cD2.b);
                    if (enumC8126uD4 != enumC8126uD2) {
                        i4 = 1;
                    } else {
                        i4 = 1;
                    }
                    if (enumC8126uD4 != EnumC8126uD2.O) {
                        size = list.size();
                        c5179jD3.R = r10;
                        c5179jD3.S = enumC8662wD4;
                        c5179jD3.T = c3306cD2;
                        c5179jD3.U = enumC8126uD4;
                        c5179jD3.V = list;
                        c5179jD3.W = j3;
                        c5179jD3.Y = r2;
                        c5179jD3.Z = i;
                        c5179jD3.a0 = i4;
                        c5179jD3.d0 = 4;
                        c5179jD4 = c5179jD3;
                        enumC8662wD6 = enumC8662wD4;
                        i5 = 4;
                        r17 = r10;
                        r11 = i4;
                        i6 = i4;
                        z4 = z2;
                        j6 = j3;
                        th = null;
                        if (r10.b(enumC8662wD4, i, size, enumC8126uD4, r11, z4, strF, c5179jD4) == xu2) {
                            return xu2;
                        }
                        c3306cD3 = c3306cD2;
                        r6 = r2;
                        list2 = list;
                        enumC8126uD6 = enumC8126uD4;
                        i7 = i6;
                        r12 = r17;
                        enumC8662wD7 = enumC8662wD6;
                        j5 = j6;
                        i4 = i7;
                        list = list2;
                        enumC8126uD4 = enumC8126uD6;
                        r9 = r12;
                        enumC8662wD5 = enumC8662wD7;
                        r5 = r6;
                    } else {
                        EnumC8662wD2 enumC8662wD17 = enumC8662wD4;
                        c5179jD4 = c5179jD3;
                        th = null;
                        i5 = 4;
                        ?? r113 = r10;
                        c3306cD3 = c3306cD2;
                        r5 = r2;
                        r9 = r113;
                        enumC8662wD5 = enumC8662wD17;
                        j5 = j3;
                    }
                    if (i4 != 0) {
                        fd2E = r9.e();
                        if (fd2E.a()) {
                            iH = 7;
                        } else {
                            iH = fd2E.h();
                        }
                        i9 = iH;
                        if (i9 <= 0) {
                            xu2 = xu2;
                        } else {
                            r9.j();
                            r9.n = true;
                            systemService = r9.a.getSystemService("audio");
                            if (systemService instanceof AudioManager) {
                                r13 = (AudioManager) systemService;
                            } else {
                                r13 = th;
                            }
                            if (r13 != 0) {
                                r9.k = Integer.valueOf(r13.getStreamVolume(i5));
                                r13.setStreamVolume(i5, r13.getStreamMaxVolume(i5), 0);
                            }
                            MediaPlayer mediaPlayer5 = new MediaPlayer();
                            assetFileDescriptorOpenRawResourceFd = r9.a.getResources().openRawResourceFd(R.raw.siren);
                            mediaPlayer5.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                            AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, th);
                            mediaPlayer5.setAudioAttributes(new AudioAttributes.Builder().setUsage(i5).setContentType(i5).build());
                            mediaPlayer5.setLooping(true);
                            mediaPlayer5.setOnPreparedListener(new C0765Hi2(mediaPlayer5, 1));
                            mediaPlayer5.prepareAsync();
                            r9.h = mediaPlayer5;
                            if (r9.e().b.getBoolean("torch", true)) {
                                systemService2 = r9.a.getSystemService("camera");
                                if (systemService2 instanceof CameraManager) {
                                    r15 = (CameraManager) systemService2;
                                } else {
                                    r15 = th;
                                }
                                if (r15 == 0) {
                                    th2 = th;
                                    i10 = 3;
                                } else {
                                    cameraIdList = r15.getCameraIdList();
                                    length = cameraIdList.length;
                                    i12 = 0;
                                    while (true) {
                                        if (i12 < length) {
                                            str2 = cameraIdList[i12];
                                            strArr = cameraIdList;
                                            if (AbstractC2894ag3.b(r15.getCameraCharacteristics(str2).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                                                nu2 = str2;
                                            } else {
                                                i12++;
                                                cameraIdList = strArr;
                                            }
                                        } else {
                                            nu2 = null;
                                        }
                                    }
                                    if (nu2 instanceof NU1) {
                                        nu2 = null;
                                    }
                                    str = (String) nu2;
                                    if (str == null) {
                                        i10 = 3;
                                        th2 = null;
                                    } else {
                                        r9.n = true;
                                        WU wu5 = r9.b;
                                        r14 = 0;
                                        C6519oD2 c6519oD6 = new C6519oD2(r15, str, null);
                                        xu2 = xu2;
                                        i10 = 3;
                                        i11 = 0;
                                        r9.j = AbstractC5030if3.f(wu5, null, 0, c6519oD6, 3);
                                    }
                                }
                                i11 = 0;
                                r14 = th2;
                            } else {
                                th2 = th;
                                i10 = 3;
                                i11 = 0;
                                r14 = th2;
                            }
                            r9.i = AbstractC5030if3.f(r9.b, r14, i11, new C6251nD2(i9, r9, r14), i10);
                        }
                    } else {
                        xu2 = xu2;
                    }
                    if (enumC8126uD4 == EnumC8126uD2.R) {
                        r9.getClass();
                        AbstractC5030if3.f(r9.b, AbstractC5651l00.b, 0, new C3574dD2(r9, null), 2);
                    }
                    if (r5 == 0) {
                        break;
                    }
                    c5179jD5 = c5179jD4;
                    xu = xu2;
                    i8 = i;
                    enumC8662wD8 = enumC8662wD5;
                    c3306cD4 = c3306cD3;
                    r16 = r9;
                    ExecutorC8203uX executorC8203uX6 = AbstractC5651l00.b;
                    C5447kD2 c5447kD7 = new C5447kD2(r16, null);
                    c5179jD5.R = r16;
                    c5179jD5.S = enumC8662wD8;
                    c5179jD5.T = c3306cD4;
                    c5179jD5.U = enumC8126uD4;
                    c5179jD5.V = list;
                    c5179jD5.W = j5;
                    c5179jD5.Y = i8;
                    c5179jD5.d0 = 6;
                    objH = AbstractC5030if3.h(executorC8203uX6, c5447kD7, c5179jD5);
                    if (objH != xu) {
                        i13 = i8;
                        enumC8662wD9 = enumC8662wD8;
                        list3 = list;
                        j7 = j5;
                        r4 = r16;
                        enumC8126uD7 = enumC8126uD4;
                        objF = objH;
                        fd2E2 = r4.e();
                        ed2 = new ED2(j7, enumC8662wD9, i13, enumC8126uD7, list3, (String) objF, AbstractC6552oM.C(c3306cD4.b), c3306cD4.c);
                        synchronized (FD2.d) {
                            arrayList = new ArrayList(fd2E2.d());
                            arrayList.add(0, ed2);
                            while (arrayList.size() > 60) {
                                arrayList.remove(arrayList.size() - 1);
                            }
                            fd2E2.k(arrayList);
                            return UG2.a;
                        }
                    }
                    return xu;
                }
                if (i >= 3) {
                    enumC8126uD5 = enumC8126uD2;
                } else {
                    enumC8126uD5 = enumC8126uD2;
                }
                enumC8126uD4 = enumC8126uD5;
                File file7 = AbstractC3806e6.a;
                AbstractC3806e6.c("TOUCHGUARD strike=" + i + " stage=" + enumC8126uD4 + " faces=" + c3306cD2.b.size() + "+" + c3306cD2.c);
                list = c3306cD2.a;
                strF = C8930xD2.f(c3306cD2.c, c3306cD2.b);
                if (enumC8126uD4 != enumC8126uD2) {
                    i4 = 1;
                } else {
                    i4 = 1;
                }
                if (enumC8126uD4 != EnumC8126uD2.O) {
                    size = list.size();
                    c5179jD3.R = r10;
                    c5179jD3.S = enumC8662wD4;
                    c5179jD3.T = c3306cD2;
                    c5179jD3.U = enumC8126uD4;
                    c5179jD3.V = list;
                    c5179jD3.W = j3;
                    c5179jD3.Y = r2;
                    c5179jD3.Z = i;
                    c5179jD3.a0 = i4;
                    c5179jD3.d0 = 4;
                    c5179jD4 = c5179jD3;
                    enumC8662wD6 = enumC8662wD4;
                    i5 = 4;
                    r17 = r10;
                    r11 = i4;
                    i6 = i4;
                    z4 = z2;
                    j6 = j3;
                    th = null;
                    if (r10.b(enumC8662wD4, i, size, enumC8126uD4, r11, z4, strF, c5179jD4) == xu2) {
                        return xu2;
                    }
                    c3306cD3 = c3306cD2;
                    r6 = r2;
                    list2 = list;
                    enumC8126uD6 = enumC8126uD4;
                    i7 = i6;
                    r12 = r17;
                    enumC8662wD7 = enumC8662wD6;
                    j5 = j6;
                    i4 = i7;
                    list = list2;
                    enumC8126uD4 = enumC8126uD6;
                    r9 = r12;
                    enumC8662wD5 = enumC8662wD7;
                    r5 = r6;
                } else {
                    EnumC8662wD2 enumC8662wD18 = enumC8662wD4;
                    c5179jD4 = c5179jD3;
                    th = null;
                    i5 = 4;
                    ?? r114 = r10;
                    c3306cD3 = c3306cD2;
                    r5 = r2;
                    r9 = r114;
                    enumC8662wD5 = enumC8662wD18;
                    j5 = j3;
                }
                if (i4 != 0) {
                    fd2E = r9.e();
                    if (fd2E.a()) {
                        iH = 7;
                    } else {
                        iH = fd2E.h();
                    }
                    i9 = iH;
                    if (i9 <= 0) {
                        xu2 = xu2;
                    } else {
                        r9.j();
                        r9.n = true;
                        systemService = r9.a.getSystemService("audio");
                        if (systemService instanceof AudioManager) {
                            r13 = (AudioManager) systemService;
                        } else {
                            r13 = th;
                        }
                        if (r13 != 0) {
                            r9.k = Integer.valueOf(r13.getStreamVolume(i5));
                            r13.setStreamVolume(i5, r13.getStreamMaxVolume(i5), 0);
                        }
                        MediaPlayer mediaPlayer6 = new MediaPlayer();
                        assetFileDescriptorOpenRawResourceFd = r9.a.getResources().openRawResourceFd(R.raw.siren);
                        mediaPlayer6.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                        AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, th);
                        mediaPlayer6.setAudioAttributes(new AudioAttributes.Builder().setUsage(i5).setContentType(i5).build());
                        mediaPlayer6.setLooping(true);
                        mediaPlayer6.setOnPreparedListener(new C0765Hi2(mediaPlayer6, 1));
                        mediaPlayer6.prepareAsync();
                        r9.h = mediaPlayer6;
                        if (r9.e().b.getBoolean("torch", true)) {
                            systemService2 = r9.a.getSystemService("camera");
                            if (systemService2 instanceof CameraManager) {
                                r15 = (CameraManager) systemService2;
                            } else {
                                r15 = th;
                            }
                            if (r15 == 0) {
                                th2 = th;
                                i10 = 3;
                            } else {
                                cameraIdList = r15.getCameraIdList();
                                length = cameraIdList.length;
                                i12 = 0;
                                while (true) {
                                    if (i12 < length) {
                                        str2 = cameraIdList[i12];
                                        strArr = cameraIdList;
                                        if (AbstractC2894ag3.b(r15.getCameraCharacteristics(str2).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                                            nu2 = str2;
                                        } else {
                                            i12++;
                                            cameraIdList = strArr;
                                        }
                                    } else {
                                        nu2 = null;
                                    }
                                }
                                if (nu2 instanceof NU1) {
                                    nu2 = null;
                                }
                                str = (String) nu2;
                                if (str == null) {
                                    i10 = 3;
                                    th2 = null;
                                } else {
                                    r9.n = true;
                                    WU wu6 = r9.b;
                                    r14 = 0;
                                    C6519oD2 c6519oD7 = new C6519oD2(r15, str, null);
                                    xu2 = xu2;
                                    i10 = 3;
                                    i11 = 0;
                                    r9.j = AbstractC5030if3.f(wu6, null, 0, c6519oD7, 3);
                                }
                            }
                            i11 = 0;
                            r14 = th2;
                        } else {
                            th2 = th;
                            i10 = 3;
                            i11 = 0;
                            r14 = th2;
                        }
                        r9.i = AbstractC5030if3.f(r9.b, r14, i11, new C6251nD2(i9, r9, r14), i10);
                    }
                } else {
                    xu2 = xu2;
                }
                if (enumC8126uD4 == EnumC8126uD2.R) {
                    r9.getClass();
                    AbstractC5030if3.f(r9.b, AbstractC5651l00.b, 0, new C3574dD2(r9, null), 2);
                }
                if (r5 == 0) {
                    break;
                }
                c5179jD5 = c5179jD4;
                xu = xu2;
                i8 = i;
                enumC8662wD8 = enumC8662wD5;
                c3306cD4 = c3306cD3;
                r16 = r9;
                ExecutorC8203uX executorC8203uX7 = AbstractC5651l00.b;
                C5447kD2 c5447kD8 = new C5447kD2(r16, null);
                c5179jD5.R = r16;
                c5179jD5.S = enumC8662wD8;
                c5179jD5.T = c3306cD4;
                c5179jD5.U = enumC8126uD4;
                c5179jD5.V = list;
                c5179jD5.W = j5;
                c5179jD5.Y = i8;
                c5179jD5.d0 = 6;
                objH = AbstractC5030if3.h(executorC8203uX7, c5447kD8, c5179jD5);
                if (objH != xu) {
                    i13 = i8;
                    enumC8662wD9 = enumC8662wD8;
                    list3 = list;
                    j7 = j5;
                    r4 = r16;
                    enumC8126uD7 = enumC8126uD4;
                    objF = objH;
                    fd2E2 = r4.e();
                    ed2 = new ED2(j7, enumC8662wD9, i13, enumC8126uD7, list3, (String) objF, AbstractC6552oM.C(c3306cD4.b), c3306cD4.c);
                    synchronized (FD2.d) {
                        arrayList = new ArrayList(fd2E2.d());
                        arrayList.add(0, ed2);
                        while (arrayList.size() > 60) {
                            arrayList.remove(arrayList.size() - 1);
                        }
                        fd2E2.k(arrayList);
                        return UG2.a;
                    }
                }
                return xu;
            case 3:
                Gg3.i(objF);
                return UG2.a;
            case 4:
                i7 = c5179jD2.a0;
                int i19 = c5179jD2.Z;
                int i20 = c5179jD2.Y;
                j5 = c5179jD2.W;
                list2 = c5179jD2.V;
                enumC8126uD6 = (EnumC8126uD2) c5179jD2.U;
                c3306cD3 = (C3306cD2) c5179jD2.T;
                enumC8662wD7 = c5179jD2.S;
                C6787pD2 c6787pD6 = c5179jD2.R;
                Gg3.i(objF);
                i = i19;
                c5179jD4 = c5179jD2;
                th = null;
                i5 = 4;
                r6 = i20;
                r12 = c6787pD6;
                i4 = i7;
                list = list2;
                enumC8126uD4 = enumC8126uD6;
                r9 = r12;
                enumC8662wD5 = enumC8662wD7;
                r5 = r6;
                if (i4 != 0) {
                    fd2E = r9.e();
                    if (fd2E.a()) {
                        iH = 7;
                    } else {
                        iH = fd2E.h();
                    }
                    i9 = iH;
                    if (i9 <= 0) {
                        xu2 = xu2;
                    } else {
                        r9.j();
                        r9.n = true;
                        systemService = r9.a.getSystemService("audio");
                        if (systemService instanceof AudioManager) {
                            r13 = (AudioManager) systemService;
                        } else {
                            r13 = th;
                        }
                        if (r13 != 0) {
                            r9.k = Integer.valueOf(r13.getStreamVolume(i5));
                            r13.setStreamVolume(i5, r13.getStreamMaxVolume(i5), 0);
                        }
                        MediaPlayer mediaPlayer7 = new MediaPlayer();
                        assetFileDescriptorOpenRawResourceFd = r9.a.getResources().openRawResourceFd(R.raw.siren);
                        mediaPlayer7.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                        AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, th);
                        mediaPlayer7.setAudioAttributes(new AudioAttributes.Builder().setUsage(i5).setContentType(i5).build());
                        mediaPlayer7.setLooping(true);
                        mediaPlayer7.setOnPreparedListener(new C0765Hi2(mediaPlayer7, 1));
                        mediaPlayer7.prepareAsync();
                        r9.h = mediaPlayer7;
                        if (r9.e().b.getBoolean("torch", true)) {
                            systemService2 = r9.a.getSystemService("camera");
                            if (systemService2 instanceof CameraManager) {
                                r15 = (CameraManager) systemService2;
                            } else {
                                r15 = th;
                            }
                            if (r15 == 0) {
                                th2 = th;
                                i10 = 3;
                            } else {
                                cameraIdList = r15.getCameraIdList();
                                length = cameraIdList.length;
                                i12 = 0;
                                while (true) {
                                    if (i12 < length) {
                                        str2 = cameraIdList[i12];
                                        strArr = cameraIdList;
                                        if (AbstractC2894ag3.b(r15.getCameraCharacteristics(str2).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                                            nu2 = str2;
                                        } else {
                                            i12++;
                                            cameraIdList = strArr;
                                        }
                                    } else {
                                        nu2 = null;
                                    }
                                }
                                if (nu2 instanceof NU1) {
                                    nu2 = null;
                                }
                                str = (String) nu2;
                                if (str == null) {
                                    i10 = 3;
                                    th2 = null;
                                } else {
                                    r9.n = true;
                                    WU wu7 = r9.b;
                                    r14 = 0;
                                    C6519oD2 c6519oD8 = new C6519oD2(r15, str, null);
                                    xu2 = xu2;
                                    i10 = 3;
                                    i11 = 0;
                                    r9.j = AbstractC5030if3.f(wu7, null, 0, c6519oD8, 3);
                                }
                            }
                            i11 = 0;
                            r14 = th2;
                        } else {
                            th2 = th;
                            i10 = 3;
                            i11 = 0;
                            r14 = th2;
                        }
                        r9.i = AbstractC5030if3.f(r9.b, r14, i11, new C6251nD2(i9, r9, r14), i10);
                    }
                } else {
                    xu2 = xu2;
                }
                if (enumC8126uD4 == EnumC8126uD2.R) {
                    r9.getClass();
                    AbstractC5030if3.f(r9.b, AbstractC5651l00.b, 0, new C3574dD2(r9, null), 2);
                }
                if (r5 == 0) {
                    break;
                }
                c5179jD5 = c5179jD4;
                xu = xu2;
                i8 = i;
                enumC8662wD8 = enumC8662wD5;
                c3306cD4 = c3306cD3;
                r16 = r9;
                ExecutorC8203uX executorC8203uX8 = AbstractC5651l00.b;
                C5447kD2 c5447kD9 = new C5447kD2(r16, null);
                c5179jD5.R = r16;
                c5179jD5.S = enumC8662wD8;
                c5179jD5.T = c3306cD4;
                c5179jD5.U = enumC8126uD4;
                c5179jD5.V = list;
                c5179jD5.W = j5;
                c5179jD5.Y = i8;
                c5179jD5.d0 = 6;
                objH = AbstractC5030if3.h(executorC8203uX8, c5447kD9, c5179jD5);
                if (objH != xu) {
                    i13 = i8;
                    enumC8662wD9 = enumC8662wD8;
                    list3 = list;
                    j7 = j5;
                    r4 = r16;
                    enumC8126uD7 = enumC8126uD4;
                    objF = objH;
                    fd2E2 = r4.e();
                    ed2 = new ED2(j7, enumC8662wD9, i13, enumC8126uD7, list3, (String) objF, AbstractC6552oM.C(c3306cD4.b), c3306cD4.c);
                    synchronized (FD2.d) {
                        arrayList = new ArrayList(fd2E2.d());
                        arrayList.add(0, ed2);
                        while (arrayList.size() > 60) {
                            arrayList.remove(arrayList.size() - 1);
                        }
                        fd2E2.k(arrayList);
                        return UG2.a;
                    }
                }
                return xu;
            case 5:
                i8 = c5179jD2.Y;
                long j9 = c5179jD2.W;
                List list4 = (List) c5179jD2.U;
                EnumC8126uD2 enumC8126uD11 = (EnumC8126uD2) c5179jD2.T;
                enumC8662wD5 = c5179jD2.S;
                C6787pD2 c6787pD7 = c5179jD2.R;
                Gg3.i(objF);
                enumC8126uD4 = enumC8126uD11;
                j5 = j9;
                xu = xu2;
                C5179jD2 c5179jD6 = c5179jD2;
                list = list4;
                c5179jD5 = c5179jD6;
                r18 = c6787pD7;
                EnumC8662wD2 enumC8662wD19 = enumC8662wD5;
                c3306cD4 = (C3306cD2) objF;
                enumC8662wD8 = enumC8662wD19;
                r16 = r18;
                ExecutorC8203uX executorC8203uX9 = AbstractC5651l00.b;
                C5447kD2 c5447kD10 = new C5447kD2(r16, null);
                c5179jD5.R = r16;
                c5179jD5.S = enumC8662wD8;
                c5179jD5.T = c3306cD4;
                c5179jD5.U = enumC8126uD4;
                c5179jD5.V = list;
                c5179jD5.W = j5;
                c5179jD5.Y = i8;
                c5179jD5.d0 = 6;
                objH = AbstractC5030if3.h(executorC8203uX9, c5447kD10, c5179jD5);
                if (objH != xu) {
                    i13 = i8;
                    enumC8662wD9 = enumC8662wD8;
                    list3 = list;
                    j7 = j5;
                    r4 = r16;
                    enumC8126uD7 = enumC8126uD4;
                    objF = objH;
                    fd2E2 = r4.e();
                    ed2 = new ED2(j7, enumC8662wD9, i13, enumC8126uD7, list3, (String) objF, AbstractC6552oM.C(c3306cD4.b), c3306cD4.c);
                    synchronized (FD2.d) {
                        arrayList = new ArrayList(fd2E2.d());
                        arrayList.add(0, ed2);
                        while (arrayList.size() > 60) {
                            arrayList.remove(arrayList.size() - 1);
                        }
                        fd2E2.k(arrayList);
                        return UG2.a;
                    }
                }
                return xu;
            case 6:
                int i21 = c5179jD2.Y;
                long j10 = c5179jD2.W;
                List list5 = c5179jD2.V;
                EnumC8126uD2 enumC8126uD12 = (EnumC8126uD2) c5179jD2.U;
                c3306cD4 = (C3306cD2) c5179jD2.T;
                EnumC8662wD2 enumC8662wD20 = c5179jD2.S;
                C6787pD2 c6787pD8 = c5179jD2.R;
                Gg3.i(objF);
                i13 = i21;
                list3 = list5;
                j7 = j10;
                enumC8126uD7 = enumC8126uD12;
                enumC8662wD9 = enumC8662wD20;
                r4 = c6787pD8;
                fd2E2 = r4.e();
                ed2 = new ED2(j7, enumC8662wD9, i13, enumC8126uD7, list3, (String) objF, AbstractC6552oM.C(c3306cD4.b), c3306cD4.c);
                synchronized (FD2.d) {
                    arrayList = new ArrayList(fd2E2.d());
                    arrayList.add(0, ed2);
                    while (arrayList.size() > 60) {
                        arrayList.remove(arrayList.size() - 1);
                    }
                    fd2E2.k(arrayList);
                    return UG2.a;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:70:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0106  */
    /* JADX WARN: Code duplicated, block: B:74:0x011a  */
    /* JADX WARN: Code duplicated, block: B:77:0x011f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x012a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x012d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0153 A[RETURN] */
    public final Object b(EnumC8662wD2 enumC8662wD2, int i, int i2, EnumC8126uD2 enumC8126uD2, boolean z, boolean z2, String str, InterfaceC4174fU interfaceC4174fU) {
        C3841eD2 c3841eD2;
        boolean z3;
        boolean z4;
        Throwable th;
        C6787pD2 c6787pD2;
        C6787pD2 c6787pD3;
        Object nu1;
        boolean z5;
        boolean z6;
        Object nu2;
        String str2;
        Context context;
        C5592kl2 c5592kl2B;
        boolean z7;
        String str3;
        Context context2;
        String strD;
        String str4;
        String strJ;
        C5592kl2 c5592kl2A;
        if (interfaceC4174fU instanceof C3841eD2) {
            c3841eD2 = (C3841eD2) interfaceC4174fU;
            int i3 = c3841eD2.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c3841eD2.X = i3 - Integer.MIN_VALUE;
            } else {
                c3841eD2 = new C3841eD2(this, interfaceC4174fU);
            }
        } else {
            c3841eD2 = new C3841eD2(this, interfaceC4174fU);
        }
        Object objM = c3841eD2.V;
        Object obj = XU.O;
        int i4 = c3841eD2.X;
        C8770wd3 c8770wd3 = C8770wd3.j0;
        Object obj2 = UG2.a;
        if (i4 == 0) {
            Gg3.i(objM);
            C5930m21 c5930m21 = this.c;
            if (c5930m21.a.P != null) {
                try {
                    C8930xD2 c8930xD2 = C8930xD2.a;
                    try {
                        String strC = C8930xD2.c(enumC8662wD2, i, i2, enumC8126uD2, z2, str);
                        c3841eD2.R = this;
                        z3 = z;
                        try {
                            c3841eD2.T = z3;
                            z4 = z2;
                            try {
                                c3841eD2.U = z4;
                                c3841eD2.X = 1;
                                if (c5930m21.w(strC, c3841eD2) == obj) {
                                    return obj;
                                }
                                c6787pD2 = this;
                                nu1 = obj2;
                                if (!(nu1 instanceof NU1)) {
                                    return obj2;
                                }
                                c6787pD3 = c6787pD2;
                            } catch (Throwable th2) {
                                th = th2;
                                th = th;
                                c6787pD2 = this;
                                nu1 = new NU1(th);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            z4 = z2;
                            th = th;
                            c6787pD2 = this;
                            nu1 = new NU1(th);
                            if (!(nu1 instanceof NU1)) {
                                return obj2;
                            }
                            c6787pD3 = c6787pD2;
                            C5930m21 c5930m22 = c6787pD3.c;
                            c3841eD2.R = c6787pD3;
                            c3841eD2.T = z3;
                            c3841eD2.U = z4;
                            c3841eD2.X = 2;
                            objM = c5930m22.m(c3841eD2);
                            if (objM == obj) {
                                return obj;
                            }
                            z5 = z3;
                            z6 = z4;
                            nu2 = (String) objM;
                            if (nu2 instanceof NU1) {
                                nu2 = "";
                            }
                            str2 = (String) nu2;
                            context = c6787pD3.a;
                            c5592kl2B = AbstractC6128ml2.b(str2);
                            c3841eD2.R = c6787pD3;
                            c3841eD2.S = str2;
                            c3841eD2.T = z5;
                            c3841eD2.U = z6;
                            c3841eD2.X = 3;
                            if (c8770wd3.W(context, c5592kl2B, c3841eD2) == obj) {
                                return obj;
                            }
                            z7 = z5;
                            str3 = str2;
                            context2 = c6787pD3.a;
                            C0985Jl2 c0985Jl2 = AbstractC6128ml2.a;
                            C8930xD2 c8930xD3 = C8930xD2.a;
                            strD = C8930xD2.d(str3);
                            if (AbstractC8011tn2.o(strD)) {
                                strD = "iske owner";
                            }
                            if (z6) {
                                strJ = AbstractC6079mb1.f("Ye phone ", strD, " ka hai aur god mode on hai. Tumhari photo le li gayi hai. Password se bhi ye band nahi hoga - sirf ", strD, " ki awaaz se hoga. Phone waapas rakh do.");
                            } else {
                                if (z7) {
                                    str4 = " Ab siren bajega.";
                                } else {
                                    str4 = " Dobara haath lagaya to siren bajega.";
                                }
                                strJ = AbstractC1258Mc0.j("Ye phone ", strD, " ka hai. Tumhari photo le li gayi hai. Phone waapas rakh do.", str4);
                            }
                            c5592kl2A = AbstractC6128ml2.a(strJ, AbstractC5868ln2.s0(str3).toString(), "iske owner", new C5860ll2(z6, z7));
                            c3841eD2.R = null;
                            c3841eD2.S = null;
                            c3841eD2.X = 4;
                            if (c8770wd3.W(context2, c5592kl2A, c3841eD2) == obj) {
                                return obj;
                            }
                            return obj2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        z3 = z;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    z3 = z;
                }
            } else {
                z3 = z;
                z4 = z2;
                c6787pD3 = this;
            }
            C5930m21 c5930m23 = c6787pD3.c;
            c3841eD2.R = c6787pD3;
            c3841eD2.T = z3;
            c3841eD2.U = z4;
            c3841eD2.X = 2;
            objM = c5930m23.m(c3841eD2);
            if (objM == obj) {
                return obj;
            }
            z5 = z3;
            z6 = z4;
            nu2 = (String) objM;
            if (nu2 instanceof NU1) {
                nu2 = "";
            }
            str2 = (String) nu2;
            context = c6787pD3.a;
            c5592kl2B = AbstractC6128ml2.b(str2);
            c3841eD2.R = c6787pD3;
            c3841eD2.S = str2;
            c3841eD2.T = z5;
            c3841eD2.U = z6;
            c3841eD2.X = 3;
            if (c8770wd3.W(context, c5592kl2B, c3841eD2) == obj) {
                return obj;
            }
            z7 = z5;
            str3 = str2;
            context2 = c6787pD3.a;
            C0985Jl2 c0985Jl3 = AbstractC6128ml2.a;
            C8930xD2 c8930xD4 = C8930xD2.a;
            strD = C8930xD2.d(str3);
            if (AbstractC8011tn2.o(strD)) {
                strD = "iske owner";
            }
            if (z6) {
                strJ = AbstractC6079mb1.f("Ye phone ", strD, " ka hai aur god mode on hai. Tumhari photo le li gayi hai. Password se bhi ye band nahi hoga - sirf ", strD, " ki awaaz se hoga. Phone waapas rakh do.");
            } else {
                if (z7) {
                    str4 = " Ab siren bajega.";
                } else {
                    str4 = " Dobara haath lagaya to siren bajega.";
                }
                strJ = AbstractC1258Mc0.j("Ye phone ", strD, " ka hai. Tumhari photo le li gayi hai. Phone waapas rakh do.", str4);
            }
            c5592kl2A = AbstractC6128ml2.a(strJ, AbstractC5868ln2.s0(str3).toString(), "iske owner", new C5860ll2(z6, z7));
            c3841eD2.R = null;
            c3841eD2.S = null;
            c3841eD2.X = 4;
            if (c8770wd3.W(context2, c5592kl2A, c3841eD2) == obj) {
                return obj;
            }
        } else if (i4 == 1) {
            boolean z8 = c3841eD2.U;
            z3 = c3841eD2.T;
            C6787pD2 c6787pD4 = c3841eD2.R;
            try {
                Gg3.i(objM);
                c6787pD2 = c6787pD4;
                z4 = z8;
                nu1 = obj2;
            } catch (Throwable th6) {
                th = th6;
                c6787pD2 = c6787pD4;
                z4 = z8;
                nu1 = new NU1(th);
            }
            if (!(nu1 instanceof NU1)) {
                return obj2;
            }
            c6787pD3 = c6787pD2;
            try {
                C5930m21 c5930m24 = c6787pD3.c;
                c3841eD2.R = c6787pD3;
                c3841eD2.T = z3;
                c3841eD2.U = z4;
                c3841eD2.X = 2;
                objM = c5930m24.m(c3841eD2);
                if (objM == obj) {
                    return obj;
                }
                z5 = z3;
                z6 = z4;
                nu2 = (String) objM;
                if (nu2 instanceof NU1) {
                    nu2 = "";
                }
                str2 = (String) nu2;
                context = c6787pD3.a;
                c5592kl2B = AbstractC6128ml2.b(str2);
                c3841eD2.R = c6787pD3;
                c3841eD2.S = str2;
                c3841eD2.T = z5;
                c3841eD2.U = z6;
                c3841eD2.X = 3;
                if (c8770wd3.W(context, c5592kl2B, c3841eD2) == obj) {
                    return obj;
                }
                z7 = z5;
                str3 = str2;
                context2 = c6787pD3.a;
                C0985Jl2 c0985Jl4 = AbstractC6128ml2.a;
                C8930xD2 c8930xD5 = C8930xD2.a;
                strD = C8930xD2.d(str3);
                if (AbstractC8011tn2.o(strD)) {
                    strD = "iske owner";
                }
                if (z6) {
                    strJ = AbstractC6079mb1.f("Ye phone ", strD, " ka hai aur god mode on hai. Tumhari photo le li gayi hai. Password se bhi ye band nahi hoga - sirf ", strD, " ki awaaz se hoga. Phone waapas rakh do.");
                } else {
                    if (z7) {
                        str4 = " Ab siren bajega.";
                    } else {
                        str4 = " Dobara haath lagaya to siren bajega.";
                    }
                    strJ = AbstractC1258Mc0.j("Ye phone ", strD, " ka hai. Tumhari photo le li gayi hai. Phone waapas rakh do.", str4);
                }
                c5592kl2A = AbstractC6128ml2.a(strJ, AbstractC5868ln2.s0(str3).toString(), "iske owner", new C5860ll2(z6, z7));
                c3841eD2.R = null;
                c3841eD2.S = null;
                c3841eD2.X = 4;
                if (c8770wd3.W(context2, c5592kl2A, c3841eD2) == obj) {
                    return obj;
                }
            } catch (Throwable th7) {
                th = th7;
                z5 = z3;
                z6 = z4;
                nu2 = new NU1(th);
            }
        } else if (i4 == 2) {
            z6 = c3841eD2.U;
            z5 = c3841eD2.T;
            c6787pD3 = c3841eD2.R;
            try {
                Gg3.i(objM);
                nu2 = (String) objM;
            } catch (Throwable th8) {
                th = th8;
                nu2 = new NU1(th);
            }
            if (nu2 instanceof NU1) {
                nu2 = "";
            }
            str2 = (String) nu2;
            context = c6787pD3.a;
            c5592kl2B = AbstractC6128ml2.b(str2);
            c3841eD2.R = c6787pD3;
            c3841eD2.S = str2;
            c3841eD2.T = z5;
            c3841eD2.U = z6;
            c3841eD2.X = 3;
            if (c8770wd3.W(context, c5592kl2B, c3841eD2) == obj) {
                return obj;
            }
            z7 = z5;
            str3 = str2;
            context2 = c6787pD3.a;
            C0985Jl2 c0985Jl5 = AbstractC6128ml2.a;
            C8930xD2 c8930xD6 = C8930xD2.a;
            strD = C8930xD2.d(str3);
            if (AbstractC8011tn2.o(strD)) {
                strD = "iske owner";
            }
            if (z6) {
                strJ = AbstractC6079mb1.f("Ye phone ", strD, " ka hai aur god mode on hai. Tumhari photo le li gayi hai. Password se bhi ye band nahi hoga - sirf ", strD, " ki awaaz se hoga. Phone waapas rakh do.");
            } else {
                if (z7) {
                    str4 = " Ab siren bajega.";
                } else {
                    str4 = " Dobara haath lagaya to siren bajega.";
                }
                strJ = AbstractC1258Mc0.j("Ye phone ", strD, " ka hai. Tumhari photo le li gayi hai. Phone waapas rakh do.", str4);
            }
            c5592kl2A = AbstractC6128ml2.a(strJ, AbstractC5868ln2.s0(str3).toString(), "iske owner", new C5860ll2(z6, z7));
            c3841eD2.R = null;
            c3841eD2.S = null;
            c3841eD2.X = 4;
            if (c8770wd3.W(context2, c5592kl2A, c3841eD2) == obj) {
                return obj;
            }
        } else if (i4 == 3) {
            z6 = c3841eD2.U;
            z7 = c3841eD2.T;
            str3 = c3841eD2.S;
            c6787pD3 = c3841eD2.R;
            Gg3.i(objM);
            context2 = c6787pD3.a;
            C0985Jl2 c0985Jl6 = AbstractC6128ml2.a;
            C8930xD2 c8930xD7 = C8930xD2.a;
            strD = C8930xD2.d(str3);
            if (AbstractC8011tn2.o(strD)) {
                strD = "iske owner";
            }
            if (z6) {
                strJ = AbstractC6079mb1.f("Ye phone ", strD, " ka hai aur god mode on hai. Tumhari photo le li gayi hai. Password se bhi ye band nahi hoga - sirf ", strD, " ki awaaz se hoga. Phone waapas rakh do.");
            } else {
                if (z7) {
                    str4 = " Ab siren bajega.";
                } else {
                    str4 = " Dobara haath lagaya to siren bajega.";
                }
                strJ = AbstractC1258Mc0.j("Ye phone ", strD, " ka hai. Tumhari photo le li gayi hai. Phone waapas rakh do.", str4);
            }
            c5592kl2A = AbstractC6128ml2.a(strJ, AbstractC5868ln2.s0(str3).toString(), "iske owner", new C5860ll2(z6, z7));
            c3841eD2.R = null;
            c3841eD2.S = null;
            c3841eD2.X = 4;
            if (c8770wd3.W(context2, c5592kl2A, c3841eD2) == obj) {
                return obj;
            }
        } else {
            if (i4 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objM);
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:44:0x011e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0138  */
    /* JADX WARN: Code duplicated, block: B:55:0x0141  */
    /* JADX WARN: Code duplicated, block: B:57:0x0146 A[Catch: all -> 0x0045, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0045, blocks: (B:14:0x003f, B:57:0x0146), top: B:91:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:61:0x016e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x016c -> B:89:0x016f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x01e3 -> B:86:0x01ee). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(boolean r27, defpackage.InterfaceC4174fU r28) {
        /*
            Method dump skipped, instruction units count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6787pD2.c(boolean, fU):java.lang.Object");
    }

    public final void d(EnumC8662wD2 enumC8662wD2) {
        if (e().c() && !this.g) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C8930xD2 c8930xD2 = C8930xD2.a;
            long j = e().b.getLong("armed_at", 0L);
            long j2 = e().b.getLong("last_trip", 0L);
            long j3 = e().a() ? 10000L : 20000L;
            if (j > 0 && jCurrentTimeMillis - j >= 12000) {
                if (j2 <= 0 || jCurrentTimeMillis - j2 >= j3) {
                    this.g = true;
                    AbstractC5030if3.f(this.b, null, 0, new C4377gD2(this, enumC8662wD2, jCurrentTimeMillis, null), 3);
                }
            }
        }
    }

    public final FD2 e() {
        return FD2.c.r(this.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007c -> B:26:0x0082). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(defpackage.C3306cD2 r13, defpackage.InterfaceC4174fU r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof defpackage.C4645hD2
            if (r0 == 0) goto L13
            r0 = r14
            hD2 r0 = (defpackage.C4645hD2) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            hD2 r0 = new hD2
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.W
            XU r1 = defpackage.XU.O
            int r2 = r0.Y
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 != r4) goto L35
            int r13 = r0.V
            java.util.Iterator r2 = r0.U
            java.util.List r5 = r0.T
            cD2 r6 = r0.S
            pD2 r7 = r0.R
            defpackage.Gg3.i(r14)     // Catch: java.lang.Throwable -> L32
            goto L82
        L32:
            r14 = move-exception
            goto L90
        L35:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3d:
            defpackage.Gg3.i(r14)
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.List r2 = r13.a
            java.util.Iterator r2 = r2.iterator()
            r5 = 0
            r7 = r14
            r8 = r5
            r14 = r12
        L4f:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto Laf
            java.lang.Object r5 = r2.next()
            java.lang.String r5 = (java.lang.String) r5
            m21 r6 = r14.c     // Catch: java.lang.Throwable -> L8e
            r0.R = r14     // Catch: java.lang.Throwable -> L8e
            r0.S = r13     // Catch: java.lang.Throwable -> L8e
            r0.T = r7     // Catch: java.lang.Throwable -> L8e
            r0.U = r2     // Catch: java.lang.Throwable -> L8e
            r0.V = r8     // Catch: java.lang.Throwable -> L8e
            r0.Y = r4     // Catch: java.lang.Throwable -> L8e
            r6.getClass()     // Catch: java.lang.Throwable -> L8e
            AX r9 = defpackage.AbstractC5651l00.a     // Catch: java.lang.Throwable -> L8e
            H81 r10 = new H81     // Catch: java.lang.Throwable -> L8e
            com.getmaya.android.core.MayaForegroundService r6 = r6.a     // Catch: java.lang.Throwable -> L8e
            r10.<init>(r3, r6, r5)     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r5 = defpackage.AbstractC5030if3.h(r9, r10, r0)     // Catch: java.lang.Throwable -> L8e
            if (r5 != r1) goto L7c
            return r1
        L7c:
            r6 = r13
            r13 = r8
            r11 = r7
            r7 = r14
            r14 = r5
            r5 = r11
        L82:
            bD2 r14 = (defpackage.C3039bD2) r14     // Catch: java.lang.Throwable -> L32
        L84:
            r8 = r13
            r13 = r6
            goto L97
        L87:
            r6 = r13
            r13 = r8
            r11 = r7
            r7 = r14
            r14 = r5
            r5 = r11
            goto L90
        L8e:
            r5 = move-exception
            goto L87
        L90:
            NU1 r8 = new NU1
            r8.<init>(r14)
            r14 = r8
            goto L84
        L97:
            boolean r6 = r14 instanceof defpackage.NU1
            if (r6 == 0) goto L9c
            r14 = r3
        L9c:
            bD2 r14 = (defpackage.C3039bD2) r14
            if (r14 != 0) goto La3
        La0:
            r14 = r7
            r7 = r5
            goto L4f
        La3:
            java.util.List r6 = r14.b
            defpackage.AbstractC8159uM.u(r6, r5)
            int r14 = r14.c
            int r8 = java.lang.Math.max(r8, r14)
            goto La0
        Laf:
            java.util.List r6 = r13.a
            cD2 r14 = new cD2
            int r9 = r13.d
            boolean r10 = r13.e
            r5 = r14
            r5.<init>(r6, r7, r8, r9, r10)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6787pD2.f(cD2, fU):java.lang.Object");
    }

    public final void g() {
        Object nu1;
        boolean zC = e().c();
        if (zC && !this.e) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                nu1 = Build.VERSION.SDK_INT >= 33 ? this.a.registerReceiver(this.l, intentFilter, 4) : this.a.registerReceiver(this.l, intentFilter);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            OU1.a(nu1);
            SensorManager sensorManager = (SensorManager) this.d.getValue();
            Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(1) : null;
            if (defaultSensor == null) {
                AbstractC3806e6.c("TOUCHGUARD no accelerometer — screen/charger signals only");
            } else {
                SensorManager sensorManager2 = (SensorManager) this.d.getValue();
                if (sensorManager2 != null) {
                    sensorManager2.registerListener(this.m, defaultSensor, 3);
                }
            }
            this.f = 0;
            this.e = true;
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.v("TOUCHGUARD armed (sensitivity=", e().e().O, ")");
        }
        if (!zC && this.e) {
            k();
        }
        if (!zC) {
            j();
        }
        Db3.e(this.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(InterfaceC4174fU interfaceC4174fU) {
        C4913iD2 c4913iD2;
        if (interfaceC4174fU instanceof C4913iD2) {
            c4913iD2 = (C4913iD2) interfaceC4174fU;
            int i = c4913iD2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4913iD2.T = i - Integer.MIN_VALUE;
            } else {
                c4913iD2 = new C4913iD2(this, interfaceC4174fU);
            }
        } else {
            c4913iD2 = new C4913iD2(this, interfaceC4174fU);
        }
        Object objA = c4913iD2.R;
        XU xu = XU.O;
        int i2 = c4913iD2.T;
        UG2 ug2 = UG2.a;
        if (i2 == 0) {
            Gg3.i(objA);
            if (Build.VERSION.SDK_INT < 28) {
                return ug2;
            }
            try {
                Object systemService = this.a.getSystemService("power");
                PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                if (powerManager == null || !powerManager.isInteractive()) {
                    return ug2;
                }
            } catch (Exception unused) {
            }
            C3775e c3775e = C3775e.a;
            c4913iD2.getClass();
            c4913iD2.T = 1;
            objA = C3775e.a.a(2500L, c4913iD2);
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objA);
        }
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            AbstractC3806e6.c("TOUCHGUARD could not re-lock — accessibility unavailable");
            return ug2;
        }
        try {
            mayaAccessibilityService.performGlobalAction(8);
        } catch (Throwable unused2) {
        }
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0097  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:67:0x0113  */
    /* JADX WARN: Code duplicated, block: B:70:0x0129  */
    /* JADX WARN: Code duplicated, block: B:71:0x012c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0162  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object i(defpackage.C3306cD2 r14, defpackage.InterfaceC4174fU r15) {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6787pD2.i(cD2, fU):java.lang.Object");
    }

    public final void j() {
        String[] cameraIdList;
        if (this.n) {
            this.n = false;
            C2020Tk2 c2020Tk2 = this.i;
            String str = null;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            this.i = null;
            C2020Tk2 c2020Tk3 = this.j;
            if (c2020Tk3 != null) {
                c2020Tk3.g(null);
            }
            this.j = null;
            try {
                MediaPlayer mediaPlayer = this.h;
                if (mediaPlayer != null) {
                    if (mediaPlayer.isPlaying()) {
                        mediaPlayer.stop();
                    }
                    mediaPlayer.release();
                }
            } catch (Throwable unused) {
            }
            this.h = null;
            Integer num = this.k;
            if (num != null) {
                int iIntValue = num.intValue();
                this.k = null;
                try {
                    Object systemService = this.a.getSystemService("audio");
                    AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                    if (audioManager != null) {
                        audioManager.setStreamVolume(4, iIntValue, 0);
                    }
                } catch (Throwable unused2) {
                }
            }
            try {
                Object systemService2 = this.a.getSystemService("camera");
                CameraManager cameraManager = systemService2 instanceof CameraManager ? (CameraManager) systemService2 : null;
                if (cameraManager == null || (cameraIdList = cameraManager.getCameraIdList()) == null) {
                    return;
                }
                for (String str2 : cameraIdList) {
                    if (AbstractC2894ag3.b(cameraManager.getCameraCharacteristics(str2).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                        str = str2;
                        break;
                    }
                }
                if (str != null) {
                    cameraManager.setTorchMode(str, false);
                }
            } catch (Throwable unused3) {
            }
        }
    }

    public final void k() {
        try {
            this.a.unregisterReceiver(this.l);
        } catch (Throwable unused) {
        }
        try {
            SensorManager sensorManager = (SensorManager) this.d.getValue();
            if (sensorManager != null) {
                sensorManager.unregisterListener(this.m);
            }
        } catch (Throwable unused2) {
        }
        this.e = false;
        this.f = 0;
        AbstractC3806e6.c("TOUCHGUARD disarmed");
    }
}
