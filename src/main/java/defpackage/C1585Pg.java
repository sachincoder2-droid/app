package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Pg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1585Pg extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1585Pg(InterfaceC6123mk1 interfaceC6123mk1, Context context, boolean z) {
        super(1);
        this.P = 4;
        this.Q = z;
        this.S = context;
        this.R = interfaceC6123mk1;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:104:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:106:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:107:0x0301  */
    /* JADX WARN: Code duplicated, block: B:111:0x0324 A[LOOP:2: B:109:0x031e->B:111:0x0324, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x0334  */
    /* JADX WARN: Code duplicated, block: B:117:0x0349  */
    /* JADX WARN: Code duplicated, block: B:122:0x0364  */
    /* JADX WARN: Code duplicated, block: B:124:0x036a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x036c  */
    /* JADX WARN: Code duplicated, block: B:126:0x0375  */
    /* JADX WARN: Code duplicated, block: B:129:0x03af  */
    /* JADX WARN: Code duplicated, block: B:130:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:132:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:135:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:136:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:139:0x0407  */
    /* JADX WARN: Code duplicated, block: B:144:0x044e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0464  */
    /* JADX WARN: Code duplicated, block: B:148:0x046d  */
    /* JADX WARN: Code duplicated, block: B:151:0x0493  */
    /* JADX WARN: Code duplicated, block: B:154:0x04a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:156:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:159:0x04af  */
    /* JADX WARN: Code duplicated, block: B:160:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:163:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:164:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:166:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:167:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:170:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:171:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:175:0x0559  */
    /* JADX WARN: Code duplicated, block: B:178:0x056f  */
    /* JADX WARN: Code duplicated, block: B:180:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:182:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:185:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:187:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:188:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:191:0x0605  */
    /* JADX WARN: Code duplicated, block: B:192:0x0608  */
    /* JADX WARN: Code duplicated, block: B:195:0x0645  */
    /* JADX WARN: Code duplicated, block: B:196:0x0648  */
    /* JADX WARN: Code duplicated, block: B:198:0x064e  */
    /* JADX WARN: Code duplicated, block: B:201:0x0660  */
    /* JADX WARN: Code duplicated, block: B:202:0x0663  */
    /* JADX WARN: Code duplicated, block: B:204:0x0669  */
    /* JADX WARN: Code duplicated, block: B:206:0x0682  */
    /* JADX WARN: Code duplicated, block: B:238:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:267:0x02b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x032e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x035f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x034b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0193  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:84:0x0207  */
    /* JADX WARN: Code duplicated, block: B:86:0x020b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0210  */
    /* JADX WARN: Code duplicated, block: B:91:0x0220  */
    /* JADX WARN: Code duplicated, block: B:93:0x0279  */
    /* JADX WARN: Code duplicated, block: B:94:0x0296  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a3  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        float f;
        float f2;
        float f3;
        boolean z;
        Matrix matrix;
        Paint paint;
        Matrix matrix2;
        float f4;
        Paint paint2;
        float f5;
        float fA;
        float f6;
        float f7;
        float f8;
        int i;
        Matrix matrix3;
        C1396Nk2 c1396Nk2;
        float f9;
        float f10;
        C1085Kk2 c1085Kk2;
        C1085Kk2 c1085Kk3;
        float f11;
        C1292Mk2 c1292Mk2;
        Paint paint3;
        boolean z2;
        C1189Lk2 c1189Lk2;
        C1085Kk2 c1085Kk4;
        float f12;
        float f13;
        float f14;
        C7588sD0 c7588sD0;
        float f15;
        float f16;
        C1085Kk2 c1085Kk5;
        float f17;
        C7588sD0 c7588sD1;
        float f18;
        C1292Mk2 c1292Mk3;
        float f19;
        Matrix matrix4;
        float f20;
        C1292Mk2 c1292Mk4;
        float f21;
        float f22;
        float fSin;
        float fR;
        float fR2;
        float f23;
        int i2;
        C1292Mk2 c1292Mk5;
        Paint paint4;
        int i3;
        int i4;
        float f24;
        float f25;
        float f26;
        float f27;
        float f28;
        int i5;
        float f29;
        float f30;
        C0734Hb c0734Hb;
        float f31;
        int i6;
        int i7;
        int i8;
        float f32;
        C1085Kk2 c1085Kk6;
        int i9;
        int i10;
        int[] iArr;
        int i11;
        float[] fArr;
        int i12;
        int i13;
        int i14;
        float fSin2;
        float f33;
        int[] iArr2;
        int i15;
        float f34;
        C1292Mk2 c1292Mk6;
        float f35;
        float f36;
        float f37;
        switch (this.P) {
            case 0:
                String str = (String) obj;
                if (!this.Q) {
                    ((InterfaceC6123mk1) this.R).setValue(str);
                    ((InterfaceC6123mk1) this.S).setValue(null);
                }
                return UG2.a;
            case 1:
                C2628Zg2 c2628Zg2 = (C2628Zg2) ((List) this.S);
                boolean z3 = this.Q;
                C1192Ll1 c1192Ll1 = (C1192Ll1) this.R;
                SZ sz = new SZ(c1192Ll1, c2628Zg2, z3);
                c1192Ll1.V.a(sz);
                return new C0938Ja(2, c1192Ll1, sz);
            case 2:
                C2544Yl2 c2544Yl2 = AbstractC6500o90.a;
                AbstractC6500o90.b = true;
                return new B90(this.Q, (C7843tA) this.R, (C6232n90) this.S);
            case 3:
                List list = XD.a;
                ((C6009mK0) obj).j(list.size(), null, new ZW0(21, list), new JN(new FF1(list, this.Q, (String) this.R, (InterfaceC0139Bi0) this.S), true, -632812321));
                return UG2.a;
            case 4:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                if (this.Q) {
                    ((InterfaceC6123mk1) this.R).setValue(bool);
                    SharedPreferences sharedPreferencesR = C4309fz1.a.r((Context) this.S);
                    if (sharedPreferencesR != null && (editorEdit = sharedPreferencesR.edit()) != null && (editorPutBoolean = editorEdit.putBoolean("enabled", zBooleanValue)) != null) {
                        editorPutBoolean.apply();
                    }
                }
                return UG2.a;
            default:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                C1396Nk2 c1396Nk3 = (C1396Nk2) this.R;
                c1396Nk3.n.h();
                InterfaceC3024bA interfaceC3024bAT = interfaceC2990b30.H().t();
                Canvas canvas = R9.a;
                Canvas canvas2 = ((Q9) interfaceC3024bAT).a;
                float fD = C2088Ub2.d(interfaceC2990b30.d());
                float fB = C2088Ub2.b(interfaceC2990b30.d());
                float fA2 = interfaceC2990b30.a();
                C1292Mk2 c1292Mk7 = (C1292Mk2) this.S;
                c1292Mk7.getClass();
                float f38 = 0.0f;
                if (fD > 0.0f && fB > 0.0f) {
                    if (fD != c1292Mk7.e || fB != c1292Mk7.f || c1292Mk7.g == null) {
                        C7588sD0 c7588sD0A = AbstractC5570kg3.a(fD, fB, fA2);
                        c1292Mk7.g = c7588sD0A;
                        c1292Mk7.e = fD;
                        c1292Mk7.f = fB;
                        int i16 = c7588sD0A.k;
                        c1292Mk7.h = new float[i16 * 2];
                        int i17 = 0;
                        while (true) {
                            float[] fArr2 = c7588sD0A.m;
                            float f39 = c7588sD0A.f;
                            float[] fArr3 = c7588sD0A.l;
                            float f40 = c7588sD0A.e;
                            if (i17 < i16) {
                                float[] fArr4 = c1292Mk7.h;
                                int i18 = i17 * 2;
                                fArr4[i18] = f40 + fArr3[i17];
                                fArr4[i18 + 1] = f39 + fArr2[i17];
                                i17++;
                            } else {
                                int i19 = c7588sD0A.q;
                                c1292Mk7.i = new float[i19 * 4];
                                int i20 = 0;
                                while (i20 < i19) {
                                    int[] iArr3 = c7588sD0A.r;
                                    if (iArr3 == null) {
                                        iArr3 = null;
                                    }
                                    int i21 = iArr3[i20];
                                    int[] iArr4 = c7588sD0A.s;
                                    if (iArr4 == null) {
                                        iArr4 = null;
                                    }
                                    int i22 = iArr4[i20];
                                    int i23 = i19;
                                    float[] fArr5 = c1292Mk7.i;
                                    int i24 = i20 * 4;
                                    fArr5[i24] = f40 + fArr3[i21];
                                    fArr5[i24 + 1] = fArr2[i21] + f39;
                                    fArr5[i24 + 2] = i22 < 0 ? f40 : fArr3[i22] + f40;
                                    fArr5[i24 + 3] = i22 < 0 ? f39 : fArr2[i22] + f39;
                                    i20++;
                                    i19 = i23;
                                }
                            }
                        }
                    }
                    C7588sD0 c7588sD2 = c1292Mk7.g;
                    if (c7588sD2 != null) {
                        boolean z4 = this.Q;
                        if (z4) {
                            f2 = 1.0f;
                        } else {
                            float f41 = c1396Nk3.g / 1.8f;
                            if (f41 < 0.0f) {
                                f41 = 0.0f;
                            } else if (f41 > 1.0f) {
                                f41 = 1.0f;
                            }
                            if (f41 < 0.5f) {
                                f = 4.0f * f41 * f41 * f41;
                            } else {
                                float f42 = (f41 * (-2.0f)) + 2.0f;
                                f = 1.0f - (((f42 * f42) * f42) / 2.0f);
                            }
                            f2 = f;
                        }
                        Map map = c1292Mk7.a;
                        C1085Kk2 c1085Kk7 = (C1085Kk2) PU0.d(c1396Nk3.e, map);
                        C1085Kk2 c1085Kk8 = (C1085Kk2) PU0.d(c1396Nk3.f, map);
                        EnumC0773Hk2 enumC0773Hk2 = c1396Nk3.e;
                        HashMap map2 = c1292Mk7.b;
                        Object obj2 = map2.get(enumC0773Hk2);
                        if (obj2 == null) {
                            C1189Lk2 c1189Lk3 = new C1189Lk2((C1085Kk2) PU0.d(enumC0773Hk2, map));
                            map2.put(enumC0773Hk2, c1189Lk3);
                            obj2 = c1189Lk3;
                        }
                        C1189Lk2 c1189Lk4 = (C1189Lk2) obj2;
                        EnumC0773Hk2 enumC0773Hk3 = c1396Nk3.f;
                        Object c1189Lk5 = map2.get(enumC0773Hk3);
                        if (c1189Lk5 == null) {
                            c1189Lk5 = new C1189Lk2((C1085Kk2) PU0.d(enumC0773Hk3, map));
                            map2.put(enumC0773Hk3, c1189Lk5);
                        }
                        C1189Lk2 c1189Lk6 = (C1189Lk2) c1189Lk5;
                        float f43 = c1396Nk3.k;
                        float f44 = c1396Nk3.d;
                        if (c1396Nk3.e != c1396Nk3.f) {
                            f3 = 1.0f;
                            if (f2 < 1.0f) {
                                z = true;
                            }
                            canvas2.drawColor(c1292Mk7.B);
                            matrix = c1292Mk7.l;
                            matrix.setScale(f3, fB);
                            paint = c1292Mk7.n;
                            if (z) {
                                LinearGradient linearGradient = c1189Lk4.a;
                                linearGradient.setLocalMatrix(matrix);
                                paint.setShader(linearGradient);
                                paint.setAlpha((int) 255.0f);
                                f4 = 255.0f;
                                matrix2 = matrix;
                                paint2 = paint;
                                canvas2.drawRect(0.0f, 0.0f, fD, fB, paint2);
                            } else {
                                matrix2 = matrix;
                                f4 = 255.0f;
                                paint2 = paint;
                            }
                            LinearGradient linearGradient2 = c1189Lk6.a;
                            if (z) {
                                f5 = f2;
                            } else {
                                f5 = 1.0f;
                            }
                            linearGradient2.setLocalMatrix(matrix2);
                            Paint paint5 = paint2;
                            paint5.setShader(linearGradient2);
                            paint5.setAlpha((int) (f5 * f4));
                            canvas2.drawRect(0.0f, 0.0f, fD, fB, paint5);
                            if (z4) {
                                fA = c1396Nk3.f.O;
                            } else {
                                fA = c1396Nk3.a();
                            }
                            f6 = fA;
                            if (z) {
                                f7 = (1.0f - f2) * f43;
                            } else {
                                f7 = 0.0f;
                            }
                            if (z) {
                                f8 = f2 * f43;
                            } else {
                                f8 = f43;
                            }
                            i = 0;
                            while (i < 4) {
                                float f45 = (i * 1.7f) + ((f44 * 6.2831855f) / D63.j[i]);
                                float fCos = (((float) Math.cos(f45)) * 0.07f) + D63.g[i];
                                c1292Mk6 = c1292Mk7;
                                float[] fArr6 = c1292Mk6.j;
                                fArr6[0] = fCos;
                                Matrix matrix5 = matrix2;
                                C7588sD0 c7588sD3 = c7588sD2;
                                float fSin3 = (((float) Math.sin((f45 * 0.73f) + 0.4f)) * 0.056f) + D63.h[i];
                                fArr6[1] = fSin3;
                                f35 = D63.i[i] * fB;
                                f36 = (fArr6[0] * fD) - ((f6 * fD) * 0.05f);
                                f37 = fSin3 * fB;
                                if (f7 > 0.004f) {
                                    c1292Mk6.a(canvas2, c1189Lk4.b[i], f36, f37, f35 * 1.25f, f35, f7);
                                }
                                if (f8 > 0.004f) {
                                    c1292Mk6.a(canvas2, c1189Lk6.b[i], f36, f37, f35 * 1.25f, f35, f8);
                                }
                                i++;
                                f6 = f6;
                                c7588sD2 = c7588sD3;
                                matrix2 = matrix5;
                                c1292Mk7 = c1292Mk6;
                                c1396Nk3 = c1396Nk3;
                                fD = fD;
                            }
                            matrix3 = matrix2;
                            c1396Nk2 = c1396Nk3;
                            f9 = f6;
                            f10 = fD;
                            c1085Kk2 = c1085Kk7;
                            C1292Mk2 c1292Mk8 = c1292Mk7;
                            C7588sD0 c7588sD4 = c7588sD2;
                            float f46 = c1085Kk2.f;
                            c1085Kk3 = c1085Kk8;
                            f11 = (((c1085Kk3.f - f46) * f2) + f46) * f43;
                            c1292Mk2 = c1292Mk8;
                            paint3 = c1292Mk2.o;
                            if (f11 > 0.01f) {
                                i5 = 0;
                                while (i5 < 3) {
                                    float f47 = (-f9) * f10 * D63.c[i5];
                                    if (z4) {
                                        f29 = 0.0f;
                                    } else {
                                        f29 = D63.d[i5] * 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0307: ARITH (r11v38 'f29' float) = (wrap float:0x0305: ARITH (wrap float:0x0303: AGET (wrap float[]:0x0301: SGET  A[WRAPPED] D63.d float[]), (r9v51 'i5' int) A[WRAPPED]) * (r16v2 float) A[DONT_WRAP, WRAPPED]) * (r6v6 'fA2' float) in method: Pg.k(java.lang.Object):java.lang.Object, file: classes.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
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
                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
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
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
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
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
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
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v2 float
                                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 2210
                                            To view this dump change 'Code comments level' option to 'DEBUG'
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1585Pg.k(java.lang.Object):java.lang.Object");
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public C1585Pg(C1192Ll1 c1192Ll1, C2628Zg2 c2628Zg2, boolean z) {
                                        super(1);
                                        this.P = 1;
                                        this.R = c1192Ll1;
                                        this.Q = z;
                                        this.S = c2628Zg2;
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public C1585Pg(C1396Nk2 c1396Nk2, C1292Mk2 c1292Mk2, boolean z) {
                                        super(1);
                                        this.P = 5;
                                        this.R = c1396Nk2;
                                        this.S = c1292Mk2;
                                        this.Q = z;
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public /* synthetic */ C1585Pg(boolean z, Object obj, Object obj2, int i) {
                                        super(1);
                                        this.P = i;
                                        this.Q = z;
                                        this.R = obj;
                                        this.S = obj2;
                                    }
                                }
