package defpackage;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import android.util.Log;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: mo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6137mo implements InterfaceC8896x60 {
    public final /* synthetic */ int O;
    public boolean P;
    public int Q;
    public Object R;
    public Object S;

    public /* synthetic */ C6137mo() {
        this.O = 3;
    }

    public void a(C6912ph0 c6912ph0) {
        ((ArrayList) this.R).add(c6912ph0);
        c6912ph0.c = 0;
        c6912ph0.d = 0;
        c6912ph0.e = 0;
        c6912ph0.f = 0;
    }

    public C6137mo b() {
        Je3.c("execute parameter required", ((ES1) this.R) != null);
        return new C6137mo(this, (C7958tc0[]) this.S, this.P, this.Q);
    }

    public int c(boolean z) {
        if (this.P) {
            throw new IllegalStateException("commit already called");
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new C5769lR0());
            d(printWriter, true);
            printWriter.close();
        }
        this.P = true;
        C7398rW2 c7398rW2 = (C7398rW2) this.S;
        this.Q = -1;
        if (!z) {
            c7398rW2.getClass();
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        }
        synchronized (((ArrayList) c7398rW2.P)) {
            try {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.Q;
    }

    public void d(PrintWriter printWriter, boolean z) {
        String str;
        if (z) {
            printWriter.print("  ");
            printWriter.print("mName=");
            printWriter.print((String) null);
            printWriter.print(" mIndex=");
            printWriter.print(this.Q);
            printWriter.print(" mCommitted=");
            printWriter.println(this.P);
        }
        ArrayList arrayList = (ArrayList) this.R;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print("  ");
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C6912ph0 c6912ph0 = (C6912ph0) arrayList.get(i);
            switch (c6912ph0.a) {
                case 0:
                    str = "NULL";
                    break;
                case 1:
                    str = "ADD";
                    break;
                case 2:
                    str = "REPLACE";
                    break;
                case 3:
                    str = "REMOVE";
                    break;
                case 4:
                    str = "HIDE";
                    break;
                case 5:
                    str = "SHOW";
                    break;
                case 6:
                    str = "DETACH";
                    break;
                case 7:
                    str = "ATTACH";
                    break;
                case 8:
                    str = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str = "cmd=" + c6912ph0.a;
                    break;
            }
            printWriter.print("  ");
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str);
            printWriter.print(" ");
            printWriter.println(c6912ph0.b);
            if (z) {
                if (c6912ph0.c != 0 || c6912ph0.d != 0) {
                    printWriter.print("  ");
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(c6912ph0.c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(c6912ph0.d));
                }
                if (c6912ph0.e != 0 || c6912ph0.f != 0) {
                    printWriter.print("  ");
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(c6912ph0.e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(c6912ph0.f));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x009a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:48:0x00af  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:67:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.InterfaceC8896x60
    public InterfaceC9164y60 j(int i) {
        CamcorderProfile camcorderProfile;
        int i2;
        String str;
        int i3;
        int i4;
        int i5;
        String str2;
        C0774Hl c0774HlA;
        C0774Hl c0774HlE = null;
        if (!this.P) {
            return null;
        }
        int i6 = this.Q;
        if (!CamcorderProfile.hasProfile(i6, i)) {
            return null;
        }
        HashMap map = (HashMap) this.S;
        if (map.containsKey(Integer.valueOf(i))) {
            return (InterfaceC9164y60) map.get(Integer.valueOf(i));
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 31) {
            try {
                camcorderProfile = CamcorderProfile.get(i6, i);
            } catch (RuntimeException unused) {
                camcorderProfile = null;
            }
            if (camcorderProfile != null) {
                int i8 = camcorderProfile.duration;
                int i9 = camcorderProfile.fileFormat;
                ArrayList arrayList = new ArrayList();
                i2 = camcorderProfile.audioCodec;
                switch (i2) {
                    case 1:
                        str = "audio/3gpp";
                        break;
                    case 2:
                        str = "audio/amr-wb";
                        break;
                    case 3:
                    case 4:
                    case 5:
                        str = "audio/mp4a-latm";
                        break;
                    case 6:
                        str = "audio/vorbis";
                        break;
                    case 7:
                        str = "audio/opus";
                        break;
                    default:
                        str = "audio/none";
                        break;
                }
                String str3 = str;
                int i10 = camcorderProfile.audioBitRate;
                int i11 = camcorderProfile.audioSampleRate;
                int i12 = camcorderProfile.audioChannels;
                if (i2 != 3) {
                    i4 = 5;
                    if (i2 != 4) {
                        if (i2 != 5) {
                            i3 = -1;
                        } else {
                            i3 = 39;
                        }
                    }
                    arrayList.add(new C0670Gl(i2, i10, str3, i11, i12, i4));
                    ArrayList arrayList2 = new ArrayList();
                    i5 = camcorderProfile.videoCodec;
                    switch (i5) {
                        case 1:
                            str2 = "video/3gpp";
                            break;
                        case 2:
                            str2 = "video/avc";
                            break;
                        case 3:
                            str2 = "video/mp4v-es";
                            break;
                        case 4:
                            str2 = "video/x-vnd.on2.vp8";
                            break;
                        case 5:
                            str2 = "video/hevc";
                            break;
                        case 6:
                            str2 = "video/x-vnd.on2.vp9";
                            break;
                        case 7:
                            str2 = "video/dolby-vision";
                            break;
                        case 8:
                            str2 = "video/av01";
                            break;
                        default:
                            str2 = "video/none";
                            break;
                    }
                    arrayList2.add(new C0878Il(i5, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                    c0774HlE = C0774Hl.e(i8, i9, arrayList2, arrayList);
                } else {
                    i3 = 2;
                }
                i4 = i3;
                arrayList.add(new C0670Gl(i2, i10, str3, i11, i12, i4));
                ArrayList arrayList3 = new ArrayList();
                i5 = camcorderProfile.videoCodec;
                switch (i5) {
                    case 1:
                        str2 = "video/3gpp";
                        break;
                    case 2:
                        str2 = "video/avc";
                        break;
                    case 3:
                        str2 = "video/mp4v-es";
                        break;
                    case 4:
                        str2 = "video/x-vnd.on2.vp8";
                        break;
                    case 5:
                        str2 = "video/hevc";
                        break;
                    case 6:
                        str2 = "video/x-vnd.on2.vp9";
                        break;
                    case 7:
                        str2 = "video/dolby-vision";
                        break;
                    case 8:
                        str2 = "video/av01";
                        break;
                    default:
                        str2 = "video/none";
                        break;
                }
                arrayList3.add(new C0878Il(i5, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                c0774HlE = C0774Hl.e(i8, i9, arrayList3, arrayList);
            }
        } else {
            EncoderProfiles encoderProfilesA = AbstractC2693Zx.a((String) this.R, i);
            if (encoderProfilesA != null) {
                if (DZ.a.d(AD0.class) != null) {
                    camcorderProfile = CamcorderProfile.get(i6, i);
                    if (camcorderProfile != null) {
                        int i13 = camcorderProfile.duration;
                        int i14 = camcorderProfile.fileFormat;
                        ArrayList arrayList4 = new ArrayList();
                        i2 = camcorderProfile.audioCodec;
                        switch (i2) {
                            case 1:
                                str = "audio/3gpp";
                                break;
                            case 2:
                                str = "audio/amr-wb";
                                break;
                            case 3:
                            case 4:
                            case 5:
                                str = "audio/mp4a-latm";
                                break;
                            case 6:
                                str = "audio/vorbis";
                                break;
                            case 7:
                                str = "audio/opus";
                                break;
                            default:
                                str = "audio/none";
                                break;
                        }
                        String str4 = str;
                        int i15 = camcorderProfile.audioBitRate;
                        int i16 = camcorderProfile.audioSampleRate;
                        int i17 = camcorderProfile.audioChannels;
                        if (i2 != 3) {
                            i4 = 5;
                            if (i2 != 4) {
                                if (i2 != 5) {
                                    i3 = -1;
                                } else {
                                    i3 = 39;
                                }
                            }
                            arrayList4.add(new C0670Gl(i2, i15, str4, i16, i17, i4));
                            ArrayList arrayList5 = new ArrayList();
                            i5 = camcorderProfile.videoCodec;
                            switch (i5) {
                                case 1:
                                    str2 = "video/3gpp";
                                    break;
                                case 2:
                                    str2 = "video/avc";
                                    break;
                                case 3:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 4:
                                    str2 = "video/x-vnd.on2.vp8";
                                    break;
                                case 5:
                                    str2 = "video/hevc";
                                    break;
                                case 6:
                                    str2 = "video/x-vnd.on2.vp9";
                                    break;
                                case 7:
                                    str2 = "video/dolby-vision";
                                    break;
                                case 8:
                                    str2 = "video/av01";
                                    break;
                                default:
                                    str2 = "video/none";
                                    break;
                            }
                            arrayList5.add(new C0878Il(i5, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                            c0774HlE = C0774Hl.e(i13, i14, arrayList5, arrayList4);
                        } else {
                            i3 = 2;
                        }
                        i4 = i3;
                        arrayList4.add(new C0670Gl(i2, i15, str4, i16, i17, i4));
                        ArrayList arrayList6 = new ArrayList();
                        i5 = camcorderProfile.videoCodec;
                        switch (i5) {
                            case 1:
                                str2 = "video/3gpp";
                                break;
                            case 2:
                                str2 = "video/avc";
                                break;
                            case 3:
                                str2 = "video/mp4v-es";
                                break;
                            case 4:
                                str2 = "video/x-vnd.on2.vp8";
                                break;
                            case 5:
                                str2 = "video/hevc";
                                break;
                            case 6:
                                str2 = "video/x-vnd.on2.vp9";
                                break;
                            case 7:
                                str2 = "video/dolby-vision";
                                break;
                            case 8:
                                str2 = "video/av01";
                                break;
                            default:
                                str2 = "video/none";
                                break;
                        }
                        arrayList6.add(new C0878Il(i5, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                        c0774HlE = C0774Hl.e(i13, i14, arrayList6, arrayList4);
                    }
                } else {
                    try {
                        if (i7 >= 33) {
                            c0774HlA = A60.a(encoderProfilesA);
                        } else {
                            if (i7 < 31) {
                                throw new RuntimeException("Unable to call from(EncoderProfiles) on API " + i7 + ". Version 31 or higher required.");
                            }
                            c0774HlA = AbstractC9432z60.a(encoderProfilesA);
                        }
                        c0774HlE = c0774HlA;
                    } catch (NullPointerException unused2) {
                        camcorderProfile = CamcorderProfile.get(i6, i);
                        if (camcorderProfile != null) {
                            int i18 = camcorderProfile.duration;
                            int i19 = camcorderProfile.fileFormat;
                            ArrayList arrayList7 = new ArrayList();
                            i2 = camcorderProfile.audioCodec;
                            switch (i2) {
                                case 1:
                                    str = "audio/3gpp";
                                    break;
                                case 2:
                                    str = "audio/amr-wb";
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    str = "audio/mp4a-latm";
                                    break;
                                case 6:
                                    str = "audio/vorbis";
                                    break;
                                case 7:
                                    str = "audio/opus";
                                    break;
                                default:
                                    str = "audio/none";
                                    break;
                            }
                            String str5 = str;
                            int i110 = camcorderProfile.audioBitRate;
                            int i111 = camcorderProfile.audioSampleRate;
                            int i112 = camcorderProfile.audioChannels;
                            if (i2 != 3) {
                                i4 = 5;
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        i3 = -1;
                                    } else {
                                        i3 = 39;
                                    }
                                }
                                arrayList7.add(new C0670Gl(i2, i110, str5, i111, i112, i4));
                                ArrayList arrayList8 = new ArrayList();
                                i5 = camcorderProfile.videoCodec;
                                switch (i5) {
                                    case 1:
                                        str2 = "video/3gpp";
                                        break;
                                    case 2:
                                        str2 = "video/avc";
                                        break;
                                    case 3:
                                        str2 = "video/mp4v-es";
                                        break;
                                    case 4:
                                        str2 = "video/x-vnd.on2.vp8";
                                        break;
                                    case 5:
                                        str2 = "video/hevc";
                                        break;
                                    case 6:
                                        str2 = "video/x-vnd.on2.vp9";
                                        break;
                                    case 7:
                                        str2 = "video/dolby-vision";
                                        break;
                                    case 8:
                                        str2 = "video/av01";
                                        break;
                                    default:
                                        str2 = "video/none";
                                        break;
                                }
                                arrayList8.add(new C0878Il(i5, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                                c0774HlE = C0774Hl.e(i18, i19, arrayList8, arrayList7);
                            } else {
                                i3 = 2;
                            }
                            i4 = i3;
                            arrayList7.add(new C0670Gl(i2, i110, str5, i111, i112, i4));
                            ArrayList arrayList9 = new ArrayList();
                            i5 = camcorderProfile.videoCodec;
                            switch (i5) {
                                case 1:
                                    str2 = "video/3gpp";
                                    break;
                                case 2:
                                    str2 = "video/avc";
                                    break;
                                case 3:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 4:
                                    str2 = "video/x-vnd.on2.vp8";
                                    break;
                                case 5:
                                    str2 = "video/hevc";
                                    break;
                                case 6:
                                    str2 = "video/x-vnd.on2.vp9";
                                    break;
                                case 7:
                                    str2 = "video/dolby-vision";
                                    break;
                                case 8:
                                    str2 = "video/av01";
                                    break;
                                default:
                                    str2 = "video/none";
                                    break;
                            }
                            arrayList9.add(new C0878Il(i5, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                            c0774HlE = C0774Hl.e(i18, i19, arrayList9, arrayList7);
                        }
                    }
                }
            }
        }
        map.put(Integer.valueOf(i), c0774HlE);
        return c0774HlE;
    }

    @Override // defpackage.InterfaceC8896x60
    public boolean o(int i) {
        if (this.P) {
            return CamcorderProfile.hasProfile(this.Q, i);
        }
        return false;
    }

    public String toString() {
        switch (this.O) {
            case 0:
                StringBuilder sb = new StringBuilder(128);
                sb.append("BackStackEntry{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                if (this.Q >= 0) {
                    sb.append(" #");
                    sb.append(this.Q);
                }
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C6137mo(C6137mo c6137mo, C7958tc0[] c7958tc0Arr, boolean z, int i) {
        this.O = 4;
        this.S = c6137mo;
        this.R = c7958tc0Arr;
        boolean z2 = false;
        if (c7958tc0Arr != null && z) {
            z2 = true;
        }
        this.P = z2;
        this.Q = i;
    }

    public C6137mo(String str) {
        boolean z;
        int i;
        this.O = 1;
        this.S = new HashMap();
        this.R = str;
        try {
            i = Integer.parseInt(str);
            z = true;
        } catch (NumberFormatException unused) {
            z = false;
            i = -1;
        }
        this.P = z;
        this.Q = i;
    }

    public C6137mo(C7398rW2 c7398rW2) {
        this.O = 0;
        c7398rW2.w();
        this.R = new ArrayList();
        this.Q = -1;
        this.S = c7398rW2;
    }

    public C6137mo(int i, C6405no c6405no, boolean z, String str) {
        this.O = 2;
        this.Q = i;
        this.R = c6405no;
        this.P = z;
        this.S = str;
    }
}
