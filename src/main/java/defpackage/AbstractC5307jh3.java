package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.io.ByteArrayOutputStream;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: jh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5307jh3 {
    public static final byte[] A(Bitmap bitmap, int i, int i2) {
        float fMin = Math.min(1.0f, i / Math.max(bitmap.getWidth(), bitmap.getHeight()));
        Bitmap bitmapCreateScaledBitmap = fMin < 1.0f ? Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), true) : bitmap;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                AbstractC8254uh3.a(byteArrayOutputStream, null);
                if (bitmapCreateScaledBitmap != bitmap) {
                    bitmapCreateScaledBitmap.recycle();
                }
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(byteArrayOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            if (bitmapCreateScaledBitmap != bitmap) {
                bitmapCreateScaledBitmap.recycle();
            }
            throw th3;
        }
    }

    public static final int B(int i, int[] iArr) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            if (i4 != 0) {
                int i5 = i4 >> 3;
                int[] iArr2 = S53.a;
                if (i5 == i) {
                    i2 += iArr2[i4 & 7];
                } else {
                    i3 += iArr2[i4 & 7];
                }
            }
        }
        int i6 = (i2 - i3) / 100;
        if (i6 < 0) {
            return 0;
        }
        return i6;
    }

    public static final long C(EnumC4245fj1 enumC4245fj1) {
        int iOrdinal = enumC4245fj1.ordinal();
        if (iOrdinal == 0) {
            int i = FG.q;
            return FG.l;
        }
        if (iOrdinal == 1) {
            int i2 = FG.q;
            return FG.m;
        }
        if (iOrdinal == 2) {
            int i3 = FG.q;
            return FG.n;
        }
        if (iOrdinal == 3) {
            int i4 = FG.q;
            return FG.o;
        }
        if (iOrdinal != 4) {
            throw new C6288nN();
        }
        int i5 = FG.q;
        return FG.p;
    }

    public static final String D(EnumC4245fj1 enumC4245fj1, C7639sQ c7639sQ) {
        int i;
        c7639sQ.b0(-1310097510);
        int iOrdinal = enumC4245fj1.ordinal();
        if (iOrdinal == 0) {
            i = R.string.toolsui_chess_class_best;
        } else if (iOrdinal == 1) {
            i = R.string.toolsui_chess_class_good;
        } else if (iOrdinal == 2) {
            i = R.string.toolsui_chess_class_inaccuracy;
        } else if (iOrdinal == 3) {
            i = R.string.toolsui_chess_class_mistake;
        } else {
            if (iOrdinal != 4) {
                throw new C6288nN();
            }
            i = R.string.toolsui_chess_class_blunder;
        }
        String strI = AbstractC5952m63.i(i, c7639sQ);
        c7639sQ.r(false);
        return strI;
    }

    public static final ArrayList E(int i, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            VI1 vi1 = (VI1) obj;
            if (vi1.e == i && vi1.d != 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((VI1) it.next()).d));
        }
        return arrayList2;
    }

    public static String F(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String string;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(str2), (Throwable) e);
                    StringBuilder sbB = AbstractC2868ab2.b("<", str2, " threw ");
                    sbB.append(e.getClass().getName());
                    sbB.append(">");
                    string = sbB.toString();
                }
            }
            objArr[i2] = string;
            i2++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final void a(IE ie, C7639sQ c7639sQ, int i) throws Throwable {
        C5850lj0 c5850lj0;
        int i2;
        C4625h9 c4625h9;
        Object obj;
        String str;
        c7639sQ.d0(-2102770058);
        C4625h9 c4625h10 = ie.a;
        c7639sQ.b0(2127153262);
        boolean zG = c7639sQ.g(ie);
        Object objQ = c7639sQ.Q();
        Object obj2 = C6300nQ.a;
        Object obj3 = objQ;
        if (zG || objQ == obj2) {
            try {
                c5850lj0 = new C5850lj0(ie.c);
                Iterator it = ie.d.iterator();
                while (it.hasNext() && c5850lj0.c((String) it.next()) != null) {
                }
            } catch (Exception unused) {
                c5850lj0 = null;
            }
            c7639sQ.l0(c5850lj0);
            obj3 = c5850lj0;
        }
        C5850lj0 c5850lj1 = (C5850lj0) obj3;
        c7639sQ.r(false);
        c7639sQ.b0(2127156240);
        boolean zG2 = c7639sQ.g(ie);
        Object objQ2 = c7639sQ.Q();
        if (zG2 || objQ2 == obj2) {
            C4781hj1 c4781hj1 = (C4781hj1) AbstractC6552oM.K(c4625h10.b);
            objQ2 = R03.d(c4781hj1 != null ? c4781hj1.a : -1);
            c7639sQ.l0(objQ2);
        }
        c7639sQ.r(false);
        AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_chess_analysis_title, c7639sQ), null, false, true, AbstractC0143Bj0.l, null, c7639sQ, 27648, 38);
        int[][] iArr = c4625h10.d;
        int i3 = ie.b;
        int[] iArr2 = iArr[i3];
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        C2527Yh1 c2527Yh2 = c2527Yh1;
        C8322uy1 c8322uy1 = (C8322uy1) objQ2;
        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, C8289uq0.b0, ZF2.m(1908934629, c7639sQ, new C0858Ig(c4625h10, ie, iArr2, 4)), c7639sQ, 14155782, 62);
        c7639sQ.b0(2127189236);
        List list = c4625h10.a;
        if (c5850lj1 == null || c8322uy1.h() < 0) {
            i2 = i3;
            c4625h9 = c4625h10;
            obj = obj2;
        } else {
            C4781hj1 c4781hj2 = (C4781hj1) AbstractC6552oM.L(c8322uy1.h(), list);
            int iH = c8322uy1.h();
            OJ1 oj1A = AbstractC7163qd3.a(c5850lj1.a);
            ArrayList arrayList = c5850lj1.c;
            int size = arrayList.size();
            if (iH > size) {
                iH = size;
            }
            for (int i4 = 0; i4 < iH; i4++) {
                oj1A.h(((VI1) arrayList.get(i4)).a);
            }
            VI1 vi1 = (VI1) AbstractC6552oM.L(c8322uy1.h(), arrayList);
            int i5 = vi1 != null ? vi1.a : 0;
            if (c4781hj2 == null || (str = c4781hj2.g) == null) {
                str = "";
            }
            int i6 = oj1A.i(str);
            C3348cO0 c3348cO0 = new C3348cO0();
            if (i5 != 0) {
                c3348cO0.add(new C2665Zq(FG.g, i5 & 63, (i5 >> 6) & 63));
            }
            if (i6 != 0 && i6 != i5) {
                c3348cO0.add(new C2665Zq(FG.f, i6 & 63, (i6 >> 6) & 63));
            }
            C3348cO0 c3348cO0C = AbstractC6820pM.c(c3348cO0);
            int[] iArr3 = oj1A.a;
            c4625h9 = c4625h10;
            i2 = i3;
            obj = obj2;
            GE.a(Arrays.copyOf(iArr3, iArr3.length), i3 == 1, Q50.O, 0, oj1A.e() ? oj1A.h[oj1A.b] : -1, null, null, c3348cO0C, null, 0, AbstractC5952m63.i(R.string.toolsui_chess_board_desc, c7639sQ), null, null, c7639sQ, 16780680, 0, 7008);
        }
        boolean z = false;
        
        /*  JADX ERROR: Method code generation error
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01c5: INVOKE (r14v0 ?? I:??[OBJECT, ARRAY]), false VIRTUAL call: sQ.r(boolean):void A[MD:(boolean):void (m)] in method: jh3.a(IE, sQ, int):void, file: classes.dex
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
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r14v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            */
        /*
            Method dump skipped, instruction units count: 981
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC5307jh3.a(IE, sQ, int):void");
    }

    public static final void b(String str, String str2, TZ0 tz0, C7639sQ c7639sQ, int i) {
        int i2;
        boolean z;
        InterfaceC7451ri interfaceC7451riG;
        c7639sQ.d0(1220934284);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(tz0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            UG2 ug2 = UG2.a;
            A03.e(c7639sQ, new C3850eG(context, null), ug2);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(C9203yF.e, c7639sQ);
            C8322uy1 c8322uy1 = (C8322uy1) AbstractC6374ng3.d(new Object[0], null, C2921an.g0, c7639sQ, 3080, 6);
            c7639sQ.b0(568466254);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            Object objQ2 = c7639sQ.Q();
            if (objQ2 == obj) {
                objQ2 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ2).O;
            Long lValueOf = Long.valueOf(((PE) interfaceC6123mk1F.getValue()).t);
            c7639sQ.b0(568475517);
            boolean zG = c7639sQ.g(interfaceC6123mk1F) | c7639sQ.g(c8322uy1);
            Object objQ3 = c7639sQ.Q();
            if (zG || objQ3 == obj) {
                objQ3 = new C4118fG(null, interfaceC6123mk1F, c8322uy1);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ3, lValueOf);
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(C9203yF.f, c7639sQ);
            C5911ly1 c5911ly1 = (C5911ly1) interfaceC6123mk1F2.getValue();
            c7639sQ.b0(568506082);
            boolean zG2 = c7639sQ.g(interfaceC6123mk1F2) | c7639sQ.g(c8322uy1);
            Object objQ4 = c7639sQ.Q();
            if (zG2 || objQ4 == obj) {
                objQ4 = new C4386gG(null, interfaceC6123mk1F2, c8322uy1);
                c7639sQ.l0(objQ4);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ4, c5911ly1);
            boolean z2 = c8322uy1.h() != 0;
            c7639sQ.b0(568513216);
            boolean zG3 = c7639sQ.g(c8322uy1);
            Object objQ5 = c7639sQ.Q();
            if (zG3 || objQ5 == obj) {
                objQ5 = new C8250uh(4, c8322uy1);
                c7639sQ.l0(objQ5);
            }
            c7639sQ.r(false);
            AbstractC7693sc3.a(z2, (InterfaceC0035Ai0) objQ5, c7639sQ, 0, 0);
            c7639sQ.b0(568515679);
            boolean zG4 = c7639sQ.g(c8322uy1);
            Object objQ6 = c7639sQ.Q();
            if (zG4 || objQ6 == obj) {
                objQ6 = new C0030Ah(4, c8322uy1);
                c7639sQ.l0(objQ6);
            }
            c7639sQ.r(false);
            A03.a(ug2, (InterfaceC0139Bi0) objQ6, c7639sQ);
            c7639sQ.b0(568521282);
            String string = AbstractC5868ln2.s0(str).toString();
            if (AbstractC8011tn2.o(string)) {
                string = AbstractC5952m63.i(R.string.toolsui_chess_you, c7639sQ);
            }
            String str3 = string;
            c7639sQ.r(false);
            String string2 = AbstractC5868ln2.s0(str2).toString();
            if (AbstractC8011tn2.o(string2)) {
                string2 = "Maya";
            }
            String str4 = string2;
            boolean z3 = c8322uy1.h() == 1 && !(c8322uy1.h() == 1 && !((PE) interfaceC6123mk1F.getValue()).b && ((PE) interfaceC6123mk1F.getValue()).o == null);
            String strI = AbstractC5952m63.i(R.string.toolsui_chess_title, c7639sQ);
            c7639sQ.b0(568538565);
            boolean zG5 = c7639sQ.g(c8322uy1) | ((i3 & 896) == 256);
            Object objQ7 = c7639sQ.Q();
            if (zG5 || objQ7 == obj) {
                z = false;
                objQ7 = new C4654hG(tz0, c8322uy1, 0);
                c7639sQ.l0(objQ7);
            } else {
                z = false;
            }
            InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ7;
            c7639sQ.r(z);
            String strI2 = AbstractC5952m63.i(R.string.toolsui_gz_back, c7639sQ);
            boolean z4 = !z3;
            if (z3) {
                interfaceC7451riG = AbstractC8255ui.c;
            } else {
                Ki3 ki3 = AbstractC8255ui.a;
                interfaceC7451riG = AbstractC8255ui.g(AbstractC0039Aj0.e1);
            }
            int i4 = 1;
            AbstractC7956tb3.f(strI, interfaceC0035Ai0, strI2, null, z4, interfaceC7451riG, AbstractC4686hO.a, ZF2.m(1827521124, c7639sQ, new C3261c4(interfaceC6123mk1F, c8322uy1, str3, str4, interfaceC6123mk1, 2)), c7639sQ, 14155776, 8);
            if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                C9471zF c9471zF = ((PE) interfaceC6123mk1F.getValue()).p;
                c7639sQ.b0(568566879);
                Object objQ8 = c7639sQ.Q();
                if (objQ8 == obj) {
                    objQ8 = new MB(interfaceC6123mk1, 16);
                    c7639sQ.l0(objQ8);
                }
                c7639sQ.r(false);
                g(c9471zF, (InterfaceC0035Ai0) objQ8, new C4283ft((C3639dU) wu, interfaceC6123mk1, c8322uy1, i4), c7639sQ, 56);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7583sC(str, str2, tz0, i, 1);
        }
    }

    public static final void c(LE le, String str, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(630994779);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(le) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(str) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            float f = 12;
            Bb3.d(d.d(C2527Yh1.b, 1.0f), 0.0f, C0247Cj0.c, AbstractC2889af3.a(1, C0247Cj0.h), new C2175Ux1(f, f, f, f), null, null, ZF2.m(826254028, c7639sQ, new C4064f4(4, le, str)), c7639sQ, 12607494, 98);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(le, str, i, 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:65:0x0114  */
    /* JADX WARN: Code duplicated, block: B:66:0x0116  */
    /* JADX WARN: Code duplicated, block: B:69:0x011d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0121  */
    /* JADX WARN: Code duplicated, block: B:74:0x0152  */
    /* JADX WARN: Code duplicated, block: B:76:0x0159  */
    /* JADX WARN: Code duplicated, block: B:77:0x015d  */
    /* JADX WARN: Code duplicated, block: B:80:0x016a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0178  */
    /* JADX WARN: Code duplicated, block: B:86:0x0208  */
    /* JADX WARN: Code duplicated, block: B:88:0x021e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0222  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void d(String str, String str2, long j, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        C2527Yh1 c2527Yh1;
        MM mmA;
        int i4;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        boolean z4;
        MP mp;
        MP mp2;
        MP mp3;
        MP mp4;
        boolean z5;
        Object objQ;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i5;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        BO1 bo1V;
        int i6;
        c7639sQ.d0(1439719074);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 7168) == 0) {
                z2 = z;
                i3 |= c7639sQ.h(z2) ? 2048 : 1024;
            }
            if ((i & 57344) == 0) {
                if (c7639sQ.i(interfaceC0035Ai0)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((46811 & i3) == 9362 || !c7639sQ.F()) {
                if (i7 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                C1206Lp c1206Lp = C8289uq0.b0;
                c2527Yh1 = C2527Yh1.b;
                mmA = KM.a(AbstractC8255ui.c, c1206Lp, c7639sQ, 48);
                i4 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                z4 = c7639sQ.a instanceof InterfaceC5041ii;
                if (!z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, mmA);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                InterfaceC3170bi1 interfaceC3170bi1B = a.b(AbstractC7183qh3.a(d.l(c2527Yh1, 56), RW1.a), Qh3.d(3003121664L), AbstractC5416k63.a);
                c7639sQ.b0(-685757671);
                if ((57344 & i3) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objQ = c7639sQ.Q();
                if (z5 || objQ == C6300nQ.a) {
                    objQ = new K4(15, interfaceC0035Ai0);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1E = a.e(interfaceC3170bi1B, z3, null, null, (InterfaceC0035Ai0) objQ, 6);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                i5 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E);
                if (!z4) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                    AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                DA2.b(str, null, 0L, Xa3.m(22), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, (i3 & 14) | 3072, 0, 131062);
                c7639sQ.r(true);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 4));
                DA2.b(str2, null, j, Xa3.m(9), null, C1794Rg0.V, AbstractC7442rg0.R, Xa3.l(1.5d), null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, ((i3 >> 3) & 14) | 12782592 | (i3 & 896), 0, 130834);
                c7639sQ.r(true);
                z2 = z3;
            } else {
                c7639sQ.V();
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C6602oY1(str, str2, j, z2, interfaceC0035Ai0, i, i2);
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i & 57344) == 0) {
            if (c7639sQ.i(interfaceC0035Ai0)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i3 |= i6;
        }
        if ((46811 & i3) == 9362) {
            if (i7 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            C1206Lp c1206Lp2 = C8289uq0.b0;
            c2527Yh1 = C2527Yh1.b;
            mmA = KM.a(AbstractC8255ui.c, c1206Lp2, c7639sQ, 48);
            i4 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            z4 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, mmA);
            mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            mp3 = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            } else {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(AbstractC7183qh3.a(d.l(c2527Yh1, 56), RW1.a), Qh3.d(3003121664L), AbstractC5416k63.a);
            c7639sQ.b0(-685757671);
            if ((57344 & i3) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            objQ = c7639sQ.Q();
            if (z5) {
                objQ = new K4(15, interfaceC0035Ai0);
                c7639sQ.l0(objQ);
            } else {
                objQ = new K4(15, interfaceC0035Ai0);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1E2 = a.e(interfaceC3170bi1B2, z3, null, null, (InterfaceC0035Ai0) objQ, 6);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            i5 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E2);
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            } else {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            DA2.b(str, null, 0L, Xa3.m(22), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, (i3 & 14) | 3072, 0, 131062);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 4));
            DA2.b(str2, null, j, Xa3.m(9), null, C1794Rg0.V, AbstractC7442rg0.R, Xa3.l(1.5d), null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, ((i3 >> 3) & 14) | 12782592 | (i3 & 896), 0, 130834);
            c7639sQ.r(true);
            z2 = z3;
        } else {
            if (i7 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            C1206Lp c1206Lp3 = C8289uq0.b0;
            c2527Yh1 = C2527Yh1.b;
            mmA = KM.a(AbstractC8255ui.c, c1206Lp3, c7639sQ, 48);
            i4 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            z4 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, mmA);
            mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            mp3 = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            } else {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1B3 = a.b(AbstractC7183qh3.a(d.l(c2527Yh1, 56), RW1.a), Qh3.d(3003121664L), AbstractC5416k63.a);
            c7639sQ.b0(-685757671);
            if ((57344 & i3) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            objQ = c7639sQ.Q();
            if (z5) {
                objQ = new K4(15, interfaceC0035Ai0);
                c7639sQ.l0(objQ);
            } else {
                objQ = new K4(15, interfaceC0035Ai0);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1E3 = a.e(interfaceC3170bi1B3, z3, null, null, (InterfaceC0035Ai0) objQ, 6);
            interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            i5 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E3);
            if (!z4) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            } else {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            DA2.b(str, null, 0L, Xa3.m(22), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, (i3 & 14) | 3072, 0, 131062);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 4));
            DA2.b(str2, null, j, Xa3.m(9), null, C1794Rg0.V, AbstractC7442rg0.R, Xa3.l(1.5d), null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, ((i3 >> 3) & 14) | 12782592 | (i3 & 896), 0, 130834);
            c7639sQ.r(true);
            z2 = z3;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6602oY1(str, str2, j, z2, interfaceC0035Ai0, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0312  */
    /* JADX WARN: Code duplicated, block: B:128:0x033b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31, types: [int] */
    /* JADX WARN: Type inference failed for: r1v95 */
    /* JADX WARN: Type inference failed for: r1v96 */
    /* JADX WARN: Type inference failed for: r1v97 */
    /* JADX WARN: Type inference failed for: r1v98 */
    /* JADX WARN: Type inference failed for: r1v99 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r37v0, types: [sQ] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [int] */
    /* JADX WARN: Type inference failed for: r9v20 */
    public static final void e(PE pe, NE ne, C7639sQ c7639sQ, int i) {
        boolean z;
        BI bi;
        String strI;
        boolean z2;
        int iIntValue;
        ?? IntValue;
        int[] iArrCopyOf;
        C3710dj1 c3710dj1;
        ?? r10;
        String str;
        CI ci;
        DI diH;
        int[] iArr;
        OJ1 oj1A;
        Object next;
        int iIntValue2;
        Integer numValueOf;
        Object next2;
        boolean zE;
        Object next3;
        int i2;
        c7639sQ.d0(-10531223);
        boolean zU = AbstractC8011tn2.u(ne.a.a, "puzzle.", false);
        List list = MI.a;
        DI di = ne.a;
        BI biG = MI.g(di.a);
        c7639sQ.b0(-944883123);
        String str2 = di.a;
        boolean zG = c7639sQ.g(str2);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        Object obj = objQ;
        if (zG || objQ == c6536oI) {
            C9126xy1 c9126xy1H = T03.h(Boolean.FALSE, H53.Y);
            c7639sQ.l0(c9126xy1H);
            obj = c9126xy1H;
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj;
        c7639sQ.r(false);
        boolean z3 = ne.g;
        Boolean boolValueOf = Boolean.valueOf(z3);
        int i3 = ne.f;
        A03.f(boolValueOf, Integer.valueOf(i3), new C6260nG(ne, null), c7639sQ);
        C2921an c2921an = C2921an.i0;
        C4264fo0 c4264fo0 = AbstractC4532go0.m;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        float f = 14;
        float f2 = 8;
        Bb3.e(c2921an, c4264fo0, d.h(c2527Yh1, 44, 0.0f, 2), false, false, null, null, new C2175Ux1(f, f2, f, f2), AbstractC4686hO.b, c7639sQ, 113246646, 120);
        int i4 = -1;
        if (zU) {
            c7639sQ.b0(-944858096);
            Iterator it = MI.a.iterator();
            int i5 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = 1;
                    i5 = -1;
                    break;
                }
                if (AbstractC2894ag3.b("puzzle." + ((CI) it.next()).a, str2)) {
                    i2 = 1;
                    break;
                }
                i5++;
            }
            strI = AbstractC5952m63.j(R.string.toolsui_chess_puzzle_title, new Object[]{String.valueOf(i5 + i2)}, c7639sQ);
            z = false;
            c7639sQ.r(false);
            bi = biG;
        } else {
            z = false;
            c7639sQ.b0(774320386);
            bi = biG;
            if (bi == null) {
                strI = null;
            } else {
                Map map = AbstractC5481kM0.a;
                strI = AbstractC5952m63.i(AbstractC5481kM0.a(bi.a), c7639sQ);
            }
            if (strI == null) {
                strI = "";
            }
            c7639sQ.r(false);
        }
        AbstractC7956tb3.h(strI, null, false, true, AbstractC0143Bj0.l, null, c7639sQ, 27648, 38);
        c7639sQ.b0(-944849027);
        if (bi != null) {
            List list2 = bi.c;
            z2 = true;
            AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_chess_step_of, new Object[]{String.valueOf(list2.indexOf(di) + 1), String.valueOf(list2.size())}, c7639sQ), null, false, false, AbstractC0143Bj0.M, null, c7639sQ, 24576, 46);
        } else {
            z2 = true;
        }
        c7639sQ.r(z);
        if (zU) {
            iIntValue = R.string.toolsui_chess_puzzles_body;
        } else {
            Map map2 = AbstractC5481kM0.a;
            Integer num = (Integer) AbstractC5481kM0.a.get(str2);
            iIntValue = num != null ? num.intValue() : R.string.toolsui_chess_learn_body;
        }
        AbstractC7956tb3.h(AbstractC5952m63.i(iIntValue, c7639sQ), null, false, true, AbstractC0143Bj0.a0, null, c7639sQ, 27648, 38);
        KI ki = KI.a;
        LI li = ne.e;
        boolean zB = AbstractC2894ag3.b(li, ki);
        AbstractC9058xh3 abstractC9058xh3 = di.c;
        II ii = abstractC9058xh3 instanceof II ? (II) abstractC9058xh3 : null;
        HashMap map3 = new HashMap();
        if (ii != null && zB) {
            map3.put(Integer.valueOf(ii.b), new C8427vM(FG.i));
        }
        if (z3 && i3 != 0) {
            map3.put(Integer.valueOf((i3 >> 6) & 63), new C8427vM(FG.h));
        }
        if (zB && i3 != 0) {
            map3.put(Integer.valueOf((i3 >> 6) & 63), new C8427vM(FG.i));
        }
        boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
        String str3 = di.b;
        if (!zBooleanValue || zB) {
            IntValue = z;
        } else {
            List list3 = MI.a;
            OJ1 oj1A2 = AbstractC7163qd3.a(str3);
            if (oj1A2 == null) {
                IntValue = z;
            } else {
                ArrayList arrayListG = oj1A2.g();
                if (abstractC9058xh3 instanceof GI) {
                    IntValue = oj1A2.i((String) AbstractC6552oM.H(((GI) abstractC9058xh3).b));
                } else if (abstractC9058xh3 instanceof FI) {
                    Iterator it2 = arrayListG.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it2.next();
                    } while ((((Number) next3).intValue() & 63) != ((FI) abstractC9058xh3).b);
                    Integer num2 = (Integer) next3;
                    if (num2 != null) {
                        IntValue = num2.intValue();
                    } else {
                        IntValue = z;
                    }
                } else if (AbstractC2894ag3.b(abstractC9058xh3, EI.b)) {
                    Iterator it3 = arrayListG.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it3.next();
                        oj1A2.h(((Number) next2).intValue());
                        zE = oj1A2.e();
                        oj1A2.m();
                    } while (!zE);
                    Integer num3 = (Integer) next2;
                    if (num3 != null) {
                        IntValue = num3.intValue();
                    } else {
                        IntValue = z;
                    }
                } else if (AbstractC2894ag3.b(abstractC9058xh3, EI.c)) {
                    OJ1 oj1B = oj1A2.b();
                    Iterator it4 = arrayListG.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            numValueOf = null;
                            break;
                        }
                        int iIntValue3 = ((Number) it4.next()).intValue();
                        oj1B.h(iIntValue3);
                        boolean z4 = (oj1B.e() && oj1B.g().isEmpty()) ? z2 : z;
                        oj1B.m();
                        if (z4) {
                            numValueOf = Integer.valueOf(iIntValue3);
                            break;
                        }
                    }
                    if (numValueOf != null) {
                        IntValue = numValueOf.intValue();
                    } else {
                        IntValue = z;
                    }
                } else {
                    if (abstractC9058xh3 instanceof HI) {
                        Iterator it5 = arrayListG.iterator();
                        do {
                            if (!it5.hasNext()) {
                                next = null;
                                break;
                            } else {
                                next = it5.next();
                                iIntValue2 = ((Number) next).intValue();
                                List list4 = MI.a;
                            }
                        } while (!MI.a(di, iIntValue2).equals(ki));
                        Integer num4 = (Integer) next;
                        if (num4 != null) {
                            IntValue = num4.intValue();
                        }
                    } else if (!(abstractC9058xh3 instanceof II)) {
                        throw new C6288nN();
                    }
                    IntValue = z;
                }
            }
        }
        int[] iArr2 = ne.b;
        if (!z3 || i3 == 0 || (oj1A = AbstractC7163qd3.a(str3)) == null) {
            iArrCopyOf = iArr2;
        } else {
            if (oj1A.g().contains(Integer.valueOf(i3))) {
                oj1A.h(i3);
                int[] iArr3 = oj1A.a;
                iArrCopyOf = Arrays.copyOf(iArr3, iArr3.length);
            } else {
                iArrCopyOf = null;
            }
            if (iArrCopyOf == null) {
                iArrCopyOf = iArr2;
            }
        }
        Q50 q50 = Q50.O;
        List list5 = (ii != null || zB || z3) ? q50 : ne.d;
        ?? r27 = (i3 == 0 || !(zB || z3)) ? z : i3;
        if (i3 == 0 || !(zB || z3)) {
            c3710dj1 = null;
        } else {
            long j = (((long) i3) * ((long) 7)) + ((long) (zB ? z2 : 2));
            OJ1 oj1A3 = AbstractC7163qd3.a(str3);
            c3710dj1 = new C3710dj1(j, i3, (oj1A3 == null || (iArr = oj1A3.a) == null) ? 0 : iArr[(i3 >> 6) & 63]);
        }
        String str4 = str2;
        II ii2 = ii;
        String str5 = "puzzle.";
        GE.a(iArrCopyOf, false, list5, r27 == true ? 1 : 0, -1, null, c3710dj1, IntValue != 0 ? Collections.singletonList(new C2665Zq(FG.e, IntValue & 63, (IntValue >> 6) & 63)) : q50, map3, 0, AbstractC5952m63.i(R.string.toolsui_chess_board_desc, c7639sQ), C9616zn.r0, (ii == null || zB) ? null : C9616zn.s0, c7639sQ, 151020088, 48, 544);
        androidx.compose.animation.a.c(li != null, null, null, null, null, ZF2.m(-1528880495, c7639sQ, new C3410cd(li, 4)), c7639sQ, 196608, 30);
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(10), C8289uq0.X, c7639sQ, 6);
        int i6 = c7639sQ.P;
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
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
            AbstractC6494o8.n(i6, c7639sQ, i6, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        String strI2 = AbstractC5952m63.i(R.string.toolsui_chess_retry, c7639sQ);
        c7639sQ.b0(-1705616233);
        boolean zG2 = c7639sQ.g(interfaceC6123mk1);
        Object objQ2 = c7639sQ.Q();
        Object obj2 = objQ2;
        if (zG2 || objQ2 == c6536oI) {
            MB mb = new MB(interfaceC6123mk1, 17);
            c7639sQ.l0(mb);
            obj2 = mb;
        }
        InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) obj2;
        c7639sQ.r(false);
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        AbstractC7956tb3.r(strI2, interfaceC0035Ai0, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), AbstractC6726p03.k0(), null, false, c7639sQ, 0, 48);
        c7639sQ.b0(-1705611531);
        if (zB || ii2 != null) {
            r10 = 1;
        } else {
            String strI3 = AbstractC5952m63.i(R.string.toolsui_chess_show, c7639sQ);
            c7639sQ.b0(-1705608522);
            boolean zG3 = c7639sQ.g(interfaceC6123mk1);
            Object objQ3 = c7639sQ.Q();
            Object obj3 = objQ3;
            if (zG3 || objQ3 == c6536oI) {
                MB mb2 = new MB(interfaceC6123mk1, 18);
                c7639sQ.l0(mb2);
                obj3 = mb2;
            }
            InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) obj3;
            c7639sQ.r(false);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            r10 = 1;
            AbstractC7956tb3.r(strI3, interfaceC0035Ai1, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), AbstractC9058xh3.a(), null, false, c7639sQ, 0, 48);
        }
        c7639sQ.r(false);
        c7639sQ.r(r10);
        if (zB) {
            if (zU) {
                Iterator it6 = MI.a.iterator();
                int i7 = 0;
                while (true) {
                    if (!it6.hasNext()) {
                        str = str4;
                        break;
                    }
                    String str6 = str5;
                    str = str4;
                    if (AbstractC2894ag3.b(str6 + ((CI) it6.next()).a, str)) {
                        i4 = i7;
                        break;
                    } else {
                        i7 += r10;
                        str4 = str;
                        str5 = str6;
                    }
                }
                ci = (CI) AbstractC6552oM.L(i4 + 1, MI.a);
            } else {
                str = str4;
                ci = null;
            }
            if (zU) {
                diH = null;
            } else {
                List list6 = MI.a;
                diH = MI.h(str);
            }
            if (ci == null && diH == null) {
                c7639sQ.b0(778367808);
                AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_chess_done_all, c7639sQ), null, false, false, AbstractC0143Bj0.a0, new C8427vM(C0247Cj0.A), c7639sQ, 24576, 14);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(778099317);
                String strI4 = AbstractC5952m63.i(R.string.toolsui_chess_next, c7639sQ);
                c7639sQ.b0(-944729121);
                boolean zG4 = c7639sQ.g(ci) | c7639sQ.g(diH);
                Object objQ4 = c7639sQ.Q();
                Object obj4 = objQ4;
                if (zG4 || objQ4 == c6536oI) {
                    D1 d1 = new D1(16, ci, diH);
                    c7639sQ.l0(d1);
                    obj4 = d1;
                }
                c7639sQ.r(false);
                AbstractC7956tb3.q(strI4, (InterfaceC0035Ai0) obj4, null, AbstractC6726p03.J(), false, c7639sQ, 0, 20);
                c7639sQ.r(false);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(pe, ne, i, 11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r3v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [fj1] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [sQ] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public static final void f(List list, ArrayList arrayList, C7639sQ c7639sQ, int i) throws Throwable {
        ?? r4;
        ?? r5;
        C7639sQ c7639sQ2 = c7639sQ;
        c7639sQ2.d0(-54618497);
        c7639sQ2.b0(2058304637);
        int i2 = 0;
        if (list.isEmpty()) {
            AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_chess_moves_empty, c7639sQ2), null, false, false, null, null, c7639sQ, 0, 62);
            c7639sQ2.r(false);
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7064qG(i, 0, list, arrayList);
                return;
            }
            return;
        }
        c7639sQ2.r(false);
        int i3 = 1;
        X02 x02C = AbstractC9058xh3.c(0, c7639sQ2, 0, 1);
        Integer numValueOf = Integer.valueOf(list.size());
        c7639sQ2.b0(2058310362);
        boolean zG = c7639sQ2.g(x02C);
        Object objQ = c7639sQ.Q();
        Throwable th = null;
        if (zG || objQ == C6300nQ.a) {
            objQ = new C7331rG(x02C, null);
            c7639sQ2.l0(objQ);
        }
        c7639sQ2.r(false);
        A03.e(c7639sQ2, (InterfaceC0555Fi0) objQ, numValueOf);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        InterfaceC3170bi1 interfaceC3170bi1B = AbstractC9058xh3.b(d.d(c2527Yh1, 1.0f), x02C);
        C1309Mp c1309Mp = C8289uq0.Y;
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ2, 48);
        int i4 = c7639sQ2.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1B);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z = c7639sQ2.a instanceof InterfaceC5041ii;
        if (!z) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ2.O) {
            c7639sQ2.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ2, C4962iQ.f, c3118bX1B);
        Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
            AbstractC6494o8.n(i4, c7639sQ2, i4, mp);
        }
        Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
        VI1 vi1 = (VI1) AbstractC6552oM.K(list);
        boolean z2 = vi1 != null && vi1.e == 1;
        c7639sQ2.b0(-1526220968);
        int i5 = 0;
        for (Object obj : list) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                Throwable th2 = th;
                AbstractC6820pM.q();
                throw th2;
            }
            VI1 vi2 = (VI1) obj;
            int i7 = vi2.e == 0 ? i3 : i2;
            c7639sQ2.b0(-1526218936);
            if (i7 != 0 || (i5 == 0 && z2)) {
                DA2.b(AbstractC0094Ax.e((z2 ? i6 / 2 : i5 / 2) + i3, "."), androidx.compose.foundation.layout.a.q(c2527Yh1, 6, 0.0f, 2, 0.0f, 10), C0247Cj0.k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.M, c7639sQ, 48, 1572864, 65528);
                r4 = c7639sQ;
                r5 = 0;
            } else {
                r5 = i2;
                r4 = c7639sQ2;
            }
            r4.r(r5);
            int i8 = i5;
            ?? r2 = i8 == list.size() - 1 ? 1 : r5;
            C2527Yh1 c2527Yh2 = c2527Yh1;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh2, RW1.b(AbstractC0039Aj0.p));
            long j = r2 != 0 ? C0247Cj0.c : C8427vM.g;
            GD0 gd0 = AbstractC5416k63.a;
            float f = 3;
            InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(a.b(interfaceC3170bi1A, j, gd0), 6, f);
            C1309Mp c1309Mp2 = c1309Mp;
            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp2, r4, 48);
            int i9 = r4.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(r4, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD1 = C4962iQ.b;
            if (z == 0) {
                AbstractC2904ai3.m();
                throw th;
            }
            c7639sQ.f0();
            if (r4.O) {
                r4.m(c4643hD1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(r4, C4962iQ.f, c3118bX1B2);
            Ve3.g(r4, C4962iQ.e, ab1N2);
            MP mp2 = C4962iQ.g;
            if (r4.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i9))) {
                AbstractC6494o8.n(i9, r4, i9, mp2);
            }
            Ve3.g(r4, C4962iQ.d, interfaceC3170bi1C2);
            ?? r3 = arrayList != null ? (EnumC4245fj1) AbstractC6552oM.L(i8, arrayList) : th;
            r4.b0(-2088139373);
            if (r3 != 0) {
                AbstractC1837Rr.a(a.b(AbstractC7183qh3.a(d.l(c2527Yh2, 7), RW1.a), C(r3), gd0), r4, r5);
                AbstractC4857i13.a(r4, d.p(c2527Yh2, f));
            }
            r4.r(r5);
            DA2.b(vi2.b, null, r2 != 0 ? C0247Cj0.q : C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.G, c7639sQ, 0, 1572864, 65530);
            c7639sQ.r(true);
            c7639sQ2 = c7639sQ;
            i3 = 1;
            i5 = i6;
            c1309Mp = c1309Mp2;
            z = z;
            c2527Yh1 = c2527Yh2;
            th = th;
            i2 = 0;
        }
        BO1 bo1G = AbstractC9355yo2.g(c7639sQ2, i2, i3);
        if (bo1G != null) {
            bo1G.d = new C7064qG(i, 1, list, arrayList);
        }
    }

    public static final void g(C9471zF c9471zF, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0763Hi0 interfaceC0763Hi0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1215277441);
        c7639sQ.b0(1906809275);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = R03.d(2);
            c7639sQ.l0(objQ);
        }
        C8322uy1 c8322uy1 = (C8322uy1) objQ;
        Object objI = AbstractC9355yo2.i(1906811843, c7639sQ, false);
        H53 h53 = H53.Y;
        if (objI == c6536oI) {
            objI = AbstractC1329Mu.b(c9471zF.c, h53, c7639sQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(1906813682, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h(Float.valueOf(c9471zF.d), h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(1906816036, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = AbstractC1329Mu.b(c9471zF.e, h53, c7639sQ);
        }
        c7639sQ.r(false);
        Z93.a(interfaceC0035Ai0, null, ZF2.m(151274248, c7639sQ, new C7599sG(interfaceC0763Hi0, interfaceC0035Ai0, c8322uy1, interfaceC6123mk1, c9471zF, interfaceC6123mk2, (InterfaceC6123mk1) objI3)), c7639sQ, ((i >> 3) & 14) | 384, 2);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) c9471zF, interfaceC0035Ai0, (InterfaceC0347Di0) interfaceC0763Hi0, i, 11);
        }
    }

    public static final void h(String str, int i, ArrayList arrayList, int i2, boolean z, boolean z2, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i3, int i4) {
        String upperCase;
        c7639sQ.d0(-2128964836);
        InterfaceC0555Fi0 interfaceC0555Fi1 = (i4 & 64) != 0 ? null : interfaceC0555Fi0;
        int iCharCount = 0;
        while (true) {
            if (iCharCount >= str.length()) {
                upperCase = "?";
                break;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if (Character.isLetterOrDigit(iCodePointAt)) {
                upperCase = new String(Character.toChars(iCodePointAt)).toUpperCase(Locale.ROOT);
                break;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        List list = C0247Cj0.H;
        int size = list.size();
        AbstractC7956tb3.j(upperCase, str, ((C8427vM) list.get(size > 0 ? Math.floorMod(str.hashCode(), size) : 0)).a, z, null, ZF2.m(1096860522, c7639sQ, new C8403vG(i, i2, arrayList)), ZF2.m(-905813199, c7639sQ, new C8671wG(z2, interfaceC0555Fi1, 0)), c7639sQ, ((i3 << 3) & 112) | 1769472 | ((i3 >> 3) & 7168), 16);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8939xG(str, i, arrayList, i2, z, z2, interfaceC0555Fi1, i3, i4);
        }
    }

    public static final void i(int i, A1 a1, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i2) {
        int i3;
        c7639sQ.d0(-2099720863);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.i(a1) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Z93.a(interfaceC0035Ai0, null, ZF2.m(1675622648, c7639sQ, new BG(i, 0, a1)), c7639sQ, ((i3 >> 6) & 14) | 384, 2);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1202Lo(i, a1, interfaceC0035Ai0, i2, 2);
        }
    }

    public static final void j(PE pe, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1911003272);
        InterfaceC3170bi1 interfaceC3170bi1D = d.d(C2527Yh1.b, 1.0f);
        Ki3 ki3 = AbstractC8255ui.a;
        float f = 8;
        AbstractC3956ef0.a(interfaceC3170bi1D, AbstractC8255ui.h(f), AbstractC8255ui.g(f + AbstractC0039Aj0.q1), 0, 0, null, ZF2.m(1687051869, c7639sQ, new C3410cd(pe, 6)), c7639sQ, 1573302, 56);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5188jG(pe, i, 4);
        }
    }

    public static final void k(long j, boolean z, boolean z2, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(995151389);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.h(z2) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            BA0 ba0H = AbstractC9048xf3.h(0, c7639sQ, "hud");
            C5407k5 c5407k5 = AbstractC6207n40.d;
            C9184yA0 c9184yA0C = AbstractC9048xf3.c(ba0H, 0.0f, 1.0f, Ea3.d(Ea3.h(2800, 0, c5407k5, 2), 2, 4), "sweep", c7639sQ, 29112, 0);
            C9184yA0 c9184yA0C2 = AbstractC9048xf3.c(ba0H, 0.0f, 360.0f, Ea3.d(Ea3.h(6000, 0, c5407k5, 2), 0, 6), "rot", c7639sQ, 29112, 0);
            C9184yA0 c9184yA0C3 = AbstractC9048xf3.c(ba0H, 0.35f, 1.0f, Ea3.d(Ea3.h(900, 0, null, 6), 2, 4), "pulse", c7639sQ, 29112, 0);
            FillElement fillElement = d.c;
            c7639sQ.b0(1893356645);
            boolean zG = ((i3 & 14) == 4) | ((i3 & 112) == 32) | c7639sQ.g(c9184yA0C3) | c7639sQ.g(c9184yA0C2) | c7639sQ.g(c9184yA0C) | ((i3 & 896) == 256);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C6870pY1(j, z, z2, c9184yA0C3, c9184yA0C2, c9184yA0C);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC6106mg3.a(fillElement, (InterfaceC0139Bi0) objQ, c7639sQ, 6);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7138qY1(j, z, z2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x039f  */
    /* JADX WARN: Code duplicated, block: B:102:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:109:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:112:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:114:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:115:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:120:0x0411  */
    /* JADX WARN: Code duplicated, block: B:123:0x0425  */
    /* JADX WARN: Code duplicated, block: B:124:0x0433  */
    /* JADX WARN: Code duplicated, block: B:127:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:129:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:130:0x0524  */
    /* JADX WARN: Code duplicated, block: B:133:0x053c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0549  */
    /* JADX WARN: Code duplicated, block: B:138:0x059a  */
    /* JADX WARN: Code duplicated, block: B:139:0x059e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:141:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:149:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:152:0x0634  */
    /* JADX WARN: Code duplicated, block: B:154:0x063b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0643  */
    /* JADX WARN: Code duplicated, block: B:161:0x0663  */
    /* JADX WARN: Code duplicated, block: B:167:0x0703  */
    /* JADX WARN: Code duplicated, block: B:168:0x0706  */
    /* JADX WARN: Code duplicated, block: B:171:0x0756  */
    /* JADX WARN: Code duplicated, block: B:173:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:176:0x0804  */
    /* JADX WARN: Code duplicated, block: B:178:0x080b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0813  */
    /* JADX WARN: Code duplicated, block: B:185:0x0833  */
    /* JADX WARN: Code duplicated, block: B:190:0x085e  */
    /* JADX WARN: Code duplicated, block: B:191:0x086b  */
    /* JADX WARN: Code duplicated, block: B:194:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:196:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:197:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:202:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:207:0x0954  */
    /* JADX WARN: Code duplicated, block: B:208:0x0958  */
    /* JADX WARN: Code duplicated, block: B:211:0x0961  */
    /* JADX WARN: Code duplicated, block: B:212:0x0965  */
    /* JADX WARN: Code duplicated, block: B:215:0x0972  */
    /* JADX WARN: Code duplicated, block: B:216:0x0974  */
    /* JADX WARN: Code duplicated, block: B:222:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:224:0x09ae  */
    /* JADX WARN: Code duplicated, block: B:226:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:228:0x09b8  */
    /* JADX WARN: Code duplicated, block: B:230:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:232:0x09ca  */
    /* JADX WARN: Code duplicated, block: B:99:0x0398  */
    public static final void l(long j, C7639sQ c7639sQ, int i) {
        int i2;
        InterfaceC6123mk1 interfaceC6123mk1;
        MP mp;
        b bVar;
        InterfaceC6123mk1 interfaceC6123mk2;
        float f;
        C6536oI c6536oI;
        C1206Lp c1206Lp;
        MM mmA;
        int i3;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C1309Mp c1309Mp;
        C3118bX1 c3118bX1B;
        int i4;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        QW1 qw1;
        long j2;
        C1290Mk0 c1290Mk0;
        int i5;
        String strConcat;
        long j3;
        int i6;
        long j4;
        MM mmA2;
        int i7;
        AB1 ab1N3;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        MP mp2;
        MP mp3;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        String str;
        C4506gi c4506gi;
        GD0 gd0;
        C2527Yh1 c2527Yh1;
        C2527Yh1 c2527Yh2;
        C3118bX1 c3118bX1B2;
        int i8;
        AB1 ab1N4;
        InterfaceC3170bi1 interfaceC3170bi1C4;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        MP mp4;
        Object objQ;
        InterfaceC6123mk1 interfaceC6123mk3;
        InterfaceC6123mk1 interfaceC6123mk4;
        MP mp5;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i9;
        AB1 ab1N5;
        InterfaceC3170bi1 interfaceC3170bi1C5;
        long j5;
        String str2;
        int i10;
        long j6;
        int i11 = 22;
        int i12 = 6;
        c7639sQ.d0(-235914571);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
            j5 = j;
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            Object objQ2 = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ2 == obj) {
                objQ2 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ2).O;
            GD0 gd1 = MayaForegroundService.T5;
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(MayaForegroundService.k6, c7639sQ);
            boolean z = ((EnumC5004ia1) interfaceC6123mk1F.getValue()) == EnumC5004ia1.Q || ((EnumC5004ia1) interfaceC6123mk1F.getValue()) == EnumC5004ia1.R;
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(MayaForegroundService.J6, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F3 = I2.f(MayaForegroundService.L6, c7639sQ);
            c7639sQ.b0(1515515198);
            Object objQ3 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ3 == obj) {
                objQ3 = AbstractC1329Mu.b(AbstractC4986iW.d(context, "android.permission.CAMERA") == 0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objQ3;
            c7639sQ.r(false);
            I2 i13 = new I2(i12);
            c7639sQ.b0(1515524814);
            Object objQ4 = c7639sQ.Q();
            if (objQ4 == obj) {
                objQ4 = new C4187fX0(interfaceC6123mk5, i11);
                c7639sQ.l0(objQ4);
            }
            c7639sQ.r(false);
            BU0 bu0G = AbstractC7837t83.g(i13, (InterfaceC0139Bi0) objQ4, c7639sQ, 56);
            UG2 ug2 = UG2.a;
            A03.e(c7639sQ, new C7673sY1(bu0G, interfaceC6123mk5, null), ug2);
            c7639sQ.b0(1515530275);
            boolean zBooleanValue = ((Boolean) interfaceC6123mk5.getValue()).booleanValue();
            C1413Np c1413Np = C8289uq0.S;
            GD0 gd2 = AbstractC5416k63.a;
            if (!zBooleanValue) {
                InterfaceC3170bi1 interfaceC3170bi1B = a.b(d.c, C8427vM.b, gd2);
                InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                int i14 = c7639sQ.P;
                AB1 ab1N6 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C6 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
                InterfaceC5228jQ.g.getClass();
                InterfaceC0035Ai0 interfaceC0035Ai3 = C4962iQ.b;
                if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai3);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E2);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N6);
                MP mp6 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i14))) {
                    AbstractC6494o8.n(i14, c7639sQ, i14, mp6);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C6);
                String strI = AbstractC5952m63.i(R.string.shell_scan_permission, c7639sQ);
                C4506gi.a.a();
                DA2.b(strI, null, C4506gi.c().q, Xa3.m(14), null, null, null, 0L, null, C9131xz2.a(), Xa3.m(22), 0, false, 0, 0, null, null, c7639sQ, 3072, 6, 129522);
                BO1 bo1G = AbstractC9355yo2.g(c7639sQ, true, false);
                if (bo1G != null) {
                    bo1G.d = new WD(j, i, 8);
                    return;
                }
                return;
            }
            Object objI = AbstractC9355yo2.i(1515543654, c7639sQ, false);
            if (objI == obj) {
                objI = T03.h(MayaForegroundService.D6, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1515546215, c7639sQ, false);
            if (objI2 == obj) {
                objI2 = T03.h("", h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(1515547942, c7639sQ, false);
            if (objI3 == obj) {
                objI3 = AbstractC7896tN0.f(0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(1515549818, c7639sQ, false);
            Object obj2 = objI4;
            if (objI4 == obj) {
                WK1 wk1 = new WK1(context);
                wk1.setImplementationMode(SK1.COMPATIBLE);
                c7639sQ.l0(wk1);
                obj2 = wk1;
            }
            WK1 wk2 = (WK1) obj2;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C7941tY1(context, wk2, interfaceC6123mk6, interfaceC6123mk7, null), (String) interfaceC6123mk6.getValue());
            A03.a(ug2, C4456gX1.s0, c7639sQ);
            A03.e(c7639sQ, new C8477vY1(z, wk2, context, interfaceC6123mk6, null), Boolean.valueOf(z));
            Boolean boolValueOf = Boolean.valueOf(m(interfaceC6123mk1F2));
            c7639sQ.b0(1515664026);
            boolean zG = c7639sQ.g(interfaceC6123mk1F2);
            Object objQ5 = c7639sQ.Q();
            if (zG || objQ5 == obj) {
                objQ5 = new C8745wY1(interfaceC6123mk8, interfaceC6123mk1F2, null);
                c7639sQ.l0(objQ5);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ5, boolValueOf);
            String str3 = (String) interfaceC6123mk1F3.getValue();
            c7639sQ.b0(1515669548);
            boolean zG2 = c7639sQ.g(interfaceC6123mk1F3);
            Object objQ6 = c7639sQ.Q();
            if (zG2 || objQ6 == obj) {
                objQ6 = new C9013xY1(interfaceC6123mk1F3, interfaceC6123mk7, null);
                c7639sQ.l0(objQ6);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ6, str3);
            String str4 = (String) interfaceC6123mk7.getValue();
            c7639sQ.b0(1515674605);
            Object objQ7 = c7639sQ.Q();
            if (objQ7 == obj) {
                objQ7 = new C9281yY1(interfaceC6123mk7, null);
                c7639sQ.l0(objQ7);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objQ7, str4);
            c7639sQ.b0(1515679017);
            Object objQ8 = c7639sQ.Q();
            if (objQ8 == obj) {
                objQ8 = AbstractC7896tN0.f(4096, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objQ8;
            Object objI5 = AbstractC9355yo2.i(1515680943, c7639sQ, false);
            if (objI5 == obj) {
                objI5 = new C7405rY1(interfaceC6123mk9, null);
                c7639sQ.l0(objI5);
            }
            c7639sQ.r(false);
            A03.e(c7639sQ, (InterfaceC0555Fi0) objI5, ug2);
            C2527Yh1 c2527Yh3 = C2527Yh1.b;
            FillElement fillElement = d.c;
            InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(fillElement, C8427vM.b, gd2);
            InterfaceC2611Zc1 interfaceC2611Zc1E3 = AbstractC1837Rr.e(C8289uq0.O, false);
            int i15 = c7639sQ.P;
            AB1 ab1N7 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C7 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai4 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai4);
            } else {
                c7639sQ.o0();
            }
            MP mp7 = C4962iQ.f;
            Ve3.g(c7639sQ, mp7, interfaceC2611Zc1E3);
            MP mp8 = C4962iQ.e;
            Ve3.g(c7639sQ, mp8, ab1N7);
            MP mp9 = C4962iQ.g;
            if (c7639sQ.O) {
                interfaceC6123mk1 = interfaceC6123mk8;
            } else {
                interfaceC6123mk1 = interfaceC6123mk8;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i15))) {
                }
                mp = C4962iQ.d;
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C7);
                bVar = b.a;
                androidx.compose.ui.viewinterop.a.a(new C8375v90(wk2, 2), fillElement, null, c7639sQ, 48);
                interfaceC6123mk2 = interfaceC6123mk1;
                k(j, z, m(interfaceC6123mk1F2), c7639sQ, i2 & 14);
                f = 20;
                InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(c2527Yh3, f, 14);
                c6536oI = AbstractC8255ui.c;
                c1206Lp = C8289uq0.a0;
                mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
                i3 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                if (c7639sQ.a instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai4);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp7, mmA);
                Ve3.g(c7639sQ, mp8, ab1N);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                    AbstractC6494o8.n(i3, c7639sQ, i3, mp9);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C);
                c1309Mp = C8289uq0.Y;
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                i4 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh3);
                if (c7639sQ.a instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai4);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp7, c3118bX1B);
                Ve3.g(c7639sQ, mp8, ab1N2);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ, i4, mp9);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C2);
                float f2 = 7;
                InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh3, f2);
                qw1 = RW1.a;
                InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1L, qw1);
                if (z) {
                    C4506gi.a.a();
                    j2 = C4506gi.c().n;
                } else {
                    C4506gi.a.a();
                    j2 = C4506gi.c().r;
                }
                AbstractC1837Rr.a(a.b(interfaceC3170bi1A, j2, gd2), c7639sQ, 0);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh3, f2));
                long jM = Xa3.m(13);
                C1794Rg0 c1794Rg0 = C1794Rg0.X;
                c1290Mk0 = AbstractC7442rg0.R;
                i5 = (i2 << 6) & 896;
                DA2.b("MAYA VISION", null, j, jM, null, c1794Rg0, c1290Mk0, Xa3.m(3), null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, i5 | 12782598, 0, 130834);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh3, 0));
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC1837Rr.a(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), c7639sQ, 0);
                if (m(interfaceC6123mk1F2)) {
                    strConcat = String.format(AbstractC1329Mu.g("● REC ", ((Number) interfaceC6123mk2.getValue()).intValue() / 60, ":%02d"), Arrays.copyOf(new Object[]{Integer.valueOf(((Number) interfaceC6123mk2.getValue()).intValue() % 60)}, 1));
                } else {
                    strConcat = ((String) interfaceC6123mk6.getValue()).toUpperCase(Locale.ROOT).concat(" CAM");
                }
                if (m(interfaceC6123mk1F2)) {
                    C4506gi.a.a();
                    j3 = C4506gi.c().o;
                } else {
                    C4506gi.a.a();
                    j3 = C4506gi.c().q;
                }
                DA2.b(strConcat, null, j3, Xa3.m(11), null, C1794Rg0.V, c1290Mk0, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 199680, 0, 130962);
                c7639sQ.r(true);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, 3));
                if (m(interfaceC6123mk1F2)) {
                    i6 = R.string.shell_scan_status_recording;
                } else if (z) {
                    i6 = R.string.shell_scan_status_live;
                } else {
                    i6 = R.string.shell_scan_status_standby;
                }
                String strI2 = AbstractC5952m63.i(i6, c7639sQ);
                if (!z || m(interfaceC6123mk1F2)) {
                    C4506gi.a.a();
                    j4 = C4506gi.c().n;
                } else {
                    C4506gi.a.a();
                    j4 = C4506gi.c().q;
                }
                DA2.b(strI2, null, j4, Xa3.m(10), null, null, c1290Mk0, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 3072, 0, 130994);
                c7639sQ.r(true);
                InterfaceC3170bi1 interfaceC3170bi1Q = androidx.compose.foundation.layout.a.q(bVar.b(c2527Yh3, C8289uq0.U), f, 0.0f, 0.0f, 118, 6);
                mmA2 = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
                i7 = c7639sQ.P;
                ab1N3 = c7639sQ.n();
                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
                if (c7639sQ.a instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    interfaceC0035Ai0 = interfaceC0035Ai4;
                    c7639sQ.m(interfaceC0035Ai0);
                } else {
                    interfaceC0035Ai0 = interfaceC0035Ai4;
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp7, mmA2);
                Ve3.g(c7639sQ, mp8, ab1N3);
                if (c7639sQ.O && AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                    mp2 = mp9;
                } else {
                    mp2 = mp9;
                    AbstractC6494o8.n(i7, c7639sQ, i7, mp2);
                }
                Ve3.g(c7639sQ, mp, interfaceC3170bi1C3);
                mp3 = mp2;
                interfaceC0035Ai1 = interfaceC0035Ai0;
                DA2.b(AbstractC1258Mc0.j("FRM ", String.format("%06d", Arrays.copyOf(new Object[]{Integer.valueOf(((Number) interfaceC6123mk9.getValue()).intValue())}, 1)), "  SIG ", String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(((Number) interfaceC6123mk9.getValue()).intValue() % 255)}, 1))), null, C8427vM.b(0.75f, j), Xa3.m(9), null, null, c1290Mk0, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 3072, 0, 130994);
                if (z) {
                    str = "AI-FEED 0.8 FPS  LATENCY OK";
                } else {
                    str = "AI-FEED OFFLINE";
                }
                c4506gi = C4506gi.a;
                c4506gi.a();
                DA2.b(str, null, C8427vM.b(0.8f, C4506gi.c().q), Xa3.m(9), null, null, c1290Mk0, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 3072, 0, 130994);
                c7639sQ.b0(-1459301869);
                if (!AbstractC8011tn2.o((String) interfaceC6123mk7.getValue())) {
                    float f3 = 4;
                    String str5 = (String) AbstractC6494o8.i(c2527Yh3, f3, c7639sQ, interfaceC6123mk7);
                    c4506gi.a();
                    gd0 = gd2;
                    c2527Yh1 = c2527Yh3;
                    DA2.b(str5, androidx.compose.foundation.layout.a.n(a.b(AbstractC7183qh3.a(c2527Yh3, RW1.b(6)), Qh3.d(3422552064L), gd2), 8, f3), C4506gi.c().p, Xa3.m(11), null, null, c1290Mk0, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 3072, 0, 130992);
                } else {
                    gd0 = gd2;
                    c2527Yh1 = c2527Yh3;
                }
                c7639sQ.r(false);
                c7639sQ.r(true);
                c2527Yh2 = c2527Yh1;
                InterfaceC3170bi1 interfaceC3170bi1Q2 = androidx.compose.foundation.layout.a.q(bVar.b(c2527Yh2, C8289uq0.V), 0.0f, 0.0f, 0.0f, 24, 7);
                c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.g(30), c1309Mp, c7639sQ, 54);
                i8 = c7639sQ.P;
                ab1N4 = c7639sQ.n();
                interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q2);
                if (c7639sQ.a instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                    c7639sQ.m(interfaceC0035Ai2);
                } else {
                    interfaceC0035Ai2 = interfaceC0035Ai1;
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp7, c3118bX1B2);
                Ve3.g(c7639sQ, mp8, ab1N4);
                if (c7639sQ.O && AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i8))) {
                    mp4 = mp3;
                } else {
                    mp4 = mp3;
                    AbstractC6494o8.n(i8, c7639sQ, i8, mp4);
                }
                Ve3.g(c7639sQ, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0840: INVOKE (r76v0 'c7639sQ' sQ), (r63v0 ?? I:??[OBJECT, ARRAY]), (r0v70 'interfaceC3170bi1C4' bi1) STATIC call: Ve3.g(sQ, Fi0, java.lang.Object):void A[MD:(sQ, Fi0, java.lang.Object):void (m)] in method: jh3.l(long, sQ, int):void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r63v0 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 2517
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC5307jh3.l(long, sQ, int):void");
            }

            public static final boolean m(InterfaceC6123mk1 interfaceC6123mk1) {
                return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            }

            public static final void n(PE pe, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i) {
                c7639sQ.d0(-1515920082);
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 2));
                int[] iArr = AbstractC7163qd3.a("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1").a;
                GE.a(Arrays.copyOf(iArr, iArr.length), false, Q50.O, 0, -1, O93.a(c2527Yh1, 0.92f), null, null, null, 0, AbstractC5952m63.i(R.string.toolsui_chess_board_desc, c7639sQ), null, null, c7639sQ, 224696, 0, 7104);
                AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_chess_welcome_title, c7639sQ), null, false, true, AbstractC0143Bj0.l, null, c7639sQ, 27648, 38);
                AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_chess_welcome_body, c7639sQ), null, false, false, AbstractC0143Bj0.a0, null, c7639sQ, 24576, 46);
                AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_chess_rating_line, new Object[]{String.valueOf(pe.p.a)}, c7639sQ), null, false, false, AbstractC0143Bj0.t, new C8427vM(C0247Cj0.n), c7639sQ, 24576, 14);
                AbstractC7956tb3.q(AbstractC5952m63.i(R.string.toolsui_chess_new_game, c7639sQ), interfaceC0035Ai0, null, AbstractC6726p03.o(), false, c7639sQ, i & 112, 20);
                AbstractC7956tb3.r(AbstractC5952m63.i(R.string.toolsui_chess_welcome_learn, c7639sQ), interfaceC0035Ai1, null, AbstractC6726p03.q(), null, false, c7639sQ, (i >> 3) & 112, 52);
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new B1((Object) pe, interfaceC0035Ai0, (InterfaceC0347Di0) interfaceC0035Ai1, i, 12);
                }
            }

            public static final void o(ArrayList arrayList, C7639sQ c7639sQ, int i) {
                c7639sQ.d0(-67332234);
                if (arrayList.isEmpty()) {
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C3583dG(i, 0, arrayList);
                        return;
                    }
                    return;
                }
                List listK0 = AbstractC6552oM.k0(arrayList, new C8751wa(21));
                AbstractC6106mg3.a(d.p(d.f(C2527Yh1.b, 20), (listK0.size() * 12) + 8), new C2393Xa(6, listK0), c7639sQ, 0);
                BO1 bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new C3583dG(i, 1, arrayList);
                }
            }

            public static final void p(PE pe, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0035Ai0 interfaceC0035Ai2, C7639sQ c7639sQ, int i) {
                int i2;
                c7639sQ.d0(-1329421763);
                c7639sQ.b0(121515659);
                Object objQ = c7639sQ.Q();
                if (objQ == C6300nQ.a) {
                    int[] iArr = AbstractC7163qd3.a("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1").a;
                    objQ = Arrays.copyOf(iArr, iArr.length);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 2));
                GE.a((int[]) objQ, false, Q50.O, 0, -1, null, null, null, null, 0, AbstractC5952m63.i(R.string.toolsui_chess_board_desc, c7639sQ), null, null, c7639sQ, 28088, 0, 7136);
                Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, C8289uq0.b0, ZF2.m(-1961331986, c7639sQ, new C6995q1((Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), 1)), c7639sQ, 14155782, 62);
                AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_chess_rating_line, new Object[]{String.valueOf(pe.p.a)}, c7639sQ), null, false, false, AbstractC0143Bj0.t, new C8427vM(C0247Cj0.n), c7639sQ, 24576, 14);
                if (pe.b) {
                    c7639sQ.b0(-526616191);
                    i2 = i;
                    AbstractC7956tb3.l((i2 << 3) & 896, c7639sQ, interfaceC0035Ai0, null, AbstractC5952m63.i(R.string.toolsui_chess_home_continue, c7639sQ), AbstractC5952m63.i(pe.d == pe.e ? R.string.toolsui_chess_your_turn : R.string.toolsui_chess_her_turn, c7639sQ));
                    c7639sQ.r(false);
                } else {
                    i2 = i;
                    c7639sQ.b0(-526353962);
                    AbstractC7956tb3.i(AbstractC6726p03.o(), AbstractC5952m63.i(R.string.toolsui_chess_tab_play, c7639sQ), AbstractC5952m63.i(R.string.toolsui_chess_home_play_sub, c7639sQ), interfaceC0035Ai0, null, C4264fo0.a(AbstractC4532go0.a, 0L, 0L, 0L, AbstractC0143Bj0.l, 95), C0247Cj0.p, c7639sQ, (i2 << 6) & 7168, 16);
                    c7639sQ.r(false);
                }
                AbstractC7956tb3.i(AbstractC6726p03.q(), AbstractC5952m63.i(R.string.toolsui_chess_tab_learn, c7639sQ), AbstractC5952m63.i(R.string.toolsui_chess_home_learn_sub, c7639sQ), interfaceC0035Ai1, null, null, 0L, c7639sQ, (i2 << 3) & 7168, 112);
                AbstractC7956tb3.i(AbstractC6726p03.M(), AbstractC5952m63.i(R.string.toolsui_chess_tab_games, c7639sQ), AbstractC5952m63.i(R.string.toolsui_chess_home_games_sub, c7639sQ), interfaceC0035Ai2, null, null, 0L, c7639sQ, i2 & 7168, 112);
                AbstractC4191fY0.d("chess", null, c7639sQ, 6);
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new T8((Object) pe, (Object) interfaceC0035Ai0, (InterfaceC0347Di0) interfaceC0035Ai1, (InterfaceC0347Di0) interfaceC0035Ai2, i, 1);
                }
            }

            public static final void q(int i, C8322uy1 c8322uy1) {
                c8322uy1.i(i);
            }

            public static final void r(ME me, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i) {
                int i2;
                String strC;
                int i3;
                c7639sQ.d0(2069093083);
                if ((i & 14) == 0) {
                    i2 = (c7639sQ.g(me) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 112) == 0) {
                    i2 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
                }
                if ((i & 896) == 0) {
                    i2 |= c7639sQ.i(interfaceC0035Ai1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                }
                if ((i2 & 731) == 146 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    boolean z = me.b == me.c;
                    int i4 = me.a;
                    if (AbstractC1258Mc0.a(i4)) {
                        strC = PU1.c(c7639sQ, -1249418171, R.string.toolsui_chess_end_draw, c7639sQ, false);
                    } else {
                        strC = z ? PU1.c(c7639sQ, -1249416156, R.string.toolsui_chess_end_win, c7639sQ, false) : PU1.c(c7639sQ, -1249414139, R.string.toolsui_chess_end_loss, c7639sQ, false);
                    }
                    int iC = AbstractC0094Ax.C(i4);
                    if (iC == 1) {
                        i3 = R.string.toolsui_chess_why_checkmate;
                    } else if (iC == 2) {
                        i3 = R.string.toolsui_chess_why_stalemate;
                    } else if (iC == 3) {
                        i3 = R.string.toolsui_chess_why_fifty;
                    } else if (iC != 4) {
                        i3 = iC != 6 ? R.string.toolsui_chess_why_material : R.string.toolsui_chess_why_resigned;
                    } else {
                        i3 = R.string.toolsui_chess_why_repetition;
                    }
                    String strI = AbstractC5952m63.i(i3, c7639sQ);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1B = a.b(AbstractC7183qh3.a(d.c, RW1.b(14)), FG.k, AbstractC5416k63.a);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    int i5 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z2 = c7639sQ.a instanceof InterfaceC5041ii;
                    if (!z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    InterfaceC3170bi1 interfaceC3170bi1M = androidx.compose.foundation.layout.a.m(AbstractC9058xh3.d(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ, 0, 1)), 16);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                    int i6 = c7639sQ.P;
                    AB1 ab1N2 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
                    if (!z2) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp, mmA);
                    Ve3.g(c7639sQ, mp2, ab1N2);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                        AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, C0247Cj0.b, AbstractC2889af3.a(AbstractC0039Aj0.u1, z ? C0247Cj0.n : C0247Cj0.h), null, AbstractC8255ui.g(8), C8289uq0.b0, ZF2.m(-344053296, c7639sQ, new C6780pC(z, strC, strI, me, interfaceC0035Ai0, interfaceC0035Ai1)), c7639sQ, 14352390, 18);
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new B1((Object) me, interfaceC0035Ai0, (InterfaceC0347Di0) interfaceC0035Ai1, i, 10);
                }
            }

            public static final void s(PE pe, C7639sQ c7639sQ, int i) throws Throwable {
                boolean z;
                C2527Yh1 c2527Yh1;
                c7639sQ.d0(-2107073144);
                AbstractC3702dh3 abstractC3702dh3 = pe.r;
                boolean z2 = abstractC3702dh3 instanceof KE;
                C2527Yh1 c2527Yh2 = C2527Yh1.b;
                if (z2) {
                    c7639sQ.b0(-1229180565);
                    z = false;
                    c2527Yh1 = c2527Yh2;
                    Bb3.d(d.d(c2527Yh2, 1.0f), 0.0f, 0L, null, null, null, C8289uq0.b0, ZF2.m(593086959, c7639sQ, new C3410cd(abstractC3702dh3, 3)), c7639sQ, 14155782, 62);
                    c7639sQ.r(false);
                } else {
                    z = false;
                    c2527Yh1 = c2527Yh2;
                    if (abstractC3702dh3 instanceof IE) {
                        c7639sQ.b0(1068745027);
                        a((IE) abstractC3702dh3, c7639sQ, 8);
                        c7639sQ.r(false);
                    } else if (AbstractC2894ag3.b(abstractC3702dh3, JE.a)) {
                        c7639sQ.b0(-1228588372);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(-1228580498);
                        c7639sQ.r(false);
                    }
                }
                c7639sQ.b0(1068747329);
                List list = pe.q;
                if (list.isEmpty()) {
                    AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_chess_games_empty, c7639sQ), null, false, false, AbstractC0143Bj0.a0, null, c7639sQ, 24576, 46);
                    c7639sQ.r(z);
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C5188jG(pe, i, 0);
                        return;
                    }
                    return;
                }
                Object objI = AbstractC9355yo2.i(1068752258, c7639sQ, z);
                int i2 = 2;
                if (objI == C6300nQ.a) {
                    objI = DateFormat.getDateInstance(2);
                    c7639sQ.l0(objI);
                }
                DateFormat dateFormat = (DateFormat) objI;
                c7639sQ.r(z);
                Iterator it = new C6333nY0(list).iterator();
                while (true) {
                    ListIterator listIterator = (ListIterator) ((XU1) it).P;
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    C1159Ld0 c1159Ld0 = (C1159Ld0) listIterator.previous();
                    boolean zB = AbstractC2894ag3.b(c1159Ld0.e, "1-0");
                    String str = c1159Ld0.e;
                    int i3 = c1159Ld0.h;
                    boolean z3 = ((zB && i3 == 0) || (AbstractC2894ag3.b(str, "0-1") && i3 == 1)) ? true : z;
                    C2527Yh1 c2527Yh3 = c2527Yh1;
                    float f = 14;
                    float f2 = 10;
                    Bb3.e(new C8864x(c1159Ld0, 11), AbstractC4532go0.q, d.h(d.d(c2527Yh3, 1.0f), AbstractC0039Aj0.m1, 0.0f, i2), false, false, null, null, new C2175Ux1(f, f2, f, f2), ZF2.m(395326468, c7639sQ, new C5456kG(AbstractC2894ag3.b(str, "1/2-1/2"), z3, c1159Ld0, dateFormat, 0)), c7639sQ, 113246640, 120);
                    i2 = i2;
                    c2527Yh1 = c2527Yh3;
                }
                BO1 bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new C5188jG(pe, i, 1);
                }
            }

            public static final void t(PE pe, C7639sQ c7639sQ, int i) {
                int i2;
                int i3;
                int i4 = 2;
                c7639sQ.d0(-940231989);
                NE ne = pe.s;
                c7639sQ.b0(516608860);
                if (ne != null) {
                    e(pe, ne, c7639sQ, 72);
                    c7639sQ.r(false);
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C5188jG(pe, i, i4);
                        return;
                    }
                    return;
                }
                c7639sQ.r(false);
                Iterator it = MI.b.iterator();
                int size = 0;
                while (it.hasNext()) {
                    size += ((BI) it.next()).c.size();
                }
                C9471zF c9471zF = pe.p;
                Set<String> set = c9471zF.f;
                if ((set instanceof Collection) && set.isEmpty()) {
                    i2 = 0;
                } else {
                    int i5 = 0;
                    for (String str : set) {
                        List list = MI.a;
                        if (MI.j(str) != null && (i5 = i5 + 1) < 0) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                    i2 = i5;
                }
                int i6 = i2;
                AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_chess_learn_title, c7639sQ), null, false, true, AbstractC0143Bj0.l, null, c7639sQ, 27648, 38);
                AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_chess_learn_body, c7639sQ), null, false, false, AbstractC0143Bj0.a0, null, c7639sQ, 24576, 46);
                AbstractC7956tb3.k(size == 0 ? 0.0f : i6 / size, 0, 2, C0247Cj0.A, c7639sQ, null);
                float f = 0.0f;
                AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_chess_learn_progress, new Object[]{String.valueOf(i6), String.valueOf(size)}, c7639sQ), null, false, false, AbstractC0143Bj0.M, null, c7639sQ, 24576, 46);
                c7639sQ.b0(516629209);
                int i7 = 0;
                for (Object obj : MI.b) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    BI bi = (BI) obj;
                    List list2 = bi.c;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        i3 = 0;
                    } else {
                        Iterator it2 = list2.iterator();
                        i3 = 0;
                        while (it2.hasNext()) {
                            if (c9471zF.f.contains(((DI) it2.next()).a) && (i3 = i3 + 1) < 0) {
                                AbstractC6820pM.p();
                                throw null;
                            }
                        }
                    }
                    float f2 = 14;
                    float f3 = 10;
                    Bb3.e(new C8864x(bi, 12), AbstractC4532go0.q, d.h(d.d(C2527Yh1.b, 1.0f), AbstractC0039Aj0.m1, f, i4), false, false, null, null, new C2175Ux1(f2, f3, f2, f3), ZF2.m(-1425935036, c7639sQ, new C5992mG(i3 == bi.c.size(), bi, i7, i3)), c7639sQ, 113246640, 120);
                    f = f;
                    i7 = i8;
                    c9471zF = c9471zF;
                    i4 = 2;
                }
                c7639sQ.r(false);
                AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_chess_puzzles, c7639sQ), null, false, true, AbstractC0143Bj0.l, null, c7639sQ, 27648, 38);
                AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_chess_puzzles_body, c7639sQ), null, false, false, AbstractC0143Bj0.a0, null, c7639sQ, 24576, 46);
                j(pe, c7639sQ, 8);
                BO1 bo1V2 = c7639sQ.v();
                if (bo1V2 != null) {
                    bo1V2.d = new C5188jG(pe, i, 3);
                }
            }

            public static final void u(NM nm, PE pe, String str, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i) throws Throwable {
                int i2;
                int i3;
                C3710dj1 c3710dj1;
                EnumC8377v92 enumC8377v92;
                C9471zF c9471zF;
                List list;
                C5850lj0 c5850lj0;
                OJ1 oj1B;
                int i4;
                boolean z;
                boolean z2;
                C6536oI c6536oI;
                InterfaceC6123mk1 interfaceC6123mk1;
                InterfaceC6123mk1 interfaceC6123mk2;
                C5850lj0 c5850lj1;
                int i5;
                C6536oI c6536oI2;
                InterfaceC6123mk1 interfaceC6123mk3;
                InterfaceC6123mk1 interfaceC6123mk4;
                c7639sQ.d0(926543359);
                c7639sQ.b0(-1902231901);
                Object objQ = c7639sQ.Q();
                C6536oI c6536oI3 = C6300nQ.a;
                H53 h53 = H53.Y;
                if (objQ == c6536oI3) {
                    objQ = T03.h(Boolean.FALSE, h53);
                    c7639sQ.l0(objQ);
                }
                InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objQ;
                Object objI = AbstractC9355yo2.i(-1902229981, c7639sQ, false);
                if (objI == c6536oI3) {
                    objI = T03.h(Boolean.FALSE, h53);
                    c7639sQ.l0(objI);
                }
                InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI;
                c7639sQ.r(false);
                Object objQ2 = c7639sQ.Q();
                if (objQ2 == c6536oI3) {
                    objQ2 = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
                }
                WU wu = ((DQ) objQ2).O;
                boolean z3 = pe.b;
                C9471zF c9471zF2 = pe.p;
                ME me = pe.o;
                if (z3 || me != null) {
                    c7639sQ.b0(1160754014);
                    int i6 = pe.e;
                    int i7 = i6 ^ 1;
                    List list2 = pe.g;
                    f(list2, null, c7639sQ, 56);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    AbstractC4857i13.a(c7639sQ, nm.a(c2527Yh1, true));
                    ArrayList arrayListE = E(i7, list2);
                    int[] iArr = pe.c;
                    int iB = B(i7, iArr);
                    int i8 = pe.h;
                    int i9 = pe.d;
                    boolean z4 = pe.b;
                    h(str2, pe.f, arrayListE, iB, z4 && i9 == i7 && !AbstractC1258Mc0.b(i8), pe.l, null, c7639sQ, ((i >> 9) & 14) | 512, 64);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 22));
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i10 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i10))) {
                        AbstractC6494o8.n(i10, c7639sQ, i10, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    b bVar = b.a;
                    VI1 vi1 = (VI1) AbstractC6552oM.S(list2);
                    if (pe.j) {
                        int length = iArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                i11 = -1;
                                break;
                            } else if (iArr[i11] == ((i9 << 3) | 6)) {
                                break;
                            } else {
                                i11++;
                            }
                        }
                        i2 = i11;
                    } else {
                        i2 = -1;
                    }
                    if (i8 == 2) {
                        int length2 = iArr.length;
                        int i12 = 0;
                        while (true) {
                            if (i12 >= length2) {
                                i5 = -1;
                                break;
                            } else {
                                if (iArr[i12] == (6 | (i9 << 3))) {
                                    i5 = i12;
                                    break;
                                }
                                i12++;
                            }
                        }
                        i3 = i5;
                    } else {
                        i3 = -1;
                    }
                    int i13 = pe.m;
                    List listSingletonList = i13 != 0 ? Collections.singletonList(new C2665Zq(FG.e, i13 & 63, (i13 >> 6) & 63)) : Q50.O;
                    boolean z5 = i6 == 1;
                    int i14 = vi1 != null ? vi1.a : 0;
                    if (vi1 != null) {
                        long size = ((long) list2.size()) * ((long) 31);
                        int i15 = vi1.a;
                        c3710dj1 = new C3710dj1(size + ((long) i15), i15, vi1.d);
                    } else {
                        c3710dj1 = null;
                    }
                    GE.a(pe.c, z5, pe.k, i14, i2, null, c3710dj1, listSingletonList, null, i3, AbstractC5952m63.i(R.string.toolsui_chess_board_desc, c7639sQ), C9616zn.t0, null, c7639sQ, 16777736, 48, 4384);
                    Long lValueOf = me != null ? Long.valueOf(me.g) : null;
                    if (me != null) {
                        boolean z6 = me.b == me.c;
                        if (AbstractC1258Mc0.a(me.a)) {
                            enumC8377v92 = EnumC8377v92.j0;
                        } else {
                            enumC8377v92 = z6 ? EnumC8377v92.h0 : EnumC8377v92.i0;
                        }
                    } else {
                        enumC8377v92 = null;
                    }
                    AbstractC4738ha3.a(lValueOf, enumC8377v92, 650L, c7639sQ, 384);
                    androidx.compose.animation.a.c((me == null || z4) ? false : true, bVar.a(), AbstractC3545d70.a(Ea3.h(500, 650, null, 4), 2).a(AbstractC3545d70.c(Ea3.h(500, 650, null, 4), 0.9f, 4)), AbstractC3545d70.b(null, 3), null, ZF2.m(-536372675, c7639sQ, new C0858Ig((Object) me, (Object) interfaceC0035Ai1, interfaceC6123mk5, 5)), c7639sQ, 200064, 16);
                    c7639sQ.r(true);
                    float f = 8;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                    int i16 = c9471zF2.a;
                    ArrayList arrayListE2 = E(i6, list2);
                    int iB2 = B(i6, iArr);
                    boolean z7 = z4 && i9 == i6 && !AbstractC1258Mc0.b(i8);
                    c9471zF = c9471zF2;
                    h(str, i16, arrayListE2, iB2, z7, false, ZF2.m(1119120574, c7639sQ, new K(pe, 9)), c7639sQ, ((i >> 6) & 14) | 1769984, 0);
                    c7639sQ.b0(-1902130184);
                    LE le = pe.n;
                    if (le == null) {
                        list = list2;
                        z = false;
                    } else {
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                        list = list2;
                        List listL0 = AbstractC6552oM.l0(list, le.a);
                        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listL0, 10));
                        Iterator it = listL0.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((VI1) it.next()).c);
                        }
                        try {
                            c5850lj0 = new C5850lj0("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1");
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext() && c5850lj0.c((String) it2.next()) != null) {
                            }
                        } catch (Exception unused) {
                            c5850lj0 = null;
                        }
                        String strA = le.e;
                        if (c5850lj0 != null && (i4 = (oj1B = c5850lj0.b.b()).i(strA)) != 0) {
                            strA = C7191qj1.A(oj1B, i4, oj1B.g());
                        }
                        z = false;
                        c(le, strA, c7639sQ, 0);
                    }
                    c7639sQ.r(z);
                    c7639sQ.b0(-1902125892);
                    if (i13 != 0) {
                        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list, 10));
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((VI1) it3.next()).c);
                        }
                        try {
                            c5850lj1 = new C5850lj0("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1");
                            Iterator it4 = arrayList2.iterator();
                            while (it4.hasNext() && c5850lj1.c((String) it4.next()) != null) {
                            }
                        } catch (Exception unused2) {
                            c5850lj1 = null;
                        }
                        OJ1 oj1B2 = c5850lj1 == null ? null : c5850lj1.b.b();
                        String strA2 = oj1B2 != null ? C7191qj1.A(oj1B2, i13, oj1B2.g()) : AbstractC4346g63.e(i13);
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 6));
                        AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_chess_hint_line, new Object[]{strA2}, c7639sQ), null, false, false, null, new C8427vM(C0247Cj0.A), c7639sQ, 0, 30);
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    c7639sQ.r(z2);
                    AbstractC4857i13.a(c7639sQ, nm.a(c2527Yh1, true));
                    float f2 = (float) 10;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                    if (z4) {
                        c7639sQ.b0(1164070642);
                        AbstractC7956tb3.a(null, ZF2.m(2019237619, c7639sQ, new C0858Ig((Object) pe, (Object) interfaceC6123mk6, (Object) interfaceC6123mk5, 6)), c7639sQ, 48);
                        c7639sQ.r(z2);
                        interfaceC6123mk1 = interfaceC6123mk6;
                        interfaceC6123mk2 = interfaceC6123mk5;
                        c6536oI = c6536oI3;
                    } else {
                        c7639sQ.b0(1165024512);
                        String strI = AbstractC5952m63.i(R.string.toolsui_chess_new_game, c7639sQ);
                        c7639sQ.b0(-1902079085);
                        Object objQ3 = c7639sQ.Q();
                        if (objQ3 == c6536oI3) {
                            objQ3 = new MB(interfaceC6123mk5, 26);
                            c7639sQ.l0(objQ3);
                        }
                        c7639sQ.r(z2);
                        c6536oI = c6536oI3;
                        interfaceC6123mk1 = interfaceC6123mk6;
                        interfaceC6123mk2 = interfaceC6123mk5;
                        AbstractC7956tb3.q(strI, (InterfaceC0035Ai0) objQ3, null, AbstractC6726p03.e(), false, c7639sQ, 48, 20);
                        AbstractC7956tb3.r(PU1.d(c2527Yh1, f2, c7639sQ, R.string.toolsui_chess_analyse, c7639sQ), new D1(18, pe, interfaceC0035Ai1), null, AbstractC6726p03.p(), null, false, c7639sQ, 0, 52);
                        c7639sQ.r(z2);
                    }
                    c7639sQ.r(z2);
                } else {
                    Object objG = AbstractC6494o8.g(1160529016, -1902225357, c7639sQ);
                    if (objG == c6536oI3) {
                        objG = new MB(interfaceC6123mk5, 20);
                        c7639sQ.l0(objG);
                    }
                    c7639sQ.r(false);
                    n(pe, (InterfaceC0035Ai0) objG, interfaceC0035Ai0, c7639sQ, ((i >> 6) & 896) | 56);
                    c7639sQ.r(false);
                    interfaceC6123mk2 = interfaceC6123mk5;
                    c6536oI = c6536oI3;
                    interfaceC6123mk1 = interfaceC6123mk6;
                    c9471zF = c9471zF2;
                    z2 = false;
                }
                c7639sQ.b0(-1902069654);
                if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                    c7639sQ.b0(-1902068268);
                    Object objQ4 = c7639sQ.Q();
                    c6536oI2 = c6536oI;
                    if (objQ4 == c6536oI2) {
                        interfaceC6123mk4 = interfaceC6123mk2;
                        objQ4 = new MB(interfaceC6123mk4, 27);
                        c7639sQ.l0(objQ4);
                    } else {
                        interfaceC6123mk4 = interfaceC6123mk2;
                    }
                    c7639sQ.r(z2);
                    g(c9471zF, (InterfaceC0035Ai0) objQ4, new C8135uG(0, (C3639dU) wu, interfaceC6123mk4), c7639sQ, 56);
                } else {
                    c6536oI2 = c6536oI;
                }
                c7639sQ.r(z2);
                if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                    String strI2 = AbstractC5952m63.i(R.string.toolsui_chess_resign_confirm, c7639sQ);
                    c7639sQ.b0(-1902057830);
                    Object objQ5 = c7639sQ.Q();
                    if (objQ5 == c6536oI2) {
                        interfaceC6123mk3 = interfaceC6123mk1;
                        objQ5 = new MB(interfaceC6123mk3, 21);
                        c7639sQ.l0(objQ5);
                    } else {
                        interfaceC6123mk3 = interfaceC6123mk1;
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai2 = (InterfaceC0035Ai0) objQ5;
                    c7639sQ.r(z2);
                    String strI3 = AbstractC5952m63.i(R.string.toolsui_chess_cancel, c7639sQ);
                    String strI4 = AbstractC5952m63.i(R.string.toolsui_chess_resign_yes, c7639sQ);
                    c7639sQ.b0(-1902051295);
                    Object objQ6 = c7639sQ.Q();
                    if (objQ6 == c6536oI2) {
                        objQ6 = new MB(interfaceC6123mk3, 22);
                        c7639sQ.l0(objQ6);
                    }
                    c7639sQ.r(z2);
                    AbstractC9564zb3.b(strI2, interfaceC0035Ai2, strI3, null, strI4, (InterfaceC0035Ai0) objQ6, true, c7639sQ, 1769520, 8);
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C5665l3(nm, pe, str, str2, interfaceC0035Ai0, interfaceC0035Ai1, i);
                }
            }

            public static final void v(InterfaceC6123mk1 interfaceC6123mk1, boolean z) {
                interfaceC6123mk1.setValue(Boolean.valueOf(z));
            }

            public static final void w(SJ0 sj0, Object obj, int i, Object obj2, C7639sQ c7639sQ, int i2) {
                int i3;
                c7639sQ.d0(1439843069);
                if ((i2 & 6) == 0) {
                    i3 = (c7639sQ.g(sj0) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= c7639sQ.g(obj) ? 32 : 16;
                }
                if ((i2 & 384) == 0) {
                    i3 |= c7639sQ.e(i) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                }
                if ((i2 & 3072) == 0) {
                    i3 |= c7639sQ.g(obj2) ? 2048 : 1024;
                }
                if ((i3 & 1171) == 1170 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    ((HX1) obj).e(obj2, ZF2.m(980966366, c7639sQ, new C8602w1(i, sj0, obj2)), c7639sQ, 48);
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C2185Va(sj0, obj, i, obj2, i2);
                }
            }

            public static final void x(PE pe, C7639sQ c7639sQ, int i) {
                String strC;
                c7639sQ.d0(-2042455594);
                if (!pe.b) {
                    BO1 bo1V = c7639sQ.v();
                    if (bo1V != null) {
                        bo1V.d = new C5188jG(pe, i, 5);
                        return;
                    }
                    return;
                }
                boolean z = pe.l;
                boolean z2 = pe.j;
                if (z) {
                    c7639sQ.b0(1569064375);
                    c7639sQ.r(false);
                    strC = null;
                } else {
                    int i2 = pe.e;
                    int i3 = pe.d;
                    if (z2 && i3 == i2) {
                        strC = PU1.c(c7639sQ, -1889045774, R.string.toolsui_chess_check, c7639sQ, false);
                    } else {
                        strC = i3 == i2 ? PU1.c(c7639sQ, -1889043050, R.string.toolsui_chess_your_turn, c7639sQ, false) : PU1.c(c7639sQ, -1889040971, R.string.toolsui_chess_her_turn, c7639sQ, false);
                    }
                }
                if (strC == null) {
                    BO1 bo1V2 = c7639sQ.v();
                    if (bo1V2 != null) {
                        bo1V2.d = new C5188jG(pe, i, 7);
                        return;
                    }
                    return;
                }
                DA2.b(strC, null, z2 ? FG.d : C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0143Bj0.N, c7639sQ, 0, 1575936, 57338);
                BO1 bo1V3 = c7639sQ.v();
                if (bo1V3 != null) {
                    bo1V3.d = new C5188jG(pe, i, 6);
                }
            }

            public static final void y(int i, C7639sQ c7639sQ) {
                c7639sQ.d0(-130312994);
                if (i == 0 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C9184yA0 c9184yA0C = AbstractC9048xf3.c(AbstractC9048xf3.h(0, c7639sQ, "dots"), 0.0f, 3.0f, Ea3.d(Ea3.h(900, 0, null, 6), 0, 6), "phase", c7639sQ, 29112, 0);
                    C1309Mp c1309Mp = C8289uq0.Y;
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                    int i2 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ, i2, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    C9184yA0 c9184yA0 = c9184yA0C;
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_chess_thinking, c7639sQ), null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.M, c7639sQ, 0, 1572864, 65530);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 4));
                    c7639sQ.b0(1388211397);
                    int i3 = 0;
                    while (i3 < 3) {
                        C9184yA0 c9184yA1 = c9184yA0;
                        AbstractC1837Rr.a(a.b(AbstractC7183qh3.a(d.l(androidx.compose.foundation.layout.a.o(c2527Yh1, (float) 1.5d, 0.0f, 2), 5), RW1.a), C8427vM.b(((int) ((Number) c9184yA1.R.getValue()).floatValue()) == i3 ? 1.0f : 0.3f, C0247Cj0.q), AbstractC5416k63.a), c7639sQ, 0);
                        i3++;
                        c9184yA0 = c9184yA1;
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7524s(i, 14);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v2 */
            /* JADX WARN: Type inference failed for: r0v3 */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v6 */
            /* JADX WARN: Type inference failed for: r0v8, types: [int[]] */
            /* JADX WARN: Type inference failed for: r0v9 */
            public static final int[] z(Bitmap bitmap) {
                ?? nu1;
                try {
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, 48, 48, true);
                    int[] iArr = new int[2304];
                    bitmapCreateScaledBitmap.getPixels(iArr, 0, 48, 0, 0, 48, 48);
                    if (bitmapCreateScaledBitmap != bitmap) {
                        bitmapCreateScaledBitmap.recycle();
                    }
                    nu1 = new int[144];
                    int i = 0;
                    while (true) {
                        if (i >= 12) {
                            break;
                        }
                        int i2 = (i * 48) / 12;
                        int i3 = i + 1;
                        int i4 = (i3 * 48) / 12;
                        int i5 = 0;
                        for (int i6 = 12; i5 < i6; i6 = 12) {
                            int i7 = (i5 * 48) / i6;
                            int i8 = i5 + 1;
                            int i9 = (i8 * 48) / i6;
                            long j = 0;
                            int i10 = i2;
                            while (i10 < i4) {
                                int i11 = i10 * 48;
                                int i12 = i7;
                                while (i12 < i9) {
                                    int i13 = iArr[i11 + i12];
                                    int i14 = i3;
                                    int i15 = i8;
                                    j += (long) ((((i13 & 255) * 114) + ((((i13 >> 8) & 255) * 587) + (((i13 >> 16) & 255) * 299))) / 1000);
                                    i12++;
                                    i7 = i7;
                                    i3 = i14;
                                    i8 = i15;
                                }
                                i10++;
                                i3 = i3;
                            }
                            int i16 = i3;
                            int i17 = i8;
                            nu1[(i * 12) + i5] = (int) (j / ((long) ((i9 - i7) * (i4 - i2))));
                            i3 = i16;
                            i5 = i17;
                        }
                        i = i3;
                    }
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                int[] iArr2 = new int[0];
                boolean z = nu1 instanceof NU1;
                ?? r0 = nu1;
                if (z) {
                    r0 = iArr2;
                }
                return (int[]) r0;
            }
        }
