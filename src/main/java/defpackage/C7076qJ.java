package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: qJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7076qJ extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ long Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7076qJ(long j, C1774Rb0 c1774Rb0, C8637w8 c8637w8, C1774Rb0 c1774Rb1, C1404Nm2 c1404Nm2, boolean z) {
        super(3);
        this.Q = j;
        this.S = c1774Rb0;
        this.T = c8637w8;
        this.U = c1774Rb1;
        this.V = c1404Nm2;
        this.R = z;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        String upperCase;
        String str;
        C4643hD0 c4643hD0;
        MP mp;
        boolean z2;
        C1404Nm2 c1404Nm2;
        String strG;
        long j;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else if (this.R && AbstractC8011tn2.o((String) ((InterfaceC6123mk1) this.T).getValue())) {
                    String str2 = (String) this.S;
                    if (!AbstractC8011tn2.o(str2)) {
                        Sg3.a(AbstractC6726p03.w(), AbstractC5952m63.i(R.string.toolsui_code_start_build, c7639sQ), this.Q, new C4595h3((C5468kJ) this.V, str2, (InterfaceC6123mk1) this.U, 13), c7639sQ, 0);
                    }
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C1309Mp c1309Mp = C8289uq0.Y;
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ2, 48);
                    int i = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    boolean z3 = c7639sQ2.a instanceof InterfaceC5041ii;
                    if (!z3) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    MP mp2 = C4962iQ.f;
                    Ve3.g(c7639sQ2, mp2, c3118bX1B);
                    MP mp3 = C4962iQ.e;
                    Ve3.g(c7639sQ2, mp3, ab1N);
                    MP mp4 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ2, i, mp4);
                    }
                    MP mp5 = C4962iQ.d;
                    Ve3.g(c7639sQ2, mp5, interfaceC3170bi1C);
                    InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(c2527Yh1, 46), RW1.a);
                    long j2 = this.Q;
                    InterfaceC3170bi1 interfaceC3170bi1A2 = a.a(interfaceC3170bi1A, new EN0(AbstractC6820pM.i(new C8427vM(C8427vM.b(0.9f, j2)), new C8427vM(C8427vM.b(0.45f, j2))), null, 0L, 9187343241974906880L, 0), null, 6);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    int i2 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1A2);
                    if (!z3) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD1);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, mp2, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ2, mp3, ab1N2);
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ2, i2, mp4);
                    }
                    Ve3.g(c7639sQ2, mp5, interfaceC3170bi1C2);
                    C1404Nm2 c1404Nm3 = (C1404Nm2) this.V;
                    List listO = AbstractC0094Ax.o("\\s+", 0, AbstractC5868ln2.s0(c1404Nm3.b).toString());
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : listO) {
                        if (((String) obj4).length() > 0) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        str = "?";
                        z = false;
                    } else {
                        if (arrayList.size() == 1) {
                            z = false;
                            upperCase = AbstractC5868ln2.p0(2, (String) arrayList.get(0)).toUpperCase(Locale.ROOT);
                        } else {
                            z = false;
                            upperCase = AbstractC5868ln2.p0(1, (String) arrayList.get(0)).concat(AbstractC5868ln2.p0(1, (String) arrayList.get(1))).toUpperCase(Locale.ROOT);
                        }
                        str = upperCase;
                    }
                    DA2.b(str, null, C8427vM.d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ2, 384, 0, 65530);
                    c7639sQ2.r(true);
                    AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh1, 12));
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i3 = c7639sQ2.P;
                    AB1 ab1N3 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, layoutWeightElement);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD2 = C4962iQ.b;
                    if (!z3) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD2);
                    } else {
                        c7639sQ2.o0();
                    }
                    MP mp6 = C4962iQ.f;
                    Ve3.g(c7639sQ2, mp6, mmA);
                    MP mp7 = C4962iQ.e;
                    Ve3.g(c7639sQ2, mp7, ab1N3);
                    MP mp8 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ2, i3, mp8);
                    }
                    MP mp9 = C4962iQ.d;
                    Ve3.g(c7639sQ2, mp9, interfaceC3170bi1C3);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(c1404Nm3.b, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ2, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, 3));
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ2, 48);
                    int i4 = c7639sQ2.P;
                    AB1 ab1N4 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                    if (!z3) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c4643hD0 = c4643hD2;
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c4643hD0 = c4643hD2;
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, mp6, c3118bX1B2);
                    Ve3.g(c7639sQ2, mp7, ab1N4);
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i4))) {
                        mp = mp8;
                        AbstractC6494o8.n(i4, c7639sQ2, i4, mp);
                    } else {
                        mp = mp8;
                    }
                    Ve3.g(c7639sQ2, 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x02ee: INVOKE (r1v20 'c7639sQ2' sQ), (r39v0 ?? I:??[OBJECT, ARRAY]), (r6v17 'interfaceC3170bi1C4' bi1) STATIC call: Ve3.g(sQ, Fi0, java.lang.Object):void A[MD:(sQ, Fi0, java.lang.Object):void (m)] in method: qJ.i(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object, file: classes.dex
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r39v0 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 1350
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.C7076qJ.i(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7076qJ(boolean z, String str, long j, InterfaceC6123mk1 interfaceC6123mk1, C5468kJ c5468kJ, InterfaceC6123mk1 interfaceC6123mk2) {
                    super(3);
                    this.R = z;
                    this.S = str;
                    this.Q = j;
                    this.T = interfaceC6123mk1;
                    this.V = c5468kJ;
                    this.U = interfaceC6123mk2;
                }
            }
