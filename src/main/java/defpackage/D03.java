package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.text.TextUtils;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class D03 {
    public static final C1039Jz0 a = new C1039Jz0(false);

    public static final void a(C4499gg2 c4499gg2, ArrayList arrayList, Integer num, boolean z, Set set, Set set2, C7639sQ c7639sQ, int i, int i2) {
        c7639sQ.d0(1923378956);
        int i3 = i2 & 16;
        V50 v50 = V50.O;
        Set set3 = i3 != 0 ? v50 : set;
        Set set4 = (i2 & 32) != 0 ? v50 : set2;
        float f = 1.0f;
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(C2527Yh1.b, 1.0f);
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(6), C8289uq0.X, c7639sQ, 6);
        int i4 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
            AbstractC6494o8.n(i4, c7639sQ, i4, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        c7639sQ.b0(-740857404);
        int i5 = 0;
        while (i5 < c4499gg2.a) {
            boolean z2 = (c4499gg2.b() || z || c4499gg2.c != i5) ? false : true;
            long j = ((C8427vM) AbstractC8779wf2.a.get(i5)).a;
            if (f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC7956tb3.m(z2, j, new LayoutWeightElement(AbstractC9316yf3.e(f, Float.MAX_VALUE), true), ZF2.m(-183800271, c7639sQ, new C3963eg2(c4499gg2, i5, set4, set3, arrayList, num)), c7639sQ, 3072);
            i5++;
            f = 1.0f;
        }
        BO1 bo1G = AbstractC9355yo2.g(c7639sQ, false, true);
        if (bo1G != null) {
            bo1G.d = new C7159qd(c4499gg2, arrayList, num, z, set3, set4, i, i2);
        }
    }

    public static final void b(TZ0 tz0, TZ0 tz1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1911079907);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(tz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(tz1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            A03.e(c7639sQ, new C4231fg2((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), null), UG2.a);
            AbstractC7956tb3.f(AbstractC5952m63.i(R.string.toolsui_snakes_title, c7639sQ), tz1, AbstractC5952m63.i(R.string.toolsui_gz_back, c7639sQ), null, false, null, AbstractC8707wP.a, ZF2.m(879434053, c7639sQ, new C4064f4(tz0, I2.f(C8511vf2.e, c7639sQ), 24)), c7639sQ, (i2 & 112) | 14155776, 56);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8076u3(tz0, tz1, i, 10);
        }
    }

    public static final void c(C4494gf2 c4494gf2, C4499gg2 c4499gg2, C7639sQ c7639sQ, int i) {
        long j;
        InterfaceC6123mk1 interfaceC6123mk1;
        String strJ;
        long j2;
        c7639sQ.d0(-688441825);
        c7639sQ.b0(-862789328);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        H53 h53 = H53.Y;
        if (objQ == c6536oI) {
            objQ = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ;
        Object objI = AbstractC9355yo2.i(-862787472, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI;
        c7639sQ.r(false);
        C7739sm2 c7739sm2 = (C7739sm2) AbstractC6552oM.S(c4494gf2.d);
        long size = (c4494gf2.f * ((long) 1000)) + ((long) c4494gf2.d.size());
        c7639sQ.b0(-862782430);
        ZB0 zb0O = AbstractC9316yf3.o(0, c4499gg2.a);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
        YB0 it = zb0O.iterator();
        while (true) {
            boolean z = true;
            if (!it.Q) {
                break;
            }
            int iA = it.a();
            if (iA != 0) {
                z = false;
            }
            arrayList.add(j(iA, c7639sQ, z));
        }
        c7639sQ.r(false);
        a(c4499gg2, arrayList, 0, ((Boolean) interfaceC6123mk2.getValue()).booleanValue(), null, null, c7639sQ, 456, 48);
        String strI = AbstractC5952m63.i(R.string.toolsui_snakes_board_desc, c7639sQ);
        c7639sQ.b0(-862772832);
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == c6536oI) {
            objQ2 = new C3819e82(interfaceC6123mk2, 4);
            c7639sQ.l0(objQ2);
        }
        c7639sQ.r(false);
        AbstractC3156bf2.a(c4499gg2, c7739sm2, size, strI, null, (InterfaceC0139Bi0) objQ2, c7639sQ, 196680, 16);
        boolean z2 = c4494gf2.a() && !((Boolean) interfaceC6123mk2.getValue()).booleanValue();
        Long lValueOf = c4499gg2.b() ? Long.valueOf(size) : null;
        Integer num = c4499gg2.e;
        EnumC8377v92 enumC8377v92 = (num != null && num.intValue() == 0) ? EnumC8377v92.h0 : EnumC8377v92.i0;
        if (c7739sm2 != null) {
            long size2 = (((long) c7739sm2.a().size()) * 170) + 700;
            int iC = AbstractC0094Ax.C(c7739sm2.f);
            if (iC == 0) {
                j2 = 0;
            } else if (iC == 1) {
                j2 = 900;
            } else {
                if (iC != 2) {
                    throw new C6288nN();
                }
                j2 = 1200;
            }
            j = size2 + j2 + 250;
        } else {
            j = 0;
        }
        AbstractC4738ha3.a(lValueOf, enumC8377v92, j, c7639sQ, 0);
        boolean z3 = z2;
        Bb3.d(d.d(C2527Yh1.b, 1.0f), 0.0f, 0L, null, null, null, null, ZF2.m(-166053490, c7639sQ, new T52(c7739sm2, size, z2, c4499gg2, c4494gf2, arrayList, interfaceC6123mk2, 2)), c7639sQ, 12582918, 126);
        c7639sQ.b0(-862709595);
        if (c4499gg2.b() && !((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue == 0) {
                strJ = PU1.c(c7639sQ, -862705959, R.string.toolsui_snakes_won, c7639sQ, false);
            } else {
                c7639sQ.b0(-862704380);
                strJ = AbstractC5952m63.j(R.string.toolsui_snakes_lost, new Object[]{arrayList.get(iIntValue)}, c7639sQ);
                c7639sQ.r(false);
            }
            AbstractC7956tb3.d(strJ, AbstractC6726p03.s(), iIntValue == 0, null, null, ZF2.m(2113560920, c7639sQ, new C3410cd(c4499gg2, 25)), c7639sQ, 196608, 24);
        }
        
        /*  JADX ERROR: Method code generation error
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0214: INVOKE (r8v6 ?? I:??[OBJECT, ARRAY]), false VIRTUAL call: sQ.r(boolean):void A[MD:(boolean):void (m)] in method: D03.c(gf2, gg2, sQ, int):void, file: classes.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r8v6 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            */
        /*
            Method dump skipped, instruction units count: 728
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.D03.c(gf2, gg2, sQ, int):void");
    }

    public static final void d(C4494gf2 c4494gf2, TZ0 tz0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-24802292);
        C8322uy1 c8322uy1 = (C8322uy1) AbstractC6374ng3.d(new Object[0], null, K52.j0, c7639sQ, 3080, 6);
        int iH = c8322uy1.h();
        c7639sQ.b0(-821298869);
        boolean zE = c7639sQ.e(iH);
        Object objQ = c7639sQ.Q();
        if (zE || objQ == C6300nQ.a) {
            int iH2 = c8322uy1.h();
            C1892Se2 c1892Se2 = C1892Se2.c;
            ArrayList arrayList = new ArrayList(iH2);
            for (int i2 = 0; i2 < iH2; i2++) {
                arrayList.add(0);
            }
            C4499gg2 c4499gg2 = new C4499gg2(iH2, arrayList, 0, 0, null, c1892Se2, V50.O);
            c7639sQ.l0(c4499gg2);
            objQ = c4499gg2;
        }
        c7639sQ.r(false);
        AbstractC3156bf2.a((C4499gg2) objQ, null, 0L, AbstractC5952m63.i(R.string.toolsui_snakes_board_desc, c7639sQ), null, null, c7639sQ, 440, 48);
        AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_snakes_card_sub, c7639sQ), null, false, false, null, null, c7639sQ, 0, 62);
        Bb3.d(d.d(C2527Yh1.b, 1.0f), 0.0f, 0L, null, null, null, C8289uq0.b0, ZF2.m(404791099, c7639sQ, new C4064f4(23, c8322uy1, c4494gf2)), c7639sQ, 14155782, 62);
        Th3.c("snakes", null, tz0, c7639sQ, ((i << 3) & 896) | 6, 2);
        AbstractC4191fY0.d("snakes", null, c7639sQ, 6);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1395Nk1(c4494gf2, tz0, i, 9);
        }
    }

    public static String e(String str, MediaCodec mediaCodec, MediaFormat mediaFormat) {
        StringBuilder sb = new StringBuilder();
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodec.getCodecInfo().getCapabilitiesForType(str);
            Re3.c(capabilitiesForType != null);
            f(sb, capabilitiesForType, mediaFormat);
        } catch (IllegalArgumentException unused) {
            sb.append("[" + mediaCodec.getName() + "] does not support mime " + str);
            sb.append("\n");
        }
        return sb.toString();
    }

    public static void f(StringBuilder sb, MediaCodecInfo.CodecCapabilities codecCapabilities, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        boolean z;
        try {
            sb.append("[CodecCaps] isFormatSupported = " + codecCapabilities.isFormatSupported(mediaFormat));
            sb.append("\n");
        } catch (ClassCastException unused) {
            sb.append("[CodecCaps] isFormatSupported=false");
            sb.append("\n");
        }
        sb.append("[CodecCaps] getDefaultFormat = " + codecCapabilities.getDefaultFormat());
        sb.append("\n");
        int i = 0;
        if (codecCapabilities.profileLevels != null) {
            StringBuilder sb2 = new StringBuilder("[");
            ArrayList arrayList = new ArrayList();
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = codecCapabilities.profileLevels;
            int length = codecProfileLevelArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                MediaCodecInfo.CodecProfileLevel codecProfileLevel = codecProfileLevelArr[i2];
                arrayList.add(codecProfileLevel == null ? "null" : String.format("{level=%d, profile=%d}", Integer.valueOf(codecProfileLevel.level), Integer.valueOf(codecProfileLevel.profile)));
            }
            sb2.append(TextUtils.join(", ", arrayList));
            sb2.append("]");
            sb.append("[CodecCaps] profileLevels = " + ((Object) sb2));
            sb.append("\n");
        }
        if (codecCapabilities.colorFormats != null) {
            sb.append("[CodecCaps] colorFormats = " + Arrays.toString(codecCapabilities.colorFormats));
            sb.append("\n");
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities != null) {
            sb.append("[VideoCaps] getBitrateRange = " + videoCapabilities.getBitrateRange());
            sb.append("\n");
            sb.append("[VideoCaps] getSupportedWidths = " + videoCapabilities.getSupportedWidths() + ", getWidthAlignment = " + videoCapabilities.getWidthAlignment());
            sb.append("\n");
            sb.append("[VideoCaps] getSupportedHeights = " + videoCapabilities.getSupportedHeights() + ", getHeightAlignment = " + videoCapabilities.getHeightAlignment());
            sb.append("\n");
            boolean z2 = true;
            try {
                integer = mediaFormat.getInteger("width");
                integer2 = mediaFormat.getInteger("height");
                Re3.c(integer > 0 && integer2 > 0);
                z = true;
            } catch (IllegalArgumentException | NullPointerException unused2) {
                sb.append("[VideoCaps] mediaFormat does not contain valid width and height");
                sb.append("\n");
                integer = 0;
                integer2 = 0;
                z = false;
            }
            if (z) {
                try {
                    sb.append("[VideoCaps] getSupportedHeightsFor " + integer + " = " + videoCapabilities.getSupportedHeightsFor(integer));
                    sb.append("\n");
                } catch (IllegalArgumentException unused3) {
                    sb.append("[VideoCaps] could not getSupportedHeightsFor " + integer);
                    sb.append("\n");
                }
                try {
                    sb.append("[VideoCaps] getSupportedWidthsFor " + integer2 + " = " + videoCapabilities.getSupportedWidthsFor(integer2));
                    sb.append("\n");
                } catch (IllegalArgumentException unused4) {
                    sb.append("[VideoCaps] could not getSupportedWidthsFor " + integer2);
                    sb.append("\n");
                }
                StringBuilder sbK = AbstractC1329Mu.k(integer, integer2, "[VideoCaps] isSizeSupported for ", "x", " = ");
                sbK.append(videoCapabilities.isSizeSupported(integer, integer2));
                sb.append(sbK.toString());
                sb.append("\n");
            }
            sb.append("[VideoCaps] getSupportedFrameRates = " + videoCapabilities.getSupportedFrameRates());
            sb.append("\n");
            try {
                int integer3 = mediaFormat.getInteger("frame-rate");
                if (integer3 <= 0) {
                    z2 = false;
                }
                Re3.c(z2);
                i = integer3;
            } catch (IllegalArgumentException | NullPointerException unused5) {
                sb.append("[VideoCaps] mediaFormat does not contain frame rate");
                sb.append("\n");
            }
            if (z) {
                StringBuilder sbK2 = AbstractC1329Mu.k(integer, integer2, "[VideoCaps] getSupportedFrameRatesFor ", "x", " = ");
                sbK2.append(videoCapabilities.getSupportedFrameRatesFor(integer, integer2));
                sb.append(sbK2.toString());
                sb.append("\n");
            }
            if (z && i > 0) {
                StringBuilder sbK3 = AbstractC1329Mu.k(integer, integer2, "[VideoCaps] areSizeAndRateSupported for ", "x", ", ");
                sbK3.append(i);
                sbK3.append(" = ");
                sbK3.append(videoCapabilities.areSizeAndRateSupported(integer, integer2, i));
                sb.append(sbK3.toString());
                sb.append("\n");
            }
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities != null) {
            sb.append("[AudioCaps] getBitrateRange = " + audioCapabilities.getBitrateRange());
            sb.append("\n");
            sb.append("[AudioCaps] getMaxInputChannelCount = " + audioCapabilities.getMaxInputChannelCount());
            sb.append("\n");
            if (Build.VERSION.SDK_INT >= 31) {
                sb.append("[AudioCaps] getMinInputChannelCount = " + AbstractC5022ie.b(audioCapabilities));
                sb.append("\n");
                sb.append("[AudioCaps] getInputChannelCountRanges = " + Arrays.toString(AbstractC5022ie.a(audioCapabilities)));
                sb.append("\n");
            }
            sb.append("[AudioCaps] getSupportedSampleRateRanges = " + Arrays.toString(audioCapabilities.getSupportedSampleRateRanges()));
            sb.append("\n");
            sb.append("[AudioCaps] getSupportedSampleRates = " + Arrays.toString(audioCapabilities.getSupportedSampleRates()));
            sb.append("\n");
            try {
                int integer4 = mediaFormat.getInteger("sample-rate");
                sb.append("[AudioCaps] isSampleRateSupported for " + integer4 + " = " + audioCapabilities.isSampleRateSupported(integer4));
                sb.append("\n");
            } catch (IllegalArgumentException | NullPointerException unused6) {
                sb.append("[AudioCaps] mediaFormat does not contain sample rate");
                sb.append("\n");
            }
        }
        MediaCodecInfo.EncoderCapabilities encoderCapabilities = codecCapabilities.getEncoderCapabilities();
        if (encoderCapabilities != null) {
            sb.append("[EncoderCaps] getComplexityRange = " + encoderCapabilities.getComplexityRange());
            sb.append("\n");
            if (Build.VERSION.SDK_INT >= 28) {
                sb.append("[EncoderCaps] getQualityRange = " + AbstractC4218fe.a(encoderCapabilities));
                sb.append("\n");
            }
            try {
                sb.append("[EncoderCaps] isBitrateModeSupported = " + encoderCapabilities.isBitrateModeSupported(mediaFormat.getInteger("bitrate-mode")));
                sb.append("\n");
            } catch (IllegalArgumentException | NullPointerException unused7) {
                sb.append("[EncoderCaps] mediaFormat does not contain bitrate mode");
                sb.append("\n");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    public static final String g(C7739sm2 c7739sm2, ArrayList arrayList, C7639sQ c7639sQ) {
        String strJ;
        int i;
        int i2;
        int i3;
        Object obj;
        c7639sQ.b0(1301178010);
        int i4 = c7739sm2.g;
        if (i4 != 3) {
            if (i4 == 2) {
                i = 587031054;
                i2 = R.string.toolsui_snakes_last_overshoot;
            } else {
                int i5 = c7739sm2.d;
                int i6 = c7739sm2.e;
                int i7 = c7739sm2.f;
                if (i7 == 2) {
                    c7639sQ.b0(587033939);
                    strJ = AbstractC5952m63.j(R.string.toolsui_snakes_last_ladder, new Object[]{String.valueOf(i5), String.valueOf(i6)}, c7639sQ);
                    c7639sQ.r(false);
                } else if (i7 == 3) {
                    c7639sQ.b0(587037938);
                    strJ = AbstractC5952m63.j(R.string.toolsui_snakes_last_snake, new Object[]{String.valueOf(i5), String.valueOf(i6)}, c7639sQ);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(587041359);
                    strJ = AbstractC5952m63.j(R.string.toolsui_snakes_last_move, new Object[]{String.valueOf(c7739sm2.c), String.valueOf(i6)}, c7639sQ);
                    c7639sQ.r(false);
                }
            }
            i3 = c7739sm2.a;
            if (i3 >= 0 || i3 > AbstractC6820pM.f(arrayList)) {
                obj = "";
            } else {
                obj = arrayList.get(i3);
            }
            String str = AbstractC5952m63.j(R.string.toolsui_snakes_last, new Object[]{obj, String.valueOf(c7739sm2.b)}, c7639sQ) + " · " + strJ;
            c7639sQ.r(false);
            return str;
        }
        i = 587028110;
        i2 = R.string.toolsui_snakes_last_third_six;
        strJ = PU1.c(c7639sQ, i, i2, c7639sQ, false);
        i3 = c7739sm2.a;
        if (i3 >= 0) {
            obj = "";
        } else {
            obj = "";
        }
        String str2 = AbstractC5952m63.j(R.string.toolsui_snakes_last, new Object[]{obj, String.valueOf(c7739sm2.b)}, c7639sQ) + " · " + strJ;
        c7639sQ.r(false);
        return str2;
    }

    public static String h(long j) {
        long millis = TimeUnit.MICROSECONDS.toMillis(j);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long hours = timeUnit.toHours(millis);
        TimeUnit timeUnit2 = TimeUnit.HOURS;
        long minutes = timeUnit.toMinutes(millis - timeUnit2.toMillis(hours));
        long millis2 = millis - timeUnit2.toMillis(hours);
        TimeUnit timeUnit3 = TimeUnit.MINUTES;
        long seconds = timeUnit.toSeconds(millis2 - timeUnit3.toMillis(minutes));
        return String.format(Locale.US, "%02d:%02d:%02d.%03d", Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(seconds), Long.valueOf(((millis - timeUnit2.toMillis(hours)) - timeUnit3.toMillis(minutes)) - TimeUnit.SECONDS.toMillis(seconds)));
    }

    public static XO0 i(C4205fb1 c4205fb1) {
        XO0 xo0;
        XO0 xo0A;
        XO0 xo1;
        XO0 xo2 = XO0.FAST;
        if (c4205fb1.r0.equals("gemini-3.8-live")) {
            xo0 = XO0.LIVE_38;
        } else {
            xo0 = c4205fb1.p0 ? XO0.CONVERSATION : XO0.FAST;
        }
        OO0 oo0 = OO0.j;
        C4423gP0 c4423gP0 = AbstractC4691hP0.a;
        C4423gP0 c4423gP1 = AbstractC4691hP0.a;
        oo0.getClass();
        XO0 xo3 = XO0.FAST;
        if (xo0 != xo3) {
            xo0A = xo0;
        } else if (c4423gP1.a == 1 || !oo0.b()) {
            XO0 xo4 = c4423gP1.e;
            if (xo4 != null) {
                xo3 = xo4;
            }
            xo0A = xo3;
        } else {
            xo0A = OO0.a(c4423gP1);
        }
        C2817aP0 c2817aP0 = C2817aP0.f;
        c2817aP0.getClass();
        return (xo0.a() || xo0A.a() || (xo1 = c2817aP0.c) == null || ((Number) c2817aP0.a.a()).longValue() >= c2817aP0.b) ? xo0A : xo1;
    }

    public static final String j(int i, C7639sQ c7639sQ, boolean z) {
        int i2;
        String strJ;
        c7639sQ.b0(1854677352);
        if (z) {
            strJ = PU1.c(c7639sQ, 630231780, R.string.toolsui_snakes_you, c7639sQ, false);
        } else {
            c7639sQ.b0(630233366);
            c7639sQ.b0(950652947);
            if (i == 0) {
                i2 = R.string.toolsui_snakes_colour_red;
            } else if (i != 1) {
                i2 = i != 2 ? R.string.toolsui_snakes_colour_blue : R.string.toolsui_snakes_colour_yellow;
            } else {
                i2 = R.string.toolsui_snakes_colour_green;
            }
            String strI = AbstractC5952m63.i(i2, c7639sQ);
            c7639sQ.r(false);
            strJ = AbstractC5952m63.j(R.string.toolsui_snakes_her, new Object[]{strI}, c7639sQ);
            c7639sQ.r(false);
        }
        c7639sQ.r(false);
        return strJ;
    }

    public static String k(CharSequence charSequence, String str, boolean z) {
        return (!z || charSequence.length() <= 0 || str.length() <= 0 || Qg3.j(AbstractC5868ln2.N(charSequence)) || Qg3.j(AbstractC5868ln2.E(str))) ? str : " ".concat(str);
    }
}
