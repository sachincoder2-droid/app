package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/* JADX INFO: renamed from: kn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5597kn {
    public boolean a;

    public static C6504oA a(C6504oA c6504oA) {
        C6236nA c6236nA = new C6236nA();
        c6236nA.c = c6504oA.c;
        Iterator it = Collections.unmodifiableList(c6504oA.a).iterator();
        while (it.hasNext()) {
            c6236nA.a.add((SX) it.next());
        }
        c6236nA.c(c6504oA.b);
        C2911ak1 c2911ak1G = C2911ak1.g();
        c2911ak1G.p(C3500cy.N(CaptureRequest.FLASH_MODE), 0);
        c6236nA.c(new C3500cy(C7239qv1.e(c2911ak1G), 14));
        return c6236nA.d();
    }

    public static String c(MediaFormat mediaFormat, MediaCodecInfo[] mediaCodecInfoArr) throws Throwable {
        Integer numValueOf;
        int iIntValue;
        String string = mediaFormat.getString("mime");
        Integer num = null;
        if (string == null) {
            return null;
        }
        int length = mediaCodecInfoArr.length;
        for (int i = 0; i < length; i++) {
            MediaCodecInfo mediaCodecInfo = mediaCodecInfoArr[i];
            if (mediaCodecInfo.isEncoder()) {
                try {
                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(string);
                    boolean z = true;
                    Re3.b("MIME type is not supported", capabilitiesForType != null);
                    if (mediaFormat.containsKey("bitrate")) {
                        MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                        if (videoCapabilities == null) {
                            z = false;
                        }
                        Re3.b("Not video codec", z);
                        numValueOf = Integer.valueOf(mediaFormat.getInteger("bitrate"));
                        try {
                            iIntValue = ((Integer) videoCapabilities.getBitrateRange().clamp(numValueOf)).intValue();
                            mediaFormat.setInteger("bitrate", iIntValue);
                        } catch (IllegalArgumentException unused) {
                            if (numValueOf != null) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            num = numValueOf;
                            if (num != null) {
                                mediaFormat.setInteger("bitrate", num.intValue());
                            }
                            throw th;
                        }
                    } else {
                        iIntValue = -1;
                        numValueOf = null;
                    }
                    if (capabilitiesForType.isFormatSupported(mediaFormat)) {
                        String.format("No encoder found that supports requested bitrate. Adjusting bitrate to nearest supported bitrate [requested: %dbps, nearest: %dbps]", numValueOf, Integer.valueOf(iIntValue));
                        String name = mediaCodecInfo.getName();
                        if (numValueOf != null) {
                            mediaFormat.setInteger("bitrate", numValueOf.intValue());
                        }
                        return name;
                    }
                    if (numValueOf != null) {
                        mediaFormat.setInteger("bitrate", numValueOf.intValue());
                    }
                } catch (IllegalArgumentException unused2) {
                    numValueOf = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:101:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:108:0x021f  */
    /* JADX WARN: Code duplicated, block: B:111:0x022a A[LOOP:1: B:109:0x0224->B:111:0x022a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:126:0x020d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071  */
    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:67:0x0100  */
    /* JADX WARN: Code duplicated, block: B:80:0x0140  */
    /* JADX WARN: Code duplicated, block: B:81:0x0142  */
    /* JADX WARN: Code duplicated, block: B:83:0x0148  */
    /* JADX WARN: Code duplicated, block: B:87:0x015d  */
    /* JADX WARN: Code duplicated, block: B:92:0x018b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0195 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0197  */
    /* JADX WARN: Code duplicated, block: B:97:0x0199  */
    /* JADX WARN: Multi-variable type inference failed */
    public MediaCodec b(MediaFormat mediaFormat) throws Throwable {
        String str;
        boolean z;
        String string;
        int integer;
        boolean zEqualsIgnoreCase;
        StringBuilder sb;
        String string2;
        MediaCodecInfo[] codecInfos;
        int length;
        int i;
        String strH;
        Scanner scanner;
        MediaCodecInfo mediaCodecInfo;
        boolean z2;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        boolean z3;
        int i2 = 1;
        MediaCodecList mediaCodecList = new MediaCodecList(1);
        Integer num = null;
        try {
            if (this.a && mediaFormat.containsKey("frame-rate")) {
                Integer numValueOf = Integer.valueOf(mediaFormat.getInteger("frame-rate"));
                try {
                    mediaFormat.setString("frame-rate", null);
                    num = numValueOf;
                } catch (Throwable th) {
                    th = th;
                    num = numValueOf;
                    if (num != null) {
                        mediaFormat.setInteger("frame-rate", num.intValue());
                    }
                    throw th;
                }
            }
            String strFindEncoderForFormat = mediaCodecList.findEncoderForFormat(mediaFormat);
            if (strFindEncoderForFormat == null) {
                strFindEncoderForFormat = c(mediaFormat, mediaCodecList.getCodecInfos());
            }
            String str2 = strFindEncoderForFormat;
            if (num != null) {
                mediaFormat.setInteger("frame-rate", num.intValue());
            }
            try {
                if (!TextUtils.isEmpty(str2)) {
                    return MediaCodec.createByCodecName(str2);
                }
                String string3 = mediaFormat.getString("mime");
                MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(string3);
                D03.e(string3, mediaCodecCreateEncoderByType, mediaFormat);
                mediaFormat.toString();
                return mediaCodecCreateEncoderByType;
            } catch (IOException e) {
                e = e;
                if (((C5285jd1) BZ.a.d(C5285jd1.class)) == null) {
                    zEqualsIgnoreCase = false;
                } else {
                    List list = C5285jd1.a;
                    str = Build.BRAND;
                    if (("Nokia".equalsIgnoreCase(str) || !"Nokia 1".equalsIgnoreCase(Build.MODEL)) && !(("motorola".equalsIgnoreCase(str) && "moto c".equalsIgnoreCase(Build.MODEL)) || (("infinix".equalsIgnoreCase(str) && "infinix x650".equalsIgnoreCase(Build.MODEL)) || (("LGE".equalsIgnoreCase(str) && "LG-X230".equalsIgnoreCase(Build.MODEL)) || ("positivo".equalsIgnoreCase(str) && "twist 2 pro".equalsIgnoreCase(Build.MODEL)))))) {
                        if ("Huawei".equalsIgnoreCase(str) || !"mha-l29".equalsIgnoreCase(Build.MODEL)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z || ("Redmi".equalsIgnoreCase(str) && "Redmi Note 8 Pro".equalsIgnoreCase(Build.MODEL))) {
                            string = mediaFormat.getString("mime");
                            if (string != null && string.contains("video/")) {
                                integer = mediaFormat.getInteger("width");
                                int integer2 = mediaFormat.getInteger("height");
                                if (integer != 3840 && integer2 == 2160) {
                                    zEqualsIgnoreCase = true;
                                }
                            }
                            zEqualsIgnoreCase = false;
                        } else {
                            if (C5285jd1.a.contains(Build.MODEL.toLowerCase(Locale.US)) && "video/avc".equalsIgnoreCase(mediaFormat.getString("mime"))) {
                                int integer3 = mediaFormat.getInteger("width");
                                int integer4 = mediaFormat.getInteger("height");
                                if (integer3 == 1920 && integer4 == 1080) {
                                    zEqualsIgnoreCase = true;
                                }
                            }
                            zEqualsIgnoreCase = false;
                        }
                    } else {
                        zEqualsIgnoreCase = "video/mp4v-es".equalsIgnoreCase(mediaFormat.getString("mime"));
                    }
                }
                sb = new StringBuilder();
                sb.append("[Start] Dump MediaCodecList for mediaFormat " + mediaFormat);
                sb.append("\n");
                string2 = mediaFormat.getString("mime");
                codecInfos = mediaCodecList.getCodecInfos();
                length = codecInfos.length;
                for (i = 0; i < length; i += i2) {
                    mediaCodecInfo = codecInfos[i];
                    if (mediaCodecInfo.isEncoder()) {
                        if (string2 != null) {
                            z2 = i2;
                        } else {
                            z2 = 0;
                        }
                        try {
                            Re3.c(z2);
                            capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(string2);
                            if (capabilitiesForType != null) {
                                z3 = i2;
                            } else {
                                z3 = 0;
                            }
                            Re3.c(z3);
                            sb.append("[Start] [" + mediaCodecInfo.getName() + "]");
                            sb.append("\n");
                            D03.f(sb, capabilitiesForType, mediaFormat);
                            sb.append("[End] [" + mediaCodecInfo.getName() + "]");
                            sb.append("\n");
                        } catch (IllegalArgumentException unused) {
                            sb.append("[" + mediaCodecInfo.getName() + "] does not support mime " + string2);
                            sb.append("\n");
                        }
                        i2 = 1;
                    }
                }
                strH = NK.h(sb, "[End] Dump MediaCodecList", "\n");
                if (AbstractC5045ii3.a(4, "DebugUtils")) {
                    scanner = new Scanner(strH);
                    while (scanner.hasNextLine()) {
                        scanner.nextLine();
                    }
                }
                throw new C8660wD0("Encoder cannot created: " + str2 + ", isMediaFormatInQuirk: " + zEqualsIgnoreCase + "\n" + strH, e);
            } catch (IllegalArgumentException e2) {
                e = e2;
                if (((C5285jd1) BZ.a.d(C5285jd1.class)) == null) {
                    zEqualsIgnoreCase = false;
                } else {
                    List list2 = C5285jd1.a;
                    str = Build.BRAND;
                    if ("Nokia".equalsIgnoreCase(str)) {
                        if ("Huawei".equalsIgnoreCase(str)) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            string = mediaFormat.getString("mime");
                            if (string != null) {
                                integer = mediaFormat.getInteger("width");
                                int integer5 = mediaFormat.getInteger("height");
                                if (integer != 3840) {
                                }
                            }
                            zEqualsIgnoreCase = false;
                        } else {
                            string = mediaFormat.getString("mime");
                            if (string != null) {
                                integer = mediaFormat.getInteger("width");
                                int integer6 = mediaFormat.getInteger("height");
                                if (integer != 3840) {
                                }
                            }
                            zEqualsIgnoreCase = false;
                        }
                    } else {
                        if ("Huawei".equalsIgnoreCase(str)) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            string = mediaFormat.getString("mime");
                            if (string != null) {
                                integer = mediaFormat.getInteger("width");
                                int integer7 = mediaFormat.getInteger("height");
                                if (integer != 3840) {
                                }
                            }
                            zEqualsIgnoreCase = false;
                        } else {
                            string = mediaFormat.getString("mime");
                            if (string != null) {
                                integer = mediaFormat.getInteger("width");
                                int integer8 = mediaFormat.getInteger("height");
                                if (integer != 3840) {
                                }
                            }
                            zEqualsIgnoreCase = false;
                        }
                    }
                }
                sb = new StringBuilder();
                sb.append("[Start] Dump MediaCodecList for mediaFormat " + mediaFormat);
                sb.append("\n");
                string2 = mediaFormat.getString("mime");
                codecInfos = mediaCodecList.getCodecInfos();
                length = codecInfos.length;
                while (i < length) {
                    mediaCodecInfo = codecInfos[i];
                    if (mediaCodecInfo.isEncoder()) {
                        if (string2 != null) {
                            z2 = i2;
                        } else {
                            z2 = 0;
                        }
                        Re3.c(z2);
                        capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(string2);
                        if (capabilitiesForType != null) {
                            z3 = i2;
                        } else {
                            z3 = 0;
                        }
                        Re3.c(z3);
                        sb.append("[Start] [" + mediaCodecInfo.getName() + "]");
                        sb.append("\n");
                        D03.f(sb, capabilitiesForType, mediaFormat);
                        sb.append("[End] [" + mediaCodecInfo.getName() + "]");
                        sb.append("\n");
                        i2 = 1;
                    }
                }
                strH = NK.h(sb, "[End] Dump MediaCodecList", "\n");
                if (AbstractC5045ii3.a(4, "DebugUtils")) {
                    scanner = new Scanner(strH);
                    while (scanner.hasNextLine()) {
                        scanner.nextLine();
                    }
                }
                throw new C8660wD0("Encoder cannot created: " + str2 + ", isMediaFormatInQuirk: " + zEqualsIgnoreCase + "\n" + strH, e);
            } catch (NullPointerException e3) {
                e = e3;
                if (((C5285jd1) BZ.a.d(C5285jd1.class)) == null) {
                    zEqualsIgnoreCase = false;
                } else {
                    List list3 = C5285jd1.a;
                    str = Build.BRAND;
                    if ("Nokia".equalsIgnoreCase(str)) {
                        if ("Huawei".equalsIgnoreCase(str)) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            string = mediaFormat.getString("mime");
                            if (string != null) {
                                integer = mediaFormat.getInteger("width");
                                int integer9 = mediaFormat.getInteger("height");
                                if (integer != 3840) {
                                }
                            }
                            zEqualsIgnoreCase = false;
                        } else {
                            string = mediaFormat.getString("mime");
                            if (string != null) {
                                integer = mediaFormat.getInteger("width");
                                int integer10 = mediaFormat.getInteger("height");
                                if (integer != 3840) {
                                }
                            }
                            zEqualsIgnoreCase = false;
                        }
                    } else {
                        if ("Huawei".equalsIgnoreCase(str)) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            string = mediaFormat.getString("mime");
                            if (string != null) {
                                integer = mediaFormat.getInteger("width");
                                int integer11 = mediaFormat.getInteger("height");
                                if (integer != 3840) {
                                }
                            }
                            zEqualsIgnoreCase = false;
                        } else {
                            string = mediaFormat.getString("mime");
                            if (string != null) {
                                integer = mediaFormat.getInteger("width");
                                int integer12 = mediaFormat.getInteger("height");
                                if (integer != 3840) {
                                }
                            }
                            zEqualsIgnoreCase = false;
                        }
                    }
                }
                sb = new StringBuilder();
                sb.append("[Start] Dump MediaCodecList for mediaFormat " + mediaFormat);
                sb.append("\n");
                string2 = mediaFormat.getString("mime");
                codecInfos = mediaCodecList.getCodecInfos();
                length = codecInfos.length;
                while (i < length) {
                    mediaCodecInfo = codecInfos[i];
                    if (mediaCodecInfo.isEncoder()) {
                        if (string2 != null) {
                            z2 = i2;
                        } else {
                            z2 = 0;
                        }
                        Re3.c(z2);
                        capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(string2);
                        if (capabilitiesForType != null) {
                            z3 = i2;
                        } else {
                            z3 = 0;
                        }
                        Re3.c(z3);
                        sb.append("[Start] [" + mediaCodecInfo.getName() + "]");
                        sb.append("\n");
                        D03.f(sb, capabilitiesForType, mediaFormat);
                        sb.append("[End] [" + mediaCodecInfo.getName() + "]");
                        sb.append("\n");
                        i2 = 1;
                    }
                }
                strH = NK.h(sb, "[End] Dump MediaCodecList", "\n");
                if (AbstractC5045ii3.a(4, "DebugUtils")) {
                    scanner = new Scanner(strH);
                    while (scanner.hasNextLine()) {
                        scanner.nextLine();
                    }
                }
                throw new C8660wD0("Encoder cannot created: " + str2 + ", isMediaFormatInQuirk: " + zEqualsIgnoreCase + "\n" + strH, e);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean d(ArrayList arrayList, boolean z) {
        if (!this.a || !z) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) ((CaptureRequest) it.next()).get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }

    public boolean e(ArrayList arrayList, boolean z) {
        if (this.a && z) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) ((CaptureRequest) it.next()).get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                if (iIntValue == 2 || iIntValue == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public C5597kn(int i) {
        switch (i) {
            case 5:
                this.a = ((C9347ym2) DZ.a.d(C9347ym2.class)) != null;
                break;
            case 6:
                this.a = AZ.a.d(C0273Cp2.class) != null;
                break;
            case 7:
                this.a = DZ.a.d(C2771aD2.class) != null;
                break;
            default:
                this.a = false;
                break;
        }
    }
}
