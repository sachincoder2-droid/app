package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class OP2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public NO2 S;
    public ByteArrayOutputStream T;
    public long U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ UP2 X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OP2(UP2 up2, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = up2;
        this.Y = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((OP2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        OP2 op2 = new OP2(this.X, this.Y, interfaceC4174fU);
        op2.W = obj;
        return op2;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x02d3 A[Catch: all -> 0x0234, Exception -> 0x02a5, TryCatch #17 {all -> 0x0234, blocks: (B:100:0x01ee, B:102:0x0206, B:105:0x0219, B:107:0x0221, B:120:0x024a, B:122:0x0250, B:124:0x0256, B:130:0x026b, B:132:0x027e, B:134:0x0284, B:136:0x0291, B:146:0x02cd, B:148:0x02d3, B:150:0x02d9, B:152:0x02dd, B:154:0x02f0, B:158:0x02fa, B:159:0x02fd, B:163:0x0308, B:167:0x0318, B:169:0x031e, B:171:0x0324, B:173:0x032a, B:139:0x02a8, B:305:0x0630), top: B:378:0x01ee }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02f0 A[Catch: all -> 0x0234, Exception -> 0x02a5, TryCatch #17 {all -> 0x0234, blocks: (B:100:0x01ee, B:102:0x0206, B:105:0x0219, B:107:0x0221, B:120:0x024a, B:122:0x0250, B:124:0x0256, B:130:0x026b, B:132:0x027e, B:134:0x0284, B:136:0x0291, B:146:0x02cd, B:148:0x02d3, B:150:0x02d9, B:152:0x02dd, B:154:0x02f0, B:158:0x02fa, B:159:0x02fd, B:163:0x0308, B:167:0x0318, B:169:0x031e, B:171:0x0324, B:173:0x032a, B:139:0x02a8, B:305:0x0630), top: B:378:0x01ee }] */
    /* JADX WARN: Code duplicated, block: B:156:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:157:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:158:0x02fa A[Catch: all -> 0x0234, Exception -> 0x02a5, TryCatch #17 {all -> 0x0234, blocks: (B:100:0x01ee, B:102:0x0206, B:105:0x0219, B:107:0x0221, B:120:0x024a, B:122:0x0250, B:124:0x0256, B:130:0x026b, B:132:0x027e, B:134:0x0284, B:136:0x0291, B:146:0x02cd, B:148:0x02d3, B:150:0x02d9, B:152:0x02dd, B:154:0x02f0, B:158:0x02fa, B:159:0x02fd, B:163:0x0308, B:167:0x0318, B:169:0x031e, B:171:0x0324, B:173:0x032a, B:139:0x02a8, B:305:0x0630), top: B:378:0x01ee }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0303  */
    /* JADX WARN: Code duplicated, block: B:162:0x0307  */
    /* JADX WARN: Code duplicated, block: B:165:0x0315  */
    /* JADX WARN: Code duplicated, block: B:167:0x0318 A[Catch: all -> 0x0234, Exception -> 0x02a5, TryCatch #17 {all -> 0x0234, blocks: (B:100:0x01ee, B:102:0x0206, B:105:0x0219, B:107:0x0221, B:120:0x024a, B:122:0x0250, B:124:0x0256, B:130:0x026b, B:132:0x027e, B:134:0x0284, B:136:0x0291, B:146:0x02cd, B:148:0x02d3, B:150:0x02d9, B:152:0x02dd, B:154:0x02f0, B:158:0x02fa, B:159:0x02fd, B:163:0x0308, B:167:0x0318, B:169:0x031e, B:171:0x0324, B:173:0x032a, B:139:0x02a8, B:305:0x0630), top: B:378:0x01ee }] */
    /* JADX WARN: Code duplicated, block: B:262:0x051c  */
    /* JADX WARN: Code duplicated, block: B:263:0x0525  */
    /* JADX WARN: Code duplicated, block: B:265:0x0532  */
    /* JADX WARN: Code duplicated, block: B:266:0x053b  */
    /* JADX WARN: Code duplicated, block: B:268:0x0540  */
    /* JADX WARN: Code duplicated, block: B:271:0x0554  */
    /* JADX WARN: Code duplicated, block: B:273:0x055b  */
    /* JADX WARN: Code duplicated, block: B:274:0x0564  */
    /* JADX WARN: Code duplicated, block: B:288:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:289:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:315:0x0663  */
    /* JADX WARN: Code duplicated, block: B:317:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:319:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:321:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:323:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:325:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:326:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:328:0x06da  */
    /* JADX WARN: Code duplicated, block: B:329:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:331:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:333:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:334:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:336:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:338:0x071d  */
    /* JADX WARN: Code duplicated, block: B:416:0x030b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x017c  */
    /* JADX WARN: Instruction removed from duplicated block: B:336:0x06fc, please report this as an issue */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XO2 xo2;
        Object next;
        NO2 no2;
        Object nu1;
        ByteArrayOutputStream byteArrayOutputStream;
        Object objH;
        NO2 no3;
        long j;
        int i;
        int i2;
        Object nu2;
        Object nu3;
        NO2 no4;
        MO2 mo2;
        MO2 mo3;
        Object obj2;
        XO2 xo3;
        Object c7506rv1;
        ArrayList arrayList;
        C2663Zp1 c2663Zp1;
        byte[] bArr;
        Charset charset;
        byte[] bArr2;
        long j2;
        int iDequeueOutputBuffer;
        ByteBuffer byteBuffer;
        ByteBuffer outputBuffer;
        boolean z;
        int i3;
        byte[] bArr3;
        Integer numD;
        NO2 no5;
        String str;
        int iC;
        String strE;
        XU xu = XU.O;
        int i4 = this.V;
        MO2 mo4 = MO2.ENCODER_UNAVAILABLE;
        if (i4 == 0) {
            Gg3.i(obj);
            xo2 = Df3.a;
            MO2 mo5 = MO2.NO_VOICE;
            if (xo2 == null) {
                return new CP2(mo5);
            }
            Set set = OO2.a;
            String str2 = xo2.b;
            Set setKeySet = xo2.d.keySet();
            Set set2 = OO2.a;
            if (set2.contains(str2) && setKeySet.contains(str2)) {
                no2 = new NO2(str2, 1);
            } else if (setKeySet.contains("gemini_tts")) {
                no2 = new NO2("gemini_tts", str2.equals("live") ? 2 : 3);
            } else {
                Iterator it = setKeySet.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!set2.contains((String) next));
                String str3 = (String) next;
                no2 = str3 == null ? null : new NO2(str3, 3);
            }
            if (no2 == null) {
                return new CP2(mo5);
            }
            if (!G93.g()) {
                return new CP2(mo4);
            }
            try {
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) xo2.d.get(no2.a);
                nu1 = interfaceC0035Ai0 != null ? (InterfaceC6031mP2) interfaceC0035Ai0.a() : null;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            InterfaceC6031mP2 interfaceC6031mP2 = (InterfaceC6031mP2) nu1;
            if (interfaceC6031mP2 == null) {
                return new CP2(mo5);
            }
            byteArrayOutputStream = new ByteArrayOutputStream();
            ArrayList arrayList2 = new ArrayList();
            long jCurrentTimeMillis = System.currentTimeMillis();
            NP2 np2 = new NP2(this.Y, interfaceC6031mP2, arrayList2, byteArrayOutputStream, null);
            this.W = xo2;
            this.S = no2;
            this.T = byteArrayOutputStream;
            this.U = jCurrentTimeMillis;
            this.V = 1;
            objH = AbstractC8746wY2.h(np2, this);
            if (objH == xu) {
                return xu;
            }
            no3 = no2;
            j = jCurrentTimeMillis;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.U;
            byteArrayOutputStream = this.T;
            no3 = this.S;
            xo2 = (XO2) this.W;
            Gg3.i(obj);
            objH = obj;
        }
        C7095qN2 c7095qN2 = (C7095qN2) objH;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
        MO2 mo6 = MO2.RENDER_FAILED;
        if (c7095qN2 != null || byteArrayOutputStream.size() < 16000) {
            File file = AbstractC3806e6.a;
            StringBuilder sbN = AbstractC0094Ax.n("VOICENOTE render failed voice=", no3.a, " kind=", (c7095qN2 == null || (i2 = c7095qN2.a) == 0) ? "short" : AbstractC7055qD2.q(i2).toLowerCase(Locale.ROOT), " ms=");
            sbN.append(jCurrentTimeMillis2);
            AbstractC3806e6.c(sbN.toString());
            String lowerCase = (c7095qN2 == null || (i = c7095qN2.a) == 0) ? null : AbstractC7055qD2.q(i).toLowerCase(Locale.ROOT);
            if (lowerCase == null) {
                lowerCase = "";
            }
            return new CP2(mo6, lowerCase);
        }
        File file2 = new File(this.X.a.getCacheDir(), "voicenote");
        file2.mkdirs();
        this.X.getClass();
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles != null) {
            for (File file3 : fileArrListFiles) {
                if (jCurrentTimeMillis3 - file3.lastModified() > 660000) {
                    file3.delete();
                }
            }
        }
        File file4 = new File(file2, AbstractC2951au1.f(System.currentTimeMillis(), "voice-note-", ".opus"));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        boolean zG = G93.g();
        Object obj3 = C8042tv1.b;
        if (zG) {
            if (byteArray.length < 2) {
                c7506rv1 = new C7506rv1("empty");
                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                no4 = no3;
                mo2 = mo4;
                mo3 = mo6;
            } else {
                MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/opus", 24000, 1);
                mediaFormatCreateAudioFormat.setInteger("bitrate", 32000);
                mediaFormatCreateAudioFormat.setInteger("max-input-size", 65536);
                try {
                    nu2 = new MediaCodecList(0).findEncoderForFormat(mediaFormatCreateAudioFormat);
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                if (nu2 instanceof NU1) {
                    nu2 = null;
                }
                String str4 = (String) nu2;
                if (str4 == null) {
                    jCurrentTimeMillis2 = jCurrentTimeMillis2;
                    no4 = no3;
                    mo2 = mo4;
                    mo3 = mo6;
                    c7506rv1 = obj3;
                    obj2 = c7506rv1;
                } else {
                    try {
                        nu3 = MediaCodec.createByCodecName(str4);
                    } catch (Throwable th3) {
                        nu3 = new NU1(th3);
                    }
                    if (OU1.a(nu3) == null) {
                        MediaCodec mediaCodec = (MediaCodec) nu3;
                        ArrayList arrayList3 = new ArrayList();
                        try {
                            try {
                                mediaCodec.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
                                mediaCodec.start();
                                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                no4 = no3;
                                double d = ((double) 48000) / 1000000.0d;
                                try {
                                    long jCurrentTimeMillis4 = System.currentTimeMillis() + 20000;
                                    mo3 = mo6;
                                    int i5 = 0;
                                    boolean z2 = false;
                                    boolean z3 = false;
                                    Integer numD2 = null;
                                    while (true) {
                                        if (z2) {
                                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                            mo2 = mo4;
                                            obj2 = obj3;
                                            xo3 = xo2;
                                            try {
                                                mediaCodec.stop();
                                            } catch (Throwable unused) {
                                            }
                                            try {
                                                mediaCodec.release();
                                            } catch (Throwable unused2) {
                                            }
                                            if (arrayList3.isEmpty()) {
                                                c7506rv1 = new C7506rv1("no_packets");
                                            } else {
                                                File parentFile = file4.getParentFile();
                                                if (parentFile != null) {
                                                    parentFile.mkdirs();
                                                }
                                                int iNanoTime = (int) (System.nanoTime() & 2147483647L);
                                                try {
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file4);
                                                    try {
                                                        C3203bq1 c3203bq1 = new C3203bq1(fileOutputStream, iNanoTime, numD2 != null ? numD2.intValue() : 312);
                                                        Iterator it2 = arrayList3.iterator();
                                                        int i6 = 0;
                                                        while (it2.hasNext()) {
                                                            if (!c3203bq1.a((byte[]) it2.next())) {
                                                                i6++;
                                                            }
                                                        }
                                                        ArrayList arrayList4 = c3203bq1.d;
                                                        arrayList4.isEmpty();
                                                        c3203bq1.b(4, c3203bq1.g, AbstractC6552oM.q0(arrayList4));
                                                        arrayList4.clear();
                                                        c3203bq1.e = 0;
                                                        c3203bq1.f = 0;
                                                        c3203bq1.a.flush();
                                                        if (i6 > 0) {
                                                            File file5 = AbstractC3806e6.a;
                                                            AbstractC3806e6.c("VOICENOTE encode refused_packets=" + i6);
                                                        }
                                                        ArrayList arrayList5 = null;
                                                        AbstractC8254uh3.a(fileOutputStream, null);
                                                        int[] iArr = AbstractC3470cq1.a;
                                                        byte[] bArrK = AbstractC3946ed0.k(file4);
                                                        ArrayList arrayList6 = new ArrayList();
                                                        int i7 = 0;
                                                        while (true) {
                                                            if (i7 >= bArrK.length) {
                                                                arrayList = arrayList6;
                                                                break;
                                                            }
                                                            if (bArrK.length - i7 >= 27) {
                                                                if (bArrK[i7] != 79 || bArrK[i7 + 1] != 103 || bArrK[i7 + 2] != 103 || bArrK[i7 + 3] != 83) {
                                                                    arrayList = null;
                                                                    break;
                                                                }
                                                                int i8 = bArrK[i7 + 26] & 255;
                                                                if (bArrK.length - i7 >= i8 + 27) {
                                                                    int[] iArr2 = new int[i8];
                                                                    for (int i9 = 0; i9 < i8; i9++) {
                                                                        iArr2[i9] = bArrK[i7 + 27 + i9] & 255;
                                                                    }
                                                                    int i10 = i7 + 27 + i8;
                                                                    int iL = AbstractC0450Ei.L(iArr2) + i10;
                                                                    if (iL <= bArrK.length) {
                                                                        byte[] bArrR = AbstractC0450Ei.r(bArrK, i7, iL);
                                                                        long jB = AbstractC3470cq1.b(22, bArrR);
                                                                        for (int i11 = 22; i11 < 26; i11++) {
                                                                            bArrR[i11] = 0;
                                                                        }
                                                                        boolean z4 = (((long) AbstractC3470cq1.a(bArrR)) & 4294967295L) == jB;
                                                                        ArrayList arrayList7 = new ArrayList();
                                                                        int i12 = i10;
                                                                        for (int i13 = 0; i13 < i8; i13++) {
                                                                            int i14 = iArr2[i13];
                                                                            i10 += i14;
                                                                            if (i14 < 255) {
                                                                                arrayList7.add(AbstractC0450Ei.r(bArrK, i12, i10));
                                                                                i12 = i10;
                                                                            }
                                                                        }
                                                                        int i15 = bArrK[i7 + 5] & 255;
                                                                        int i16 = i7 + 6;
                                                                        int i17 = 0;
                                                                        long j3 = 0;
                                                                        for (int i18 = 8; i17 < i18; i18 = 8) {
                                                                            j3 |= (((long) bArrK[i16 + i17]) & 255) << (i17 * 8);
                                                                            i17++;
                                                                        }
                                                                        arrayList6.add(new C2935aq1(i15, j3, (int) AbstractC3470cq1.b(i7 + 14, bArrK), (int) AbstractC3470cq1.b(i7 + 18, bArrK), arrayList7, z4));
                                                                        i7 = iL;
                                                                        arrayList5 = null;
                                                                    }
                                                                }
                                                            }
                                                            arrayList = arrayList5;
                                                            break;
                                                        }
                                                        if (arrayList == null) {
                                                            c2663Zp1 = new C2663Zp1("not_ogg");
                                                        } else if (arrayList.size() < 3) {
                                                            c2663Zp1 = new C2663Zp1("no_audio");
                                                        } else if (arrayList.isEmpty()) {
                                                            bArr = (byte[]) AbstractC6552oM.K(((C2935aq1) arrayList.get(0)).e);
                                                            if (bArr == null) {
                                                                c2663Zp1 = new C2663Zp1("no_head");
                                                            } else if ((((C2935aq1) arrayList.get(0)).a & 2) == 0) {
                                                                c2663Zp1 = new C2663Zp1("no_bos");
                                                            } else if (bArr.length >= 19) {
                                                                charset = SD.b;
                                                                if (!new String(bArr, 0, 8, charset).equals("OpusHead")) {
                                                                    c2663Zp1 = new C2663Zp1("no_opushead");
                                                                } else if (bArr[9] != 1) {
                                                                    c2663Zp1 = new C2663Zp1("not_mono");
                                                                } else {
                                                                    bArr2 = (byte[]) AbstractC6552oM.K(((C2935aq1) arrayList.get(1)).e);
                                                                    if (bArr2 != null || bArr2.length < 8 || !new String(bArr2, 0, 8, charset).equals("OpusTags")) {
                                                                        c2663Zp1 = new C2663Zp1("no_opustags");
                                                                    } else if ((((C2935aq1) AbstractC6552oM.R(arrayList)).a & 4) == 0) {
                                                                        c2663Zp1 = new C2663Zp1("no_eos");
                                                                    } else {
                                                                        long jC = (AbstractC9316yf3.c(((C2935aq1) AbstractC6552oM.R(arrayList)).b - ((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))), 0L) * 1000) / ((long) 48000);
                                                                        c2663Zp1 = jC <= 0 ? new C2663Zp1("empty") : new C2663Zp1(jC, "ok", true);
                                                                    }
                                                                }
                                                            } else {
                                                                c2663Zp1 = new C2663Zp1("no_opushead");
                                                            }
                                                        } else {
                                                            Iterator it3 = arrayList.iterator();
                                                            while (true) {
                                                                if (!it3.hasNext()) {
                                                                    bArr = (byte[]) AbstractC6552oM.K(((C2935aq1) arrayList.get(0)).e);
                                                                    if (bArr == null) {
                                                                        c2663Zp1 = new C2663Zp1("no_head");
                                                                    } else if ((((C2935aq1) arrayList.get(0)).a & 2) == 0) {
                                                                        c2663Zp1 = new C2663Zp1("no_bos");
                                                                    } else if (bArr.length >= 19) {
                                                                        charset = SD.b;
                                                                        if (!new String(bArr, 0, 8, charset).equals("OpusHead")) {
                                                                            c2663Zp1 = new C2663Zp1("no_opushead");
                                                                        } else if (bArr[9] != 1) {
                                                                            c2663Zp1 = new C2663Zp1("not_mono");
                                                                        } else {
                                                                            bArr2 = (byte[]) AbstractC6552oM.K(((C2935aq1) arrayList.get(1)).e);
                                                                            if (bArr2 != null) {
                                                                                c2663Zp1 = new C2663Zp1("no_opustags");
                                                                            } else {
                                                                                c2663Zp1 = new C2663Zp1("no_opustags");
                                                                            }
                                                                        }
                                                                    } else {
                                                                        c2663Zp1 = new C2663Zp1("no_opushead");
                                                                    }
                                                                } else if (!((C2935aq1) it3.next()).f) {
                                                                    c2663Zp1 = new C2663Zp1("crc");
                                                                }
                                                            }
                                                        }
                                                        if (c2663Zp1.a) {
                                                            c7506rv1 = new C7774sv1(file4, c2663Zp1.c, arrayList3.size());
                                                        } else {
                                                            file4.delete();
                                                            c7506rv1 = new C7506rv1("check_" + c2663Zp1.b);
                                                        }
                                                    } catch (Throwable th4) {
                                                        try {
                                                            throw th4;
                                                        } catch (Throwable th5) {
                                                            AbstractC8254uh3.a(fileOutputStream, th4);
                                                            throw th5;
                                                        }
                                                    }
                                                } catch (Exception unused3) {
                                                    file4.delete();
                                                    c7506rv1 = new C7506rv1("write");
                                                }
                                            }
                                        } else {
                                            try {
                                                if (System.currentTimeMillis() > jCurrentTimeMillis4) {
                                                    c7506rv1 = new C7506rv1("deadline");
                                                    try {
                                                        mediaCodec.stop();
                                                    } catch (Throwable unused4) {
                                                    }
                                                    try {
                                                        mediaCodec.release();
                                                    } catch (Throwable unused5) {
                                                    }
                                                    jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                    mo2 = mo4;
                                                } else {
                                                    obj2 = obj3;
                                                    if (z3) {
                                                        mo2 = mo4;
                                                    } else {
                                                        mo2 = mo4;
                                                        try {
                                                            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(10000L);
                                                            if (iDequeueInputBuffer >= 0) {
                                                                ByteBuffer inputBuffer = mediaCodec.getInputBuffer(iDequeueInputBuffer);
                                                                if (inputBuffer == null) {
                                                                    c7506rv1 = new C7506rv1("input");
                                                                    try {
                                                                        mediaCodec.stop();
                                                                    } catch (Throwable unused6) {
                                                                    }
                                                                    try {
                                                                        mediaCodec.release();
                                                                    } catch (Throwable unused7) {
                                                                    }
                                                                    jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                                } else {
                                                                    inputBuffer.clear();
                                                                    xo3 = xo2;
                                                                    try {
                                                                        jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                                        try {
                                                                            int iMin = Math.min(inputBuffer.capacity() - (inputBuffer.capacity() % 2), Math.min(byteArray.length - i5, 3840));
                                                                            long j4 = (long) (((double) i5) / d);
                                                                            if (iMin <= 0) {
                                                                                mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, 0, j4, 4);
                                                                                j2 = 10000;
                                                                                z3 = true;
                                                                            } else {
                                                                                inputBuffer.put(byteArray, i5, iMin);
                                                                                i5 += iMin;
                                                                                mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, iMin, j4, 0);
                                                                                j2 = 10000;
                                                                            }
                                                                        } catch (Exception e) {
                                                                            e = e;
                                                                        }
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                                    }
                                                                }
                                                                C7506rv1 c7506rv2 = new C7506rv1(e.getClass().getSimpleName());
                                                                try {
                                                                    mediaCodec.stop();
                                                                } catch (Throwable unused8) {
                                                                }
                                                                try {
                                                                    mediaCodec.release();
                                                                } catch (Throwable unused9) {
                                                                }
                                                                c7506rv1 = c7506rv2;
                                                            }
                                                            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j2);
                                                            if (iDequeueOutputBuffer >= 0) {
                                                                outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                                                                if (outputBuffer != null && (i3 = bufferInfo.size) > 0) {
                                                                    bArr3 = new byte[i3];
                                                                    outputBuffer.position(bufferInfo.offset);
                                                                    outputBuffer.get(bArr3, 0, bufferInfo.size);
                                                                    if ((bufferInfo.flags & 2) != 0) {
                                                                        numD = AbstractC3470cq1.d(bArr3);
                                                                        if (numD == null) {
                                                                            numD2 = numD;
                                                                        }
                                                                    } else {
                                                                        arrayList3.add(bArr3);
                                                                    }
                                                                }
                                                                if ((bufferInfo.flags & 4) != 0) {
                                                                    z = false;
                                                                    z2 = true;
                                                                } else {
                                                                    z = false;
                                                                }
                                                                mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, z);
                                                            } else if (iDequeueOutputBuffer == -2) {
                                                                MediaFormat outputFormat = mediaCodec.getOutputFormat();
                                                                if (numD2 != null && outputFormat.containsKey("csd-0") && (byteBuffer = outputFormat.getByteBuffer("csd-0")) != null) {
                                                                    byte[] bArr4 = new byte[byteBuffer.remaining()];
                                                                    byteBuffer.duplicate().get(bArr4);
                                                                    numD2 = AbstractC3470cq1.d(bArr4);
                                                                }
                                                            }
                                                            obj3 = obj2;
                                                            mo4 = mo2;
                                                            xo2 = xo3;
                                                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                            xo3 = xo2;
                                                        }
                                                    }
                                                    xo3 = xo2;
                                                    j2 = 10000;
                                                    iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j2);
                                                    if (iDequeueOutputBuffer >= 0) {
                                                        outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                                                        if (outputBuffer != null) {
                                                            bArr3 = new byte[i3];
                                                            outputBuffer.position(bufferInfo.offset);
                                                            outputBuffer.get(bArr3, 0, bufferInfo.size);
                                                            if ((bufferInfo.flags & 2) != 0) {
                                                                numD = AbstractC3470cq1.d(bArr3);
                                                                if (numD == null) {
                                                                    numD2 = numD;
                                                                }
                                                            } else {
                                                                arrayList3.add(bArr3);
                                                            }
                                                        }
                                                        if ((bufferInfo.flags & 4) != 0) {
                                                            z = false;
                                                            z2 = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, z);
                                                    } else if (iDequeueOutputBuffer == -2) {
                                                        MediaFormat outputFormat2 = mediaCodec.getOutputFormat();
                                                        if (numD2 != null) {
                                                        }
                                                    }
                                                    obj3 = obj2;
                                                    mo4 = mo2;
                                                    xo2 = xo3;
                                                    jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                jCurrentTimeMillis2 = jCurrentTimeMillis2;
                                                mo2 = mo4;
                                                obj2 = obj3;
                                                xo3 = xo2;
                                                C7506rv1 c7506rv3 = new C7506rv1(e.getClass().getSimpleName());
                                                mediaCodec.stop();
                                                mediaCodec.release();
                                                c7506rv1 = c7506rv3;
                                                if (!(c7506rv1 instanceof C7774sv1)) {
                                                    if (c7506rv1.equals(obj2)) {
                                                        return new CP2(mo2);
                                                    }
                                                    if (!(c7506rv1 instanceof C7506rv1)) {
                                                        throw new C6288nN();
                                                    }
                                                    File file6 = AbstractC3806e6.a;
                                                    AbstractC3806e6.c("VOICENOTE encode failed why=" + ((C7506rv1) c7506rv1).b);
                                                    return new CP2(mo3, "encode");
                                                }
                                                File file7 = AbstractC3806e6.a;
                                                no5 = no4;
                                                String str5 = no5.a;
                                                C7774sv1 c7774sv1 = (C7774sv1) c7506rv1;
                                                long j5 = c7774sv1.c;
                                                int i19 = c7774sv1.d;
                                                long length = file4.length() / ((long) 1024);
                                                StringBuilder sbM = AbstractC0094Ax.m("VOICENOTE made voice=", str5, " render_ms=", jCurrentTimeMillis2);
                                                PU1.h(sbM, " dur_ms=", j5, " packets=");
                                                sbM.append(i19);
                                                sbM.append(" kb=");
                                                sbM.append(length);
                                                AbstractC3806e6.c(sbM.toString());
                                                File file8 = c7774sv1.b;
                                                long j6 = c7774sv1.c;
                                                String str6 = no5.a;
                                                int i20 = no5.b;
                                                Set set3 = OO2.a;
                                                str = xo3.c;
                                                iC = AbstractC0094Ax.C(i20);
                                                if (iC != 0) {
                                                    if (iC == 1) {
                                                        strE = AbstractC6079mb1.e("Gemini TTS ki '", str, "' awaaz me — meri Live awaaz ka hi naam hai, par file wali awaaz bilkul same nahi, thodi alag lag sakti hai");
                                                    } else {
                                                        if (iC != 2) {
                                                            throw new C6288nN();
                                                        }
                                                        strE = AbstractC6079mb1.e("Gemini TTS ki '", str, "' awaaz me (meri abhi wali awaaz se file nahi ban sakti)");
                                                    }
                                                } else if (AbstractC2894ag3.b(no5.a, "ultra")) {
                                                    strE = "meri abhi wali Ultra awaaz me";
                                                } else {
                                                    strE = "meri abhi wali awaaz me";
                                                }
                                                return new BP2(new FP2(file8, j6, str6, i20, strE));
                                            }
                                        }
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    mo2 = mo4;
                                    mo3 = mo6;
                                    obj2 = obj3;
                                    xo3 = xo2;
                                    C7506rv1 c7506rv4 = new C7506rv1(e.getClass().getSimpleName());
                                    mediaCodec.stop();
                                    mediaCodec.release();
                                    c7506rv1 = c7506rv4;
                                    if (!(c7506rv1 instanceof C7774sv1)) {
                                        if (c7506rv1.equals(obj2)) {
                                            return new CP2(mo2);
                                        }
                                        if (!(c7506rv1 instanceof C7506rv1)) {
                                            throw new C6288nN();
                                        }
                                        File file9 = AbstractC3806e6.a;
                                        AbstractC3806e6.c("VOICENOTE encode failed why=" + ((C7506rv1) c7506rv1).b);
                                        return new CP2(mo3, "encode");
                                    }
                                    File file10 = AbstractC3806e6.a;
                                    no5 = no4;
                                    String str7 = no5.a;
                                    C7774sv1 c7774sv2 = (C7774sv1) c7506rv1;
                                    long j7 = c7774sv2.c;
                                    int i110 = c7774sv2.d;
                                    long length2 = file4.length() / ((long) 1024);
                                    StringBuilder sbM2 = AbstractC0094Ax.m("VOICENOTE made voice=", str7, " render_ms=", jCurrentTimeMillis2);
                                    PU1.h(sbM2, " dur_ms=", j7, " packets=");
                                    sbM2.append(i110);
                                    sbM2.append(" kb=");
                                    sbM2.append(length2);
                                    AbstractC3806e6.c(sbM2.toString());
                                    File file11 = c7774sv2.b;
                                    long j8 = c7774sv2.c;
                                    String str8 = no5.a;
                                    int i21 = no5.b;
                                    Set set4 = OO2.a;
                                    str = xo3.c;
                                    iC = AbstractC0094Ax.C(i21);
                                    if (iC != 0) {
                                        if (iC == 1) {
                                            strE = AbstractC6079mb1.e("Gemini TTS ki '", str, "' awaaz me — meri Live awaaz ka hi naam hai, par file wali awaaz bilkul same nahi, thodi alag lag sakti hai");
                                        } else {
                                            if (iC != 2) {
                                                throw new C6288nN();
                                            }
                                            strE = AbstractC6079mb1.e("Gemini TTS ki '", str, "' awaaz me (meri abhi wali awaaz se file nahi ban sakti)");
                                        }
                                    } else if (AbstractC2894ag3.b(no5.a, "ultra")) {
                                        strE = "meri abhi wali Ultra awaaz me";
                                    } else {
                                        strE = "meri abhi wali awaaz me";
                                    }
                                    return new BP2(new FP2(file11, j8, str8, i21, strE));
                                }
                            } catch (Throwable th6) {
                                try {
                                    mediaCodec.stop();
                                } catch (Throwable unused10) {
                                }
                                try {
                                    mediaCodec.release();
                                    throw th6;
                                } catch (Throwable unused11) {
                                    throw th6;
                                }
                            }
                        } catch (Exception e6) {
                            e = e6;
                            no4 = no3;
                        }
                    } else {
                        jCurrentTimeMillis2 = jCurrentTimeMillis2;
                        no4 = no3;
                        mo2 = mo4;
                        mo3 = mo6;
                        obj2 = obj3;
                        xo3 = xo2;
                        c7506rv1 = new C7506rv1("create");
                    }
                }
                xo3 = xo2;
            }
            obj2 = obj3;
            xo3 = xo2;
        } else {
            jCurrentTimeMillis2 = jCurrentTimeMillis2;
            no4 = no3;
            mo2 = mo4;
            mo3 = mo6;
            c7506rv1 = obj3;
            obj2 = c7506rv1;
            xo3 = xo2;
        }
        if (!(c7506rv1 instanceof C7774sv1)) {
            if (c7506rv1.equals(obj2)) {
                return new CP2(mo2);
            }
            if (!(c7506rv1 instanceof C7506rv1)) {
                throw new C6288nN();
            }
            File file12 = AbstractC3806e6.a;
            AbstractC3806e6.c("VOICENOTE encode failed why=" + ((C7506rv1) c7506rv1).b);
            return new CP2(mo3, "encode");
        }
        File file13 = AbstractC3806e6.a;
        no5 = no4;
        String str9 = no5.a;
        C7774sv1 c7774sv3 = (C7774sv1) c7506rv1;
        long j9 = c7774sv3.c;
        int i111 = c7774sv3.d;
        long length3 = file4.length() / ((long) 1024);
        StringBuilder sbM3 = AbstractC0094Ax.m("VOICENOTE made voice=", str9, " render_ms=", jCurrentTimeMillis2);
        PU1.h(sbM3, " dur_ms=", j9, " packets=");
        sbM3.append(i111);
        sbM3.append(" kb=");
        sbM3.append(length3);
        AbstractC3806e6.c(sbM3.toString());
        File file14 = c7774sv3.b;
        long j10 = c7774sv3.c;
        String str10 = no5.a;
        int i22 = no5.b;
        Set set5 = OO2.a;
        str = xo3.c;
        iC = AbstractC0094Ax.C(i22);
        if (iC != 0) {
            if (iC == 1) {
                strE = AbstractC6079mb1.e("Gemini TTS ki '", str, "' awaaz me — meri Live awaaz ka hi naam hai, par file wali awaaz bilkul same nahi, thodi alag lag sakti hai");
            } else {
                if (iC != 2) {
                    throw new C6288nN();
                }
                strE = AbstractC6079mb1.e("Gemini TTS ki '", str, "' awaaz me (meri abhi wali awaaz se file nahi ban sakti)");
            }
        } else if (AbstractC2894ag3.b(no5.a, "ultra")) {
            strE = "meri abhi wali Ultra awaaz me";
        } else {
            strE = "meri abhi wali awaaz me";
        }
        return new BP2(new FP2(file14, j10, str10, i22, strE));
    }
}
