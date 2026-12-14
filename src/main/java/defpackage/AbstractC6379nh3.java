package defpackage;

import androidx.compose.foundation.lazy.layout.c;
import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: renamed from: nh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6379nh3 {
    /* JADX WARN: Code duplicated, block: B:100:0x0122  */
    /* JADX WARN: Code duplicated, block: B:103:0x0129  */
    /* JADX WARN: Code duplicated, block: B:112:0x0155  */
    /* JADX WARN: Code duplicated, block: B:114:0x0158  */
    /* JADX WARN: Code duplicated, block: B:115:0x015a  */
    /* JADX WARN: Code duplicated, block: B:117:0x015e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0160  */
    /* JADX WARN: Code duplicated, block: B:120:0x0164  */
    /* JADX WARN: Code duplicated, block: B:121:0x0166  */
    /* JADX WARN: Code duplicated, block: B:124:0x016b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0186  */
    /* JADX WARN: Code duplicated, block: B:129:0x018c  */
    /* JADX WARN: Code duplicated, block: B:135:0x019d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:141:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:143:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:149:0x020c  */
    /* JADX WARN: Code duplicated, block: B:151:0x0212  */
    /* JADX WARN: Code duplicated, block: B:157:0x0222 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:158:0x0224  */
    /* JADX WARN: Code duplicated, block: B:161:0x0236  */
    /* JADX WARN: Code duplicated, block: B:164:0x028e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0294  */
    /* JADX WARN: Code duplicated, block: B:172:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:174:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:180:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:182:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:188:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:190:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:196:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:198:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:204:0x0307  */
    /* JADX WARN: Code duplicated, block: B:206:0x030d  */
    /* JADX WARN: Code duplicated, block: B:212:0x031f  */
    /* JADX WARN: Code duplicated, block: B:214:0x0325  */
    /* JADX WARN: Code duplicated, block: B:220:0x0337  */
    /* JADX WARN: Code duplicated, block: B:223:0x0340  */
    /* JADX WARN: Code duplicated, block: B:226:0x0346 A[PHI: r3
  0x0346: PHI (r3v70 ri) = (r3v51 ri), (r3v71 ri) binds: [B:225:0x0344, B:221:0x033d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:227:0x0349  */
    /* JADX WARN: Code duplicated, block: B:230:0x035d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:233:0x0372  */
    /* JADX WARN: Code duplicated, block: B:236:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:238:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:241:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:243:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:249:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:255:0x040c  */
    /* JADX WARN: Code duplicated, block: B:257:0x0410  */
    /* JADX WARN: Code duplicated, block: B:261:0x0469  */
    /* JADX WARN: Code duplicated, block: B:263:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00df  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0103  */
    /* JADX WARN: Code duplicated, block: B:91:0x0109  */
    /* JADX WARN: Code duplicated, block: B:93:0x010f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0112  */
    /* JADX WARN: Code duplicated, block: B:98:0x011a  */
    /* JADX WARN: Instruction removed from duplicated block: B:112:0x0155, please report this as an issue */
    public static final void a(InterfaceC3170bi1 interfaceC3170bi1, C9224yK0 c9224yK0, InterfaceC1967Sx1 interfaceC1967Sx1, boolean z, boolean z2, C6060mX c6060mX, boolean z3, int i, W8 w8, InterfaceC7451ri interfaceC7451ri, C1309Mp c1309Mp, InterfaceC6916pi interfaceC6916pi, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        W8 w9;
        InterfaceC7451ri interfaceC7451ri2;
        C1309Mp c1309Mp2;
        InterfaceC6916pi interfaceC6916pi2;
        InterfaceC6123mk1 interfaceC6123mk1O;
        boolean z4;
        boolean z5;
        Object objQ;
        C6536oI c6536oI;
        ZE0 ze0;
        boolean z6;
        Object objQ2;
        Object objQ3;
        WU wu;
        InterfaceC0987Jm0 interfaceC0987Jm0;
        boolean z7;
        int i15;
        InterfaceC7451ri interfaceC7451ri3;
        boolean z8;
        boolean zG;
        Object objQ4;
        InterfaceC7451ri interfaceC7451ri4;
        InterfaceC6916pi interfaceC6916pi3;
        W8 w10;
        C1309Mp c1309Mp3;
        C7639sQ c7639sQ2;
        EnumC1855Rv1 enumC1855Rv1;
        int i16;
        boolean z9;
        Object objQ5;
        int i17;
        InterfaceC7451ri interfaceC7451ri5;
        InterfaceC6916pi interfaceC6916pi4;
        W8 w11;
        BO1 bo1V;
        c7639sQ.d0(620764179);
        if ((i2 & 6) == 0) {
            i5 = (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= c7639sQ.g(c9224yK0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= c7639sQ.g(interfaceC1967Sx1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= c7639sQ.h(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= c7639sQ.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= c7639sQ.g(c6060mX) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= c7639sQ.h(z3) ? 1048576 : 524288;
        }
        int i18 = i5 | 12582912;
        int i19 = i4 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        if (i19 == 0) {
            if ((i2 & 100663296) == 0) {
                i18 |= c7639sQ.g(w8) ? 67108864 : 33554432;
            }
            i6 = i4 & 512;
            if (i6 != 0) {
                i18 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (c7639sQ.g(interfaceC7451ri)) {
                    i7 = 536870912;
                } else {
                    i7 = 268435456;
                }
                i18 |= i7;
            }
            i8 = i18;
            i9 = i4 & 1024;
            if (i9 != 0) {
                i10 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (c7639sQ.g(c1309Mp)) {
                    i11 = 4;
                } else {
                    i11 = 2;
                }
                i10 = i3 | i11;
            } else {
                i10 = i3;
            }
            i12 = i4 & 2048;
            if (i12 != 0) {
                i10 |= 48;
            } else if ((i3 & 48) == 0) {
                if (c7639sQ.g(interfaceC6916pi)) {
                    i13 = 32;
                } else {
                    i13 = 16;
                }
                i10 |= i13;
            }
            if ((i3 & 384) != 0) {
                i10 |= c7639sQ.i(interfaceC0139Bi0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            i14 = i10;
            if ((i8 & 306783379) != 306783378 && (i14 & 147) == 146 && c7639sQ.F()) {
                c7639sQ.V();
                i17 = i;
                w11 = w8;
                interfaceC7451ri5 = interfaceC7451ri;
                c1309Mp3 = c1309Mp;
                interfaceC6916pi4 = interfaceC6916pi;
            } else {
                if (i19 != 0) {
                    w9 = null;
                } else {
                    w9 = w8;
                }
                if (i6 != 0) {
                    interfaceC7451ri2 = null;
                } else {
                    interfaceC7451ri2 = interfaceC7451ri;
                }
                if (i9 != 0) {
                    c1309Mp2 = null;
                } else {
                    c1309Mp2 = c1309Mp;
                }
                interfaceC6916pi2 = i12 == 0 ? interfaceC6916pi : null;
                int i20 = (i8 >> 3) & 14;
                int i21 = i20 | ((i14 >> 3) & 112);
                interfaceC6123mk1O = T03.o(interfaceC0139Bi0, c7639sQ);
                z4 = false;
                z5 = (((i21 & 14) ^ 6) <= 4 && c7639sQ.g(c9224yK0)) || (i21 & 6) == 4;
                objQ = c7639sQ.Q();
                c6536oI = C6300nQ.a;
                if (z5 || objQ == c6536oI) {
                    GJ0 gj0 = new GJ0();
                    gj0.a = R03.d(Reader.READ_DONE);
                    gj0.b = R03.d(Reader.READ_DONE);
                    C0675Gm0 c0675Gm0 = C0675Gm0.b0;
                    objQ = new C5737lJ0(0, 1, InterfaceC2232Vl2.class, T03.e(new C4595h3(T03.e(new C3480ct(interfaceC6123mk1O, 4), c0675Gm0), c9224yK0, gj0, 22), c0675Gm0), "value", "getValue()Ljava/lang/Object;");
                    c7639sQ.l0(objQ);
                }
                ze0 = (ZE0) objQ;
                int i22 = i20 | ((i8 >> 9) & 112);
                z6 = ((((i22 & 112) ^ 48) <= 32 && c7639sQ.h(z2)) || (i22 & 48) == 32) | ((((i22 & 14) ^ 6) <= 4 && c7639sQ.g(c9224yK0)) || (i22 & 6) == 4);
                objQ2 = c7639sQ.Q();
                if (z6 || objQ2 == c6536oI) {
                    objQ2 = new C4135fK0(c9224yK0, z2);
                    c7639sQ.l0(objQ2);
                }
                InterfaceC3867eK0 interfaceC3867eK0 = (InterfaceC3867eK0) objQ2;
                objQ3 = c7639sQ.Q();
                if (objQ3 == c6536oI) {
                    objQ3 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
                }
                wu = ((DQ) objQ3).O;
                interfaceC0987Jm0 = (InterfaceC0987Jm0) c7639sQ.l(CQ.e);
                z7 = !((Boolean) c7639sQ.l(CQ.t)).booleanValue();
                int i23 = i8 & 7168;
                int i24 = i8 >> 6;
                int i25 = i14 << 21;
                i15 = (i8 & 65520) | (i24 & 458752) | (i24 & 3670016) | (i25 & 29360128) | (i25 & 234881024) | (i8 & 1879048192);
                boolean z10 = ((((i15 & 896) ^ 384) <= 256 && c7639sQ.g(interfaceC1967Sx1)) || (i15 & 384) == 256) | ((((i15 & 112) ^ 48) <= 32 && c7639sQ.g(c9224yK0)) || (i15 & 48) == 32) | ((((i15 & 7168) ^ 3072) <= 2048 && c7639sQ.h(z)) || (i15 & 3072) == 2048) | ((((57344 & i15) ^ 24576) <= 16384 && c7639sQ.h(z2)) || (i15 & 24576) == 16384) | ((((i15 & 3670016) ^ 1572864) <= 1048576 && c7639sQ.g(w9)) || (i15 & 1572864) == 1048576) | ((((i15 & 29360128) ^ 12582912) <= 8388608 && c7639sQ.g(c1309Mp2)) || (i15 & 12582912) == 8388608) | ((((i15 & 234881024) ^ 100663296) <= 67108864 && c7639sQ.g(interfaceC6916pi2)) || (i15 & 100663296) == 67108864);
                if (((i15 & 1879048192) ^ 805306368) > 536870912) {
                    interfaceC7451ri3 = interfaceC7451ri2;
                    if (c7639sQ.g(interfaceC7451ri3)) {
                        z8 = true;
                    }
                    zG = z10 | z8 | c7639sQ.g(interfaceC0987Jm0) | c7639sQ.h(z7);
                    objQ4 = c7639sQ.Q();
                    if (!zG || objQ4 == c6536oI) {
                        interfaceC7451ri4 = interfaceC7451ri3;
                        interfaceC6916pi3 = interfaceC6916pi2;
                        w10 = w9;
                        c1309Mp3 = c1309Mp2;
                        C4399gJ0 c4399gJ0 = new C4399gJ0(c9224yK0, z2, interfaceC1967Sx1, z, ze0, interfaceC7451ri4, interfaceC6916pi3, z7, 0, (C3639dU) wu, interfaceC0987Jm0, w10, c1309Mp3);
                        c7639sQ2 = c7639sQ;
                        c7639sQ2.l0(c4399gJ0);
                        objQ4 = c4399gJ0;
                    } else {
                        interfaceC7451ri4 = interfaceC7451ri3;
                        interfaceC6916pi3 = interfaceC6916pi2;
                        w10 = w9;
                        c1309Mp3 = c1309Mp2;
                        c7639sQ2 = c7639sQ;
                    }
                    InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) objQ4;
                    if (z2) {
                        enumC1855Rv1 = EnumC1855Rv1.O;
                    } else {
                        enumC1855Rv1 = EnumC1855Rv1.P;
                    }
                    EnumC1855Rv1 enumC1855Rv2 = enumC1855Rv1;
                    InterfaceC3170bi1 interfaceC3170bi1A = c.a(interfaceC3170bi1.k(c9224yK0.l).k(c9224yK0.m), ze0, interfaceC3867eK0, enumC1855Rv2, z3, z);
                    i16 = i20 | ((
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x03d9: ARITH (r3v58 'i16' int) = (r16v2 'i20' int) | (wrap int:0x03d7: ARITH (wrap int:0x03d5: ARITH (r36v3 int) >> (18 int) A[WRAPPED]) & (112 int) A[WRAPPED]) in method: nh3.a(bi1, yK0, Sx1, boolean, boolean, mX, boolean, int, W8, ri, Mp, pi, Bi0, sQ, int, int, int):void, file: classes.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r36v3 int
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 1171
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC6379nh3.a(bi1, yK0, Sx1, boolean, boolean, mX, boolean, int, W8, ri, Mp, pi, Bi0, sQ, int, int, int):void");
                }

                public static void b(int i, int i2) {
                    String strK;
                    if (i < 0 || i >= i2) {
                        if (i < 0) {
                            strK = AbstractC6647oh3.k("%s (%s) must not be negative", "index", Integer.valueOf(i));
                        } else {
                            if (i2 < 0) {
                                throw new IllegalArgumentException(AbstractC6494o8.j("negative size: ", i2));
                            }
                            strK = AbstractC6647oh3.k("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
                        }
                        throw new IndexOutOfBoundsException(strK);
                    }
                }

                public static void c(int i, int i2) {
                    if (i < 0 || i > i2) {
                        throw new IndexOutOfBoundsException(e(i, "index", i2));
                    }
                }

                public static void d(int i, int i2, int i3) {
                    String strE;
                    if (i < 0 || i2 < i || i2 > i3) {
                        if (i < 0 || i > i3) {
                            strE = e(i, "start index", i3);
                        } else {
                            strE = (i2 < 0 || i2 > i3) ? e(i2, "end index", i3) : AbstractC6647oh3.k("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
                        }
                        throw new IndexOutOfBoundsException(strE);
                    }
                }

                public static String e(int i, String str, int i2) {
                    if (i < 0) {
                        return AbstractC6647oh3.k("%s (%s) must not be negative", str, Integer.valueOf(i));
                    }
                    if (i2 >= 0) {
                        return AbstractC6647oh3.k("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
                    }
                    throw new IllegalArgumentException(AbstractC6494o8.j("negative size: ", i2));
                }
            }
