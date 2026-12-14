package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.location.Location;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.telephony.TelephonyManager;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Si2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1908Si2 {
    public final Context a;
    public final QQ0 b;
    public volatile C2020Tk2 d;
    public volatile C2020Tk2 e;
    public volatile MediaPlayer f;
    public volatile C2020Tk2 g;
    public volatile C2020Tk2 i;
    public volatile boolean j;
    public final C3639dU c = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
    public volatile int h = -1;

    public C1908Si2(Context context, QQ0 qq0) {
        this.a = context;
        this.b = qq0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(C1908Si2 c1908Si2, String str, InterfaceC4174fU interfaceC4174fU) {
        C1181Li2 c1181Li2;
        String string;
        String strH;
        String str2;
        c1908Si2.getClass();
        if (interfaceC4174fU instanceof C1181Li2) {
            c1181Li2 = (C1181Li2) interfaceC4174fU;
            int i = c1181Li2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1181Li2.V = i - Integer.MIN_VALUE;
            } else {
                c1181Li2 = new C1181Li2(c1908Si2, interfaceC4174fU);
            }
        } else {
            c1181Li2 = new C1181Li2(c1908Si2, interfaceC4174fU);
        }
        Object obj = c1181Li2.T;
        XU xu = XU.O;
        int i2 = c1181Li2.V;
        if (i2 == 0) {
            Gg3.i(obj);
            string = AbstractC5868ln2.s0(str).toString();
            if (string.length() == 0) {
                string = "Main";
            }
            Location locationK = c1908Si2.b.k();
            if (locationK != null) {
                String str3 = "https://maps.google.com/?q=" + locationK.getLatitude() + "," + locationK.getLongitude();
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C1284Mi2 c1284Mi2 = new C1284Mi2(c1908Si2, null);
                c1181Li2.R = string;
                c1181Li2.S = str3;
                c1181Li2.V = 1;
                Object objH = AbstractC5030if3.h(executorC8203uX, c1284Mi2, c1181Li2);
                if (objH == xu) {
                    return xu;
                }
                obj = objH;
                str2 = str3;
            } else {
                strH = "📍 Location abhi nahi mil paayi (GPS off ho sakta hai).";
            }
            StringBuilder sb = new StringBuilder("🆘 SOS EMERGENCY 🆘\n");
            sb.append(string + " ko turant help chahiye / needs urgent help.\n");
            sb.append(strH);
            sb.append("\nPlease call or reach immediately.\n— sent automatically by Maya");
            return sb.toString();
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str2 = c1181Li2.S;
        string = c1181Li2.R;
        Gg3.i(obj);
        String str4 = (String) obj;
        strH = (str4 == null || AbstractC8011tn2.o(str4)) ? AbstractC1329Mu.h("📍 Location: ", str2) : AbstractC6079mb1.f("📍 Location: ", str2, " (", str4, ")");
        StringBuilder sb2 = new StringBuilder("🆘 SOS EMERGENCY 🆘\n");
        sb2.append(string + " ko turant help chahiye / needs urgent help.\n");
        sb2.append(strH);
        sb2.append("\nPlease call or reach immediately.\n— sent automatically by Maya");
        return sb2.toString();
    }

    public static final void b(C1908Si2 c1908Si2) {
        Object nu1;
        c1908Si2.f();
        C2020Tk2 c2020Tk2 = c1908Si2.i;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        c1908Si2.i = AbstractC5030if3.f(c1908Si2.c, null, 0, new C1596Pi2(c1908Si2, null), 3);
        try {
            Object systemService = c1908Si2.a.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager != null) {
                try {
                    nu1 = Integer.valueOf(audioManager.getStreamVolume(4));
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = -1;
                }
                c1908Si2.h = ((Number) nu1).intValue();
                audioManager.setStreamVolume(4, audioManager.getStreamMaxVolume(4), 0);
            }
            MediaPlayer mediaPlayer = new MediaPlayer();
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = c1908Si2.a.getResources().openRawResourceFd(R.raw.siren);
            try {
                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, null);
                mediaPlayer.setAudioStreamType(4);
                mediaPlayer.setLooping(true);
                mediaPlayer.setOnPreparedListener(new C0765Hi2(mediaPlayer, 0));
                mediaPlayer.prepareAsync();
                c1908Si2.f = mediaPlayer;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, th2);
                    throw th3;
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.hardware.camera2.CameraManager] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r6v0, types: [NU1] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final void c(C1908Si2 c1908Si2) {
        ?? nu1;
        c1908Si2.g();
        Object systemService = c1908Si2.a.getSystemService("camera");
        ?? r0 = systemService instanceof CameraManager ? (CameraManager) systemService : 0;
        if (r0 == 0) {
            return;
        }
        try {
            ?? cameraIdList = r0.getCameraIdList();
            int length = cameraIdList.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    nu1 = 0;
                    break;
                }
                nu1 = cameraIdList[i];
                if (AbstractC2894ag3.b(r0.getCameraCharacteristics(nu1).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                    break;
                } else {
                    i++;
                }
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        boolean z = nu1 instanceof NU1;
        ?? r6 = nu1;
        if (z) {
            r6 = 0;
        }
        String str = (String) r6;
        if (str == null) {
            return;
        }
        c1908Si2.g = AbstractC5030if3.f(c1908Si2.c, null, 0, new C1700Qi2(r0, str, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00ad -> B:43:0x00b1). Please report as a decompilation issue!!! */
    public static final Object d(C1908Si2 c1908Si2, long j, InterfaceC4174fU interfaceC4174fU) {
        C1804Ri2 c1804Ri2;
        long j2;
        C1804Ri2 c1804Ri3;
        long j3;
        TelephonyManager telephonyManager;
        int i;
        long j4;
        C2020Tk2 c2020Tk2;
        TelephonyManager telephonyManager2;
        int i2;
        long j5;
        C1908Si2 c1908Si3 = c1908Si2;
        c1908Si2.getClass();
        if (interfaceC4174fU instanceof C1804Ri2) {
            c1804Ri2 = (C1804Ri2) interfaceC4174fU;
            int i3 = c1804Ri2.Z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1804Ri2.Z = i3 - Integer.MIN_VALUE;
            } else {
                c1804Ri2 = new C1804Ri2(c1908Si3, interfaceC4174fU);
            }
        } else {
            c1804Ri2 = new C1804Ri2(c1908Si3, interfaceC4174fU);
        }
        Object obj = c1804Ri2.X;
        XU xu = XU.O;
        int i4 = c1804Ri2.Z;
        if (i4 == 0) {
            Gg3.i(obj);
            Object systemService = c1908Si3.a.getSystemService("phone");
            TelephonyManager telephonyManager3 = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            if (telephonyManager3 == null) {
                return Boolean.TRUE;
            }
            j2 = 0;
            c1804Ri3 = c1804Ri2;
            j3 = 1000;
            telephonyManager = telephonyManager3;
            i = 0;
            j4 = j;
            if (j2 < j4 || (c2020Tk2 = c1908Si3.e) == null || !c2020Tk2.c()) {
                return Boolean.valueOf(i != 0);
            }
            try {
                int callState = telephonyManager.getCallState();
                if (callState == 0) {
                    if (i != 0 && j2 >= 8000) {
                        return Boolean.TRUE;
                    }
                    if (i != 0) {
                        return Boolean.FALSE;
                    }
                } else if (callState == 2) {
                    i = 1;
                }
                c1804Ri3.R = c1908Si3;
                c1804Ri3.S = telephonyManager;
                c1804Ri3.T = j4;
                c1804Ri3.W = i;
                c1804Ri3.U = j3;
                c1804Ri3.V = j2;
                c1804Ri3.Z = 1;
                if (R03.b(j3, c1804Ri3) == xu) {
                    return xu;
                }
                long j6 = j2;
                telephonyManager2 = telephonyManager;
                i2 = i;
                j5 = j6;
            } catch (SecurityException unused) {
                return Boolean.TRUE;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j5 = c1804Ri2.V;
            long j7 = c1804Ri2.U;
            int i5 = c1804Ri2.W;
            long j8 = c1804Ri2.T;
            TelephonyManager telephonyManager4 = c1804Ri2.S;
            C1908Si2 c1908Si4 = c1804Ri2.R;
            Gg3.i(obj);
            i2 = i5;
            telephonyManager2 = telephonyManager4;
            c1908Si3 = c1908Si4;
            c1804Ri3 = c1804Ri2;
            j4 = j8;
            j3 = j7;
        }
        long j9 = j5 + j3;
        telephonyManager = telephonyManager2;
        i = i2;
        j2 = j9;
        if (j2 < j4) {
        }
        return Boolean.valueOf(i != 0);
    }

    public final synchronized boolean e() {
        boolean z;
        z = this.j;
        C2020Tk2 c2020Tk2 = this.d;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        this.d = null;
        C2020Tk2 c2020Tk3 = this.e;
        if (c2020Tk3 != null) {
            c2020Tk3.g(null);
        }
        this.e = null;
        C2020Tk2 c2020Tk4 = this.i;
        if (c2020Tk4 != null) {
            c2020Tk4.g(null);
        }
        this.i = null;
        f();
        g();
        this.j = false;
        return z;
    }

    public final void f() {
        try {
            MediaPlayer mediaPlayer = this.f;
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
            }
        } catch (Throwable unused) {
        }
        this.f = null;
        int i = this.h;
        if (i >= 0) {
            this.h = -1;
            try {
                Object systemService = this.a.getSystemService("audio");
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                if (audioManager != null) {
                    audioManager.setStreamVolume(4, i, 0);
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void g() {
        C2020Tk2 c2020Tk2 = this.g;
        String str = null;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        this.g = null;
        Object systemService = this.a.getSystemService("camera");
        CameraManager cameraManager = systemService instanceof CameraManager ? (CameraManager) systemService : null;
        if (cameraManager == null) {
            return;
        }
        try {
            for (String str2 : cameraManager.getCameraIdList()) {
                if (AbstractC2894ag3.b(cameraManager.getCameraCharacteristics(str2).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                    str = str2;
                    break;
                }
            }
            if (str != null) {
                cameraManager.setTorchMode(str, false);
            }
        } catch (Throwable unused) {
        }
    }
}
