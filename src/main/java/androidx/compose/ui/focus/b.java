package androidx.compose.ui.focus;

import android.view.KeyEvent;
import defpackage.A1;
import defpackage.AbstractC0094Ax;
import defpackage.AbstractC2894ag3;
import defpackage.AbstractC2902ai1;
import defpackage.AbstractC4776hi1;
import defpackage.AbstractC5260jY;
import defpackage.AbstractC6086mc3;
import defpackage.AbstractC7864tF0;
import defpackage.BY1;
import defpackage.Bg3;
import defpackage.C0023Af0;
import defpackage.C0335Df0;
import defpackage.C0751Hf0;
import defpackage.C2119Uj1;
import defpackage.C2568Yr2;
import defpackage.C2618Ze0;
import defpackage.C3395ca;
import defpackage.C3663da;
import defpackage.C3811e7;
import defpackage.C3930ea;
import defpackage.C4198fa;
import defpackage.C5268ja;
import defpackage.C5766lQ1;
import defpackage.C6288nN;
import defpackage.C6298nP1;
import defpackage.C6366nf0;
import defpackage.C7416rb;
import defpackage.C8241uf0;
import defpackage.C8266uk1;
import defpackage.C8711wQ;
import defpackage.C9581zf0;
import defpackage.Cf3;
import defpackage.EnumC8144uI0;
import defpackage.HI0;
import defpackage.I2;
import defpackage.InterfaceC0035Ai0;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC0555Fi0;
import defpackage.InterfaceC3170bi1;
import defpackage.InterfaceC4458gY;
import defpackage.InterfaceC9045xf0;
import defpackage.N83;
import defpackage.OF0;
import defpackage.S03;
import defpackage.W83;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC9045xf0 {
    public final InterfaceC0555Fi0 a;
    public final InterfaceC0139Bi0 b;
    public final InterfaceC0035Ai0 c;
    public final InterfaceC0035Ai0 d;
    public final InterfaceC0035Ai0 e;
    public final C8241uf0 g;
    public C2119Uj1 j;
    public final C0751Hf0 f = new C0751Hf0();
    public final C7416rb h = new C7416rb(4);
    public final InterfaceC3170bi1 i = new FocusPropertiesElement(new C0023Af0()).k(new AbstractC4776hi1() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return this.b.f.hashCode();
        }

        @Override // defpackage.AbstractC4776hi1
        public final AbstractC2902ai1 m() {
            return this.b.f;
        }

        @Override // defpackage.AbstractC4776hi1
        public final /* bridge */ /* synthetic */ void n(AbstractC2902ai1 abstractC2902ai1) {
        }
    });

    public b(C3663da c3663da, C3930ea c3930ea, C3663da c3663da2, C3395ca c3395ca, C3395ca c3395ca2, C4198fa c4198fa) {
        this.a = c3930ea;
        this.b = c3663da2;
        this.c = c3395ca;
        this.d = c3395ca2;
        this.e = c4198fa;
        this.g = new C8241uf0(c3663da, new C3395ca(0, this, b.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0, 4));
    }

    public final boolean a(int i, boolean z, boolean z2) {
        int iC;
        C7416rb c7416rb = this.h;
        C2618Ze0 c2618Ze0 = C2618Ze0.S;
        try {
            if (c7416rb.P) {
                C7416rb.d(c7416rb);
            }
            c7416rb.P = true;
            ((C8266uk1) c7416rb.R).c(c2618Ze0);
            C0751Hf0 c0751Hf0 = this.f;
            boolean zA = (z || !((iC = AbstractC0094Ax.C(N83.c(c0751Hf0, i))) == 1 || iC == 2 || iC == 3)) ? N83.a(c0751Hf0, z, true) : false;
            C7416rb.f(c7416rb);
            if (zA && z2) {
                this.c.a();
            }
            return zA;
        } catch (Throwable th) {
            C7416rb.f(c7416rb);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0383  */
    /* JADX WARN: Code duplicated, block: B:103:0x0388  */
    /* JADX WARN: Code duplicated, block: B:105:0x038c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0390  */
    /* JADX WARN: Code duplicated, block: B:110:0x0397 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0399  */
    /* JADX WARN: Code duplicated, block: B:113:0x039f  */
    /* JADX WARN: Code duplicated, block: B:115:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:117:0x03b1 A[ADDED_TO_REGION, LOOP:14: B:117:0x03b1->B:147:0x0406, LOOP_START, PHI: r6
  0x03b1: PHI (r6v31 ai1) = (r6v25 ai1), (r6v32 ai1) binds: [B:116:0x03af, B:147:0x0406] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:120:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:122:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:125:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:127:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:150:0x040f  */
    /* JADX WARN: Code duplicated, block: B:157:0x041f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0425  */
    /* JADX WARN: Code duplicated, block: B:160:0x042f  */
    /* JADX WARN: Code duplicated, block: B:162:0x0435  */
    /* JADX WARN: Code duplicated, block: B:164:0x043d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0449 A[ADDED_TO_REGION, LOOP:18: B:166:0x0449->B:196:0x049e, LOOP_START, PHI: r2
  0x0449: PHI (r2v29 ai1) = (r2v23 ai1), (r2v30 ai1) binds: [B:165:0x0447, B:196:0x049e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:167:0x044b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0451  */
    /* JADX WARN: Code duplicated, block: B:171:0x0455  */
    /* JADX WARN: Code duplicated, block: B:174:0x045b  */
    /* JADX WARN: Code duplicated, block: B:176:0x0461  */
    /* JADX WARN: Code duplicated, block: B:199:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:206:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:207:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:209:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:211:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:213:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:215:0x04da A[ADDED_TO_REGION, LOOP:4: B:215:0x04da->B:247:0x0538, LOOP_START, PHI: r0 r5
  0x04da: PHI (r0v65 ai1) = (r0v19 ai1), (r0v66 ai1) binds: [B:214:0x04d8, B:247:0x0538] A[DONT_GENERATE, DONT_INLINE]
  0x04da: PHI (r5v9 java.util.ArrayList) = (r5v7 java.util.ArrayList), (r5v10 java.util.ArrayList) binds: [B:214:0x04d8, B:247:0x0538] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:216:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:218:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:220:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:223:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:225:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:264:0x056d  */
    /* JADX WARN: Code duplicated, block: B:267:0x0574  */
    /* JADX WARN: Code duplicated, block: B:273:0x0582  */
    /* JADX WARN: Code duplicated, block: B:296:0x05cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:298:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:300:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:305:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:328:0x0624  */
    /* JADX WARN: Code duplicated, block: B:330:0x062b  */
    /* JADX WARN: Code duplicated, block: B:334:0x0639 A[LOOP:12: B:329:0x0629->B:334:0x0639, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:335:0x063d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:336:0x063f  */
    /* JADX WARN: Code duplicated, block: B:339:0x064a  */
    /* JADX WARN: Code duplicated, block: B:347:0x038d A[EDGE_INSN: B:347:0x038d->B:106:0x038d BREAK  A[LOOP:2: B:97:0x037b->B:104:0x0389], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x0538 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x04ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x0580 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x0578 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:389:0x05e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x05d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:0x0637 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:403:0x0418 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x041a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x041b A[EDGE_INSN: B:406:0x041b->B:155:0x041b BREAK  A[LOOP:13: B:114:0x03a3->B:408:0x03a3, LOOP_LABEL: LOOP:13: B:114:0x03a3->B:408:0x03a3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x0406 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x0401 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x04b0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x04b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:0x04b3 A[EDGE_INSN: B:428:0x04b3->B:204:0x04b3 BREAK  A[LOOP:17: B:163:0x043b->B:430:0x043b, LOOP_LABEL: LOOP:17: B:163:0x043b->B:430:0x043b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:0x049e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:437:0x0499 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:463:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x036c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0372  */
    /* JADX WARN: Code duplicated, block: B:96:0x0378  */
    /* JADX WARN: Code duplicated, block: B:98:0x037d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v107 */
    /* JADX WARN: Type inference failed for: r0v20, types: [ai1] */
    /* JADX WARN: Type inference failed for: r0v21, types: [ai1] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46, types: [ai1] */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41, types: [ai1] */
    /* JADX WARN: Type inference failed for: r2v42, types: [ai1] */
    /* JADX WARN: Type inference failed for: r2v48, types: [ai1] */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56, types: [uk1] */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59, types: [uk1] */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [ai1] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [ai1] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [uk1] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34, types: [ai1] */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36, types: [ai1] */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45, types: [uk1] */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39, types: [uk1] */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v92 */
    /* JADX WARN: Type inference failed for: r8v93 */
    /* JADX WARN: Type inference failed for: r8v94 */
    /* JADX WARN: Type inference failed for: r8v95 */
    /* JADX WARN: Type inference failed for: r8v96 */
    /* JADX WARN: Type inference failed for: r8v97 */
    /* JADX WARN: Type inference failed for: r8v98 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [uk1] */
    /* JADX WARN: Type inference failed for: r9v58 */
    /* JADX WARN: Type inference failed for: r9v59 */
    /* JADX WARN: Type inference failed for: r9v60 */
    public final boolean b(KeyEvent keyEvent, InterfaceC0035Ai0 interfaceC0035Ai0) {
        b bVar;
        int iNumberOfTrailingZeros;
        C0751Hf0 c0751Hf0;
        C0751Hf0 c0751Hf0H;
        AbstractC2902ai1 abstractC2902ai1;
        AbstractC2902ai1 abstractC2902ai2;
        HI0 hi0H;
        ?? B;
        InterfaceC4458gY interfaceC4458gY;
        AbstractC2902ai1 abstractC2902ai3;
        C8711wQ c8711wQ;
        ?? r7;
        AbstractC2902ai1 abstractC2902ai4;
        HI0 hi0H2;
        ?? B2;
        InterfaceC4458gY interfaceC4458gY2;
        C8711wQ c8711wQ2;
        ?? r8;
        AbstractC2902ai1 abstractC2902ai5;
        AbstractC2902ai1 abstractC2902ai6;
        HI0 hi0H3;
        ArrayList arrayList;
        KeyEvent keyEvent2;
        ?? B3;
        ?? c8266uk1;
        boolean z;
        ?? B4;
        ?? r9;
        int size;
        int i;
        int size2;
        C8711wQ c8711wQ3;
        AbstractC2902ai1 abstractC2902ai1B;
        C8266uk1 c8266uk2;
        AbstractC2902ai1 abstractC2902ai7;
        AbstractC2902ai1 abstractC2902ai8;
        int i2;
        long j;
        long j2;
        int iB;
        if (!(!this.g.a())) {
            throw new IllegalStateException("Dispatching key event while focus system is invalidated.".toString());
        }
        long jG = AbstractC7864tF0.g(keyEvent);
        int iH = AbstractC7864tF0.h(keyEvent);
        int i3 = 3;
        if (!Bg3.b(iH, 2)) {
            if (Bg3.b(iH, 1)) {
                bVar = this;
                C2119Uj1 c2119Uj1 = bVar.j;
                if (c2119Uj1 == null || !c2119Uj1.a(jG)) {
                    return false;
                }
                C2119Uj1 c2119Uj2 = bVar.j;
                if (c2119Uj2 != null) {
                    int iHashCode = Long.hashCode(jG) * (-862048943);
                    int i4 = iHashCode ^ (iHashCode << 16);
                    int i5 = i4 & 127;
                    int i6 = c2119Uj2.c;
                    int i7 = (i4 >>> 7) & i6;
                    int i8 = 0;
                    loop23: while (true) {
                        long[] jArr = c2119Uj2.a;
                        int i9 = i7 >> 3;
                        int i10 = (i7 & 7) << 3;
                        long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
                        long j4 = (((long) i5) * 72340172838076673L) ^ j3;
                        for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                            iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i7) & i6;
                            if (c2119Uj2.b[iNumberOfTrailingZeros] == jG) {
                                break loop23;
                            }
                        }
                        if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                            iNumberOfTrailingZeros = -1;
                            break;
                        }
                        i8 += 8;
                        i7 = (i7 + i8) & i6;
                    }
                    if (iNumberOfTrailingZeros >= 0) {
                        c2119Uj2.d--;
                        long[] jArr2 = c2119Uj2.a;
                        int i11 = c2119Uj2.c;
                        int i12 = iNumberOfTrailingZeros >> 3;
                        int i13 = (iNumberOfTrailingZeros & 7) << 3;
                        long j6 = (jArr2[i12] & (~(255 << i13))) | (254 << i13);
                        jArr2[i12] = j6;
                        jArr2[(((iNumberOfTrailingZeros - 7) & i11) + (i11 & 7)) >> 3] = j6;
                    }
                }
            }
            c0751Hf0 = bVar.f;
            c0751Hf0H = W83.h(c0751Hf0);
            if (c0751Hf0H != null) {
                abstractC2902ai7 = c0751Hf0H.O;
                if (abstractC2902ai7.a0) {
                    Cf3.d("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((abstractC2902ai7.R & 9216) != 0) {
                    abstractC2902ai3 = null;
                    for (abstractC2902ai8 = abstractC2902ai7.T; abstractC2902ai8 != null; abstractC2902ai8 = abstractC2902ai8.T) {
                        i2 = abstractC2902ai8.Q;
                        if ((i2 & 9216) == 0) {
                            if ((i2 & 1024) != 0) {
                                break;
                            }
                            abstractC2902ai3 = abstractC2902ai8;
                        }
                    }
                } else {
                    abstractC2902ai3 = null;
                }
                if (abstractC2902ai3 == null) {
                    if (c0751Hf0H != null) {
                        abstractC2902ai4 = c0751Hf0H.O;
                        if (abstractC2902ai4.a0) {
                            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                        }
                        hi0H2 = S03.h(c0751Hf0H);
                        loop13: while (true) {
                            if (hi0H2 != null) {
                                B2 = 0;
                                break;
                            }
                            if ((((AbstractC2902ai1) hi0H2.k0.f).R & 8192) != 0) {
                                while (abstractC2902ai4 != null) {
                                    if ((abstractC2902ai4.Q & 8192) != 0) {
                                        r8 = 0;
                                        B2 = abstractC2902ai4;
                                        while (B2 != 0) {
                                            if (B2 instanceof OF0) {
                                                break loop13;
                                            }
                                            if ((B2.Q & 8192) == 0 && (B2 instanceof AbstractC5260jY)) {
                                                AbstractC2902ai1 abstractC2902ai9 = ((AbstractC5260jY) B2).c0;
                                                ?? c8266uk3 = r8;
                                                ?? r10 = B2;
                                                int i14 = 0;
                                                while (abstractC2902ai9 != null) {
                                                    if ((abstractC2902ai9.Q & 8192) != 0) {
                                                        i14++;
                                                        c8266uk3 = c8266uk3;
                                                        if (i14 == 1) {
                                                            r10 = abstractC2902ai9;
                                                        } else {
                                                            if (c8266uk3 == 0) {
                                                                c8266uk3 = new C8266uk1(new AbstractC2902ai1[16]);
                                                            }
                                                            if (r10 != 0) {
                                                                c8266uk3.c(r10);
                                                                r10 = 0;
                                                            }
                                                            c8266uk3.c(abstractC2902ai9);
                                                        }
                                                    }
                                                    abstractC2902ai9 = abstractC2902ai9.T;
                                                    r10 = r10;
                                                    c8266uk3 = c8266uk3;
                                                }
                                                if (i14 == 1) {
                                                    B2 = r10;
                                                    r8 = c8266uk3;
                                                } else {
                                                    r8 = c8266uk3;
                                                }
                                            }
                                            B2 = S03.b(r8);
                                        }
                                    }
                                    abstractC2902ai4 = abstractC2902ai4.S;
                                }
                            }
                            hi0H2 = hi0H2.s();
                            abstractC2902ai4 = (hi0H2 != null || (c8711wQ2 = hi0H2.k0) == null) ? null : (C2568Yr2) c8711wQ2.e;
                        }
                        interfaceC4458gY2 = (OF0) B2;
                        if (interfaceC4458gY2 != null) {
                            abstractC2902ai3 = ((AbstractC2902ai1) interfaceC4458gY2).O;
                        } else {
                            abstractC2902ai1 = c0751Hf0.O;
                            if (abstractC2902ai1.a0) {
                                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                            }
                            abstractC2902ai2 = abstractC2902ai1.S;
                            hi0H = S03.h(c0751Hf0);
                            loop17: while (true) {
                                if (hi0H != null) {
                                    B = 0;
                                    break;
                                }
                                if ((((AbstractC2902ai1) hi0H.k0.f).R & 8192) != 0) {
                                    while (abstractC2902ai2 != null) {
                                        if ((abstractC2902ai2.Q & 8192) != 0) {
                                            B = abstractC2902ai2;
                                            r7 = 0;
                                            while (B != 0) {
                                                if (B instanceof OF0) {
                                                    break loop17;
                                                }
                                                if ((B.Q & 8192) == 0 && (B instanceof AbstractC5260jY)) {
                                                    AbstractC2902ai1 abstractC2902ai10 = ((AbstractC5260jY) B).c0;
                                                    ?? c8266uk4 = r7;
                                                    ?? r11 = B;
                                                    int i15 = 0;
                                                    while (abstractC2902ai10 != null) {
                                                        if ((abstractC2902ai10.Q & 8192) != 0) {
                                                            i15++;
                                                            c8266uk4 = c8266uk4;
                                                            if (i15 == 1) {
                                                                r11 = abstractC2902ai10;
                                                            } else {
                                                                if (c8266uk4 == 0) {
                                                                    c8266uk4 = new C8266uk1(new AbstractC2902ai1[16]);
                                                                }
                                                                if (r11 != 0) {
                                                                    c8266uk4.c(r11);
                                                                    r11 = 0;
                                                                }
                                                                c8266uk4.c(abstractC2902ai10);
                                                            }
                                                        }
                                                        abstractC2902ai10 = abstractC2902ai10.T;
                                                        r11 = r11;
                                                        c8266uk4 = c8266uk4;
                                                    }
                                                    if (i15 == 1) {
                                                        B = r11;
                                                        r7 = c8266uk4;
                                                    } else {
                                                        r7 = c8266uk4;
                                                    }
                                                }
                                                B = S03.b(r7);
                                            }
                                        }
                                        abstractC2902ai2 = abstractC2902ai2.S;
                                    }
                                }
                                hi0H = hi0H.s();
                                abstractC2902ai2 = (hi0H != null || (c8711wQ = hi0H.k0) == null) ? null : (C2568Yr2) c8711wQ.e;
                            }
                            interfaceC4458gY = (OF0) B;
                            if (interfaceC4458gY != null) {
                                abstractC2902ai3 = ((AbstractC2902ai1) interfaceC4458gY).O;
                            } else {
                                abstractC2902ai3 = null;
                            }
                        }
                    } else {
                        abstractC2902ai1 = c0751Hf0.O;
                        if (abstractC2902ai1.a0) {
                            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                        }
                        abstractC2902ai2 = abstractC2902ai1.S;
                        hi0H = S03.h(c0751Hf0);
                        loop17: while (true) {
                            if (hi0H != null) {
                                B = 0;
                                break;
                            }
                            if ((((AbstractC2902ai1) hi0H.k0.f).R & 8192) != 0) {
                                while (abstractC2902ai2 != null) {
                                    if ((abstractC2902ai2.Q & 8192) != 0) {
                                        B = abstractC2902ai2;
                                        r7 = 0;
                                        while (B != 0) {
                                            if (B instanceof OF0) {
                                                break loop17;
                                                break loop17;
                                            }
                                            if ((B.Q & 8192) == 0) {
                                            }
                                            B = S03.b(r7);
                                        }
                                    }
                                    abstractC2902ai2 = abstractC2902ai2.S;
                                }
                            }
                            hi0H = hi0H.s();
                            if (hi0H != null) {
                            }
                        }
                        interfaceC4458gY = (OF0) B;
                        if (interfaceC4458gY != null) {
                            abstractC2902ai3 = ((AbstractC2902ai1) interfaceC4458gY).O;
                        } else {
                            abstractC2902ai3 = null;
                        }
                    }
                }
            } else if (c0751Hf0H != null) {
                abstractC2902ai4 = c0751Hf0H.O;
                if (abstractC2902ai4.a0) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                hi0H2 = S03.h(c0751Hf0H);
                loop13: while (true) {
                    if (hi0H2 != null) {
                        B2 = 0;
                        break;
                    }
                    if ((((AbstractC2902ai1) hi0H2.k0.f).R & 8192) != 0) {
                        while (abstractC2902ai4 != null) {
                            if ((abstractC2902ai4.Q & 8192) != 0) {
                                r8 = 0;
                                B2 = abstractC2902ai4;
                                while (B2 != 0) {
                                    if (B2 instanceof OF0) {
                                        break loop13;
                                        break loop13;
                                    }
                                    if ((B2.Q & 8192) == 0) {
                                    }
                                    B2 = S03.b(r8);
                                }
                            }
                            abstractC2902ai4 = abstractC2902ai4.S;
                        }
                    }
                    hi0H2 = hi0H2.s();
                    if (hi0H2 != null) {
                    }
                }
                interfaceC4458gY2 = (OF0) B2;
                if (interfaceC4458gY2 != null) {
                    abstractC2902ai3 = ((AbstractC2902ai1) interfaceC4458gY2).O;
                } else {
                    abstractC2902ai1 = c0751Hf0.O;
                    if (abstractC2902ai1.a0) {
                        throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                    }
                    abstractC2902ai2 = abstractC2902ai1.S;
                    hi0H = S03.h(c0751Hf0);
                    loop17: while (true) {
                        if (hi0H != null) {
                            B = 0;
                            break;
                        }
                        if ((((AbstractC2902ai1) hi0H.k0.f).R & 8192) != 0) {
                            while (abstractC2902ai2 != null) {
                                if ((abstractC2902ai2.Q & 8192) != 0) {
                                    B = abstractC2902ai2;
                                    r7 = 0;
                                    while (B != 0) {
                                        if (B instanceof OF0) {
                                            break loop17;
                                            break loop17;
                                        }
                                        if ((B.Q & 8192) == 0) {
                                        }
                                        B = S03.b(r7);
                                    }
                                }
                                abstractC2902ai2 = abstractC2902ai2.S;
                            }
                        }
                        hi0H = hi0H.s();
                        if (hi0H != null) {
                        }
                    }
                    interfaceC4458gY = (OF0) B;
                    if (interfaceC4458gY != null) {
                        abstractC2902ai3 = ((AbstractC2902ai1) interfaceC4458gY).O;
                    } else {
                        abstractC2902ai3 = null;
                    }
                }
            } else {
                abstractC2902ai1 = c0751Hf0.O;
                if (abstractC2902ai1.a0) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                abstractC2902ai2 = abstractC2902ai1.S;
                hi0H = S03.h(c0751Hf0);
                loop17: while (true) {
                    if (hi0H != null) {
                        B = 0;
                        break;
                    }
                    if ((((AbstractC2902ai1) hi0H.k0.f).R & 8192) != 0) {
                        while (abstractC2902ai2 != null) {
                            if ((abstractC2902ai2.Q & 8192) != 0) {
                                B = abstractC2902ai2;
                                r7 = 0;
                                while (B != 0) {
                                    if (B instanceof OF0) {
                                        break loop17;
                                        break loop17;
                                    }
                                    if ((B.Q & 8192) == 0) {
                                    }
                                    B = S03.b(r7);
                                }
                            }
                            abstractC2902ai2 = abstractC2902ai2.S;
                        }
                    }
                    hi0H = hi0H.s();
                    if (hi0H != null) {
                    }
                }
                interfaceC4458gY = (OF0) B;
                if (interfaceC4458gY != null) {
                    abstractC2902ai3 = ((AbstractC2902ai1) interfaceC4458gY).O;
                } else {
                    abstractC2902ai3 = null;
                }
            }
            if (abstractC2902ai3 != null) {
                return false;
            }
            abstractC2902ai5 = abstractC2902ai3.O;
            if (abstractC2902ai5.a0) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            abstractC2902ai6 = abstractC2902ai5.S;
            hi0H3 = S03.h(abstractC2902ai3);
            arrayList = null;
            while (hi0H3 != null) {
                if ((((AbstractC2902ai1) hi0H3.k0.f).R & 8192) != 0) {
                    while (abstractC2902ai6 != null) {
                        if ((abstractC2902ai6.Q & 8192) != 0) {
                            abstractC2902ai1B = abstractC2902ai6;
                            c8266uk2 = null;
                            while (abstractC2902ai1B != null) {
                                if (abstractC2902ai1B instanceof OF0) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(abstractC2902ai1B);
                                } else if ((abstractC2902ai1B.Q & 8192) == 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                    C8266uk1 c8266uk5 = c8266uk2;
                                    AbstractC2902ai1 abstractC2902ai11 = abstractC2902ai1B;
                                    int i16 = 0;
                                    for (AbstractC2902ai1 abstractC2902ai12 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai12 != null; abstractC2902ai12 = abstractC2902ai12.T) {
                                        if ((abstractC2902ai12.Q & 8192) != 0) {
                                            i16++;
                                            if (i16 == 1) {
                                                abstractC2902ai11 = abstractC2902ai12;
                                            } else {
                                                if (c8266uk5 == null) {
                                                    c8266uk5 = new C8266uk1(new AbstractC2902ai1[16]);
                                                }
                                                if (abstractC2902ai11 != null) {
                                                    c8266uk5.c(abstractC2902ai11);
                                                    abstractC2902ai11 = null;
                                                }
                                                c8266uk5.c(abstractC2902ai12);
                                            }
                                        }
                                    }
                                    if (i16 == 1) {
                                        abstractC2902ai1B = abstractC2902ai11;
                                        c8266uk2 = c8266uk5;
                                    } else {
                                        c8266uk2 = c8266uk5;
                                    }
                                }
                                abstractC2902ai1B = S03.b(c8266uk2);
                            }
                        }
                        abstractC2902ai6 = abstractC2902ai6.S;
                    }
                }
                hi0H3 = hi0H3.s();
                abstractC2902ai6 = (hi0H3 != null || (c8711wQ3 = hi0H3.k0) == null) ? null : (C2568Yr2) c8711wQ3.e;
            }
            if (arrayList != null || (size2 = arrayList.size() - 1) < 0) {
                keyEvent2 = keyEvent;
            } else {
                while (true) {
                    int i17 = size2 - 1;
                    keyEvent2 = keyEvent;
                    if (((OF0) arrayList.get(size2)).o(keyEvent2)) {
                        return true;
                    }
                    if (i17 < 0) {
                        break;
                    }
                    size2 = i17;
                }
            }
            B3 = abstractC2902ai3.O;
            c8266uk1 = 0;
            while (B3 != 0) {
                if (B3 instanceof OF0) {
                    if (((OF0) B3).o(keyEvent2)) {
                        return true;
                    }
                } else if ((B3.Q & 8192) == 0 && (B3 instanceof AbstractC5260jY)) {
                    AbstractC2902ai1 abstractC2902ai13 = ((AbstractC5260jY) B3).c0;
                    int i18 = 0;
                    B3 = B3;
                    c8266uk1 = c8266uk1;
                    while (abstractC2902ai13 != null) {
                        if ((abstractC2902ai13.Q & 8192) != 0) {
                            i18++;
                            c8266uk1 = c8266uk1;
                            if (i18 == 1) {
                                B3 = abstractC2902ai13;
                            } else {
                                if (c8266uk1 == 0) {
                                    c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                }
                                if (B3 != 0) {
                                    c8266uk1.c(B3);
                                    B3 = 0;
                                }
                                c8266uk1.c(abstractC2902ai13);
                            }
                        }
                        abstractC2902ai13 = abstractC2902ai13.T;
                        B3 = B3;
                        c8266uk1 = c8266uk1;
                    }
                    if (i18 == 1) {
                    }
                }
                B3 = S03.b(c8266uk1);
            }
            if (((Boolean) interfaceC0035Ai0.a()).booleanValue()) {
                return true;
            }
            z = true;
            B4 = abstractC2902ai3.O;
            r9 = 0;
            while (B4 != 0) {
                if (B4 instanceof OF0) {
                    if (((OF0) B4).Y(keyEvent2)) {
                        return z;
                    }
                } else if ((B4.Q & 8192) == 0 && (B4 instanceof AbstractC5260jY)) {
                    AbstractC2902ai1 abstractC2902ai14 = ((AbstractC5260jY) B4).c0;
                    ?? c8266uk6 = r9;
                    int i19 = 0;
                    B4 = B4;
                    while (abstractC2902ai14 != null) {
                        if ((abstractC2902ai14.Q & 8192) != 0) {
                            i19++;
                            c8266uk6 = c8266uk6;
                            if (i19 == 1) {
                                B4 = abstractC2902ai14;
                            } else {
                                if (c8266uk6 == 0) {
                                    c8266uk6 = new C8266uk1(new AbstractC2902ai1[16]);
                                }
                                if (B4 != 0) {
                                    c8266uk6.c(B4);
                                    B4 = 0;
                                }
                                c8266uk6.c(abstractC2902ai14);
                            }
                        }
                        abstractC2902ai14 = abstractC2902ai14.T;
                        B4 = B4;
                        c8266uk6 = c8266uk6;
                    }
                    z = true;
                    if (i19 == 1) {
                        r9 = c8266uk6;
                    } else {
                        r9 = c8266uk6;
                    }
                }
                B4 = S03.b(r9);
                z = true;
            }
            if (arrayList != null) {
                return false;
            }
            size = arrayList.size();
            for (i = 0; i < size; i++) {
                if (((OF0) arrayList.get(i)).Y(keyEvent2)) {
                    return true;
                }
            }
            return false;
        }
        C2119Uj1 c2119Uj3 = this.j;
        if (c2119Uj3 == null) {
            c2119Uj3 = new C2119Uj1(3);
            this.j = c2119Uj3;
        }
        C2119Uj1 c2119Uj4 = c2119Uj3;
        int iHashCode2 = Long.hashCode(jG) * (-862048943);
        int i20 = iHashCode2 ^ (iHashCode2 << 16);
        int i21 = i20 >>> 7;
        int i22 = i20 & 127;
        int i23 = c2119Uj4.c;
        int i24 = i21 & i23;
        int i25 = 0;
        loop0: while (true) {
            long[] jArr3 = c2119Uj4.a;
            int i26 = i24 >> 3;
            int i27 = (i24 & 7) << 3;
            long j7 = (jArr3[i26] >>> i27) | ((jArr3[i26 + 1] << (64 - i27)) & ((-i27) >> 63));
            long j8 = i22;
            j = jG;
            long j9 = j7 ^ (j8 * 72340172838076673L);
            for (long j10 = (j9 - 72340172838076673L) & (~j9) & (-9187201950435737472L); j10 != 0; j10 &= j10 - 1) {
                iB = (i24 + (Long.numberOfTrailingZeros(j10) >> i3)) & i23;
                if (c2119Uj4.b[iB] == j) {
                    break loop0;
                }
            }
            if ((((~j7) << 6) & j7 & (-9187201950435737472L)) != 0) {
                int iB2 = c2119Uj4.b(i21);
                long j11 = 128;
                if (c2119Uj4.e != 0 || ((c2119Uj4.a[iB2 >> 3] >> ((iB2 & 7) << i3)) & 255) == 254) {
                    j2 = j8;
                    iB = iB2;
                } else {
                    int i28 = c2119Uj4.c;
                    if (i28 <= 8 || Long.compareUnsigned(((long) c2119Uj4.d) * 32, ((long) i28) * 25) > 0) {
                        j2 = j8;
                        int iE = BY1.e(c2119Uj4.c);
                        long[] jArr4 = c2119Uj4.a;
                        long[] jArr5 = c2119Uj4.b;
                        int i29 = c2119Uj4.c;
                        c2119Uj4.c(iE);
                        long[] jArr6 = c2119Uj4.a;
                        long[] jArr7 = c2119Uj4.b;
                        int i30 = c2119Uj4.c;
                        int i31 = 0;
                        while (i31 < i29) {
                            if (((jArr4[i31 >> 3] >> ((i31 & 7) << 3)) & 255) < 128) {
                                long j12 = jArr5[i31];
                                int iHashCode3 = Long.hashCode(j12) * (-862048943);
                                int i32 = iHashCode3 ^ (iHashCode3 << 16);
                                int iB3 = c2119Uj4.b(i32 >>> 7);
                                long j13 = i32 & 127;
                                int i33 = iB3 >> 3;
                                int i34 = (iB3 & 7) << 3;
                                long j14 = (jArr6[i33] & (~(255 << i34))) | (j13 << i34);
                                jArr6[i33] = j14;
                                jArr6[(((iB3 - 7) & i30) + (i30 & 7)) >> 3] = j14;
                                jArr7[iB3] = j12;
                            }
                            i31++;
                            jArr4 = jArr4;
                            jArr5 = jArr5;
                        }
                    } else {
                        long[] jArr8 = c2119Uj4.a;
                        int i35 = c2119Uj4.c;
                        long[] jArr9 = c2119Uj4.b;
                        BY1.a(jArr8, i35);
                        int i36 = 0;
                        int iB4 = -1;
                        while (i36 != i35) {
                            int i37 = i36 >> 3;
                            int i38 = (i36 & 7) << 3;
                            long j15 = (jArr8[i37] >> i38) & 255;
                            if (j15 == j11) {
                                iB4 = i36;
                                i36++;
                            } else if (j15 != 254) {
                                i36++;
                            } else {
                                int iHashCode4 = Long.hashCode(jArr9[i36]) * (-862048943);
                                int i39 = iHashCode4 ^ (iHashCode4 << 16);
                                int i40 = i39 >>> 7;
                                int iB5 = c2119Uj4.b(i40);
                                int i41 = i40 & i35;
                                if (((iB5 - i41) & i35) / 8 == ((i36 - i41) & i35) / 8) {
                                    jArr8[i37] = (((long) (i39 & 127)) << i38) | (jArr8[i37] & (~(255 << i38)));
                                    jArr8[jArr8.length - 1] = (jArr8[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i36++;
                                    jArr9 = jArr9;
                                } else {
                                    long[] jArr10 = jArr9;
                                    int i42 = iB5 >> 3;
                                    long j16 = jArr8[i42];
                                    int i43 = (iB5 & 7) << 3;
                                    if (((j16 >> i43) & 255) == 128) {
                                        jArr8[i42] = ((~(255 << i43)) & j16) | (((long) (i39 & 127)) << i43);
                                        jArr8[i37] = (jArr8[i37] & (~(255 << i38))) | (128 << i38);
                                        jArr10[iB5] = jArr10[i36];
                                        jArr10[i36] = 0;
                                        iB4 = i36;
                                    } else {
                                        jArr8[i42] = (((long) (i39 & 127)) << i43) | (j16 & (~(255 << i43)));
                                        if (iB4 == -1) {
                                            iB4 = BY1.b(jArr8, i36 + 1, i35);
                                        }
                                        jArr10[iB4] = jArr10[iB5];
                                        jArr10[iB5] = jArr10[i36];
                                        jArr10[i36] = jArr10[iB4];
                                        i36--;
                                    }
                                    jArr8[jArr8.length - 1] = (jArr8[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i36++;
                                    jArr9 = jArr10;
                                    j8 = j8;
                                }
                                j11 = 128;
                            }
                        }
                        j2 = j8;
                        c2119Uj4.e = BY1.c(c2119Uj4.c) - c2119Uj4.d;
                    }
                    iB = c2119Uj4.b(i21);
                }
                c2119Uj4.d++;
                int i44 = c2119Uj4.e;
                long[] jArr11 = c2119Uj4.a;
                int i45 = iB >> 3;
                long j17 = jArr11[i45];
                int i46 = (iB & 7) << 3;
                c2119Uj4.e = i44 - (((j17 >> i46) & 255) == 128 ? 1 : 0);
                int i47 = c2119Uj4.c;
                long j18 = (j17 & (~(255 << i46))) | (j2 << i46);
                jArr11[i45] = j18;
                jArr11[(((iB - 7) & i47) + (i47 & 7)) >> 3] = j18;
                break;
            }
            i25 += 8;
            i24 = (i24 + i25) & i23;
            jG = j;
            i3 = 3;
        }
        c2119Uj4.b[iB] = j;
        bVar = this;
        c0751Hf0 = bVar.f;
        c0751Hf0H = W83.h(c0751Hf0);
        if (c0751Hf0H != null) {
            abstractC2902ai7 = c0751Hf0H.O;
            if (abstractC2902ai7.a0) {
                Cf3.d("visitLocalDescendants called on an unattached node");
                throw null;
            }
            if ((abstractC2902ai7.R & 9216) != 0) {
                abstractC2902ai3 = null;
                while (abstractC2902ai8 != null) {
                    i2 = abstractC2902ai8.Q;
                    if ((i2 & 9216) == 0) {
                        if ((i2 & 1024) != 0) {
                            break;
                            break;
                        }
                        abstractC2902ai3 = abstractC2902ai8;
                    }
                }
            } else {
                abstractC2902ai3 = null;
            }
            if (abstractC2902ai3 == null) {
                if (c0751Hf0H != null) {
                    abstractC2902ai4 = c0751Hf0H.O;
                    if (abstractC2902ai4.a0) {
                        throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                    }
                    hi0H2 = S03.h(c0751Hf0H);
                    loop13: while (true) {
                        if (hi0H2 != null) {
                            B2 = 0;
                            break;
                        }
                        if ((((AbstractC2902ai1) hi0H2.k0.f).R & 8192) != 0) {
                            while (abstractC2902ai4 != null) {
                                if ((abstractC2902ai4.Q & 8192) != 0) {
                                    r8 = 0;
                                    B2 = abstractC2902ai4;
                                    while (B2 != 0) {
                                        if (B2 instanceof OF0) {
                                            break loop13;
                                            break loop13;
                                        }
                                        if ((B2.Q & 8192) == 0) {
                                        }
                                        B2 = S03.b(r8);
                                    }
                                }
                                abstractC2902ai4 = abstractC2902ai4.S;
                            }
                        }
                        hi0H2 = hi0H2.s();
                        if (hi0H2 != null) {
                        }
                    }
                    interfaceC4458gY2 = (OF0) B2;
                    if (interfaceC4458gY2 != null) {
                        abstractC2902ai3 = ((AbstractC2902ai1) interfaceC4458gY2).O;
                    } else {
                        abstractC2902ai1 = c0751Hf0.O;
                        if (abstractC2902ai1.a0) {
                            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                        }
                        abstractC2902ai2 = abstractC2902ai1.S;
                        hi0H = S03.h(c0751Hf0);
                        loop17: while (true) {
                            if (hi0H != null) {
                                B = 0;
                                break;
                            }
                            if ((((AbstractC2902ai1) hi0H.k0.f).R & 8192) != 0) {
                                while (abstractC2902ai2 != null) {
                                    if ((abstractC2902ai2.Q & 8192) != 0) {
                                        B = abstractC2902ai2;
                                        r7 = 0;
                                        while (B != 0) {
                                            if (B instanceof OF0) {
                                                break loop17;
                                                break loop17;
                                            }
                                            if ((B.Q & 8192) == 0) {
                                            }
                                            B = S03.b(r7);
                                        }
                                    }
                                    abstractC2902ai2 = abstractC2902ai2.S;
                                }
                            }
                            hi0H = hi0H.s();
                            if (hi0H != null) {
                            }
                        }
                        interfaceC4458gY = (OF0) B;
                        if (interfaceC4458gY != null) {
                            abstractC2902ai3 = ((AbstractC2902ai1) interfaceC4458gY).O;
                        } else {
                            abstractC2902ai3 = null;
                        }
                    }
                } else {
                    abstractC2902ai1 = c0751Hf0.O;
                    if (abstractC2902ai1.a0) {
                        throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                    }
                    abstractC2902ai2 = abstractC2902ai1.S;
                    hi0H = S03.h(c0751Hf0);
                    loop17: while (true) {
                        if (hi0H != null) {
                            B = 0;
                            break;
                        }
                        if ((((AbstractC2902ai1) hi0H.k0.f).R & 8192) != 0) {
                            while (abstractC2902ai2 != null) {
                                if ((abstractC2902ai2.Q & 8192) != 0) {
                                    B = abstractC2902ai2;
                                    r7 = 0;
                                    while (B != 0) {
                                        if (B instanceof OF0) {
                                            break loop17;
                                            break loop17;
                                        }
                                        if ((B.Q & 8192) == 0) {
                                        }
                                        B = S03.b(r7);
                                    }
                                }
                                abstractC2902ai2 = abstractC2902ai2.S;
                            }
                        }
                        hi0H = hi0H.s();
                        if (hi0H != null) {
                        }
                    }
                    interfaceC4458gY = (OF0) B;
                    if (interfaceC4458gY != null) {
                        abstractC2902ai3 = ((AbstractC2902ai1) interfaceC4458gY).O;
                    } else {
                        abstractC2902ai3 = null;
                    }
                }
            }
        } else if (c0751Hf0H != null) {
            abstractC2902ai4 = c0751Hf0H.O;
            if (abstractC2902ai4.a0) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            hi0H2 = S03.h(c0751Hf0H);
            loop13: while (true) {
                if (hi0H2 != null) {
                    B2 = 0;
                    break;
                }
                if ((((AbstractC2902ai1) hi0H2.k0.f).R & 8192) != 0) {
                    while (abstractC2902ai4 != null) {
                        if ((abstractC2902ai4.Q & 8192) != 0) {
                            r8 = 0;
                            B2 = abstractC2902ai4;
                            while (B2 != 0) {
                                if (B2 instanceof OF0) {
                                    break loop13;
                                    break loop13;
                                }
                                if ((B2.Q & 8192) == 0) {
                                }
                                B2 = S03.b(r8);
                            }
                        }
                        abstractC2902ai4 = abstractC2902ai4.S;
                    }
                }
                hi0H2 = hi0H2.s();
                if (hi0H2 != null) {
                }
            }
            interfaceC4458gY2 = (OF0) B2;
            if (interfaceC4458gY2 != null) {
                abstractC2902ai3 = ((AbstractC2902ai1) interfaceC4458gY2).O;
            } else {
                abstractC2902ai1 = c0751Hf0.O;
                if (abstractC2902ai1.a0) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                abstractC2902ai2 = abstractC2902ai1.S;
                hi0H = S03.h(c0751Hf0);
                loop17: while (true) {
                    if (hi0H != null) {
                        B = 0;
                        break;
                    }
                    if ((((AbstractC2902ai1) hi0H.k0.f).R & 8192) != 0) {
                        while (abstractC2902ai2 != null) {
                            if ((abstractC2902ai2.Q & 8192) != 0) {
                                B = abstractC2902ai2;
                                r7 = 0;
                                while (B != 0) {
                                    if (B instanceof OF0) {
                                        break loop17;
                                        break loop17;
                                    }
                                    if ((B.Q & 8192) == 0) {
                                    }
                                    B = S03.b(r7);
                                }
                            }
                            abstractC2902ai2 = abstractC2902ai2.S;
                        }
                    }
                    hi0H = hi0H.s();
                    if (hi0H != null) {
                    }
                }
                interfaceC4458gY = (OF0) B;
                if (interfaceC4458gY != null) {
                    abstractC2902ai3 = ((AbstractC2902ai1) interfaceC4458gY).O;
                } else {
                    abstractC2902ai3 = null;
                }
            }
        } else {
            abstractC2902ai1 = c0751Hf0.O;
            if (abstractC2902ai1.a0) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            abstractC2902ai2 = abstractC2902ai1.S;
            hi0H = S03.h(c0751Hf0);
            loop17: while (true) {
                if (hi0H != null) {
                    B = 0;
                    break;
                }
                if ((((AbstractC2902ai1) hi0H.k0.f).R & 8192) != 0) {
                    while (abstractC2902ai2 != null) {
                        if ((abstractC2902ai2.Q & 8192) != 0) {
                            B = abstractC2902ai2;
                            r7 = 0;
                            while (B != 0) {
                                if (B instanceof OF0) {
                                    break loop17;
                                    break loop17;
                                }
                                if ((B.Q & 8192) == 0) {
                                }
                                B = S03.b(r7);
                            }
                        }
                        abstractC2902ai2 = abstractC2902ai2.S;
                    }
                }
                hi0H = hi0H.s();
                if (hi0H != null) {
                }
            }
            interfaceC4458gY = (OF0) B;
            if (interfaceC4458gY != null) {
                abstractC2902ai3 = ((AbstractC2902ai1) interfaceC4458gY).O;
            } else {
                abstractC2902ai3 = null;
            }
        }
        if (abstractC2902ai3 != null) {
            return false;
        }
        abstractC2902ai5 = abstractC2902ai3.O;
        if (abstractC2902ai5.a0) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        abstractC2902ai6 = abstractC2902ai5.S;
        hi0H3 = S03.h(abstractC2902ai3);
        arrayList = null;
        while (hi0H3 != null) {
            if ((((AbstractC2902ai1) hi0H3.k0.f).R & 8192) != 0) {
                while (abstractC2902ai6 != null) {
                    if ((abstractC2902ai6.Q & 8192) != 0) {
                        abstractC2902ai1B = abstractC2902ai6;
                        c8266uk2 = null;
                        while (abstractC2902ai1B != null) {
                            if (abstractC2902ai1B instanceof OF0) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(abstractC2902ai1B);
                            } else if ((abstractC2902ai1B.Q & 8192) == 0) {
                            }
                            abstractC2902ai1B = S03.b(c8266uk2);
                        }
                    }
                    abstractC2902ai6 = abstractC2902ai6.S;
                }
            }
            hi0H3 = hi0H3.s();
            if (hi0H3 != null) {
            }
        }
        if (arrayList != null) {
            keyEvent2 = keyEvent;
        } else {
            keyEvent2 = keyEvent;
        }
        B3 = abstractC2902ai3.O;
        c8266uk1 = 0;
        while (B3 != 0) {
            if (B3 instanceof OF0) {
                if (((OF0) B3).o(keyEvent2)) {
                    return true;
                }
            } else if ((B3.Q & 8192) == 0) {
            }
            B3 = S03.b(c8266uk1);
        }
        if (((Boolean) interfaceC0035Ai0.a()).booleanValue()) {
            return true;
        }
        z = true;
        B4 = abstractC2902ai3.O;
        r9 = 0;
        while (B4 != 0) {
            if (B4 instanceof OF0) {
                if (((OF0) B4).Y(keyEvent2)) {
                    return z;
                }
            } else if ((B4.Q & 8192) == 0) {
            }
            B4 = S03.b(r9);
            z = true;
        }
        if (arrayList != null) {
            return false;
        }
        size = arrayList.size();
        while (i < size) {
            if (((OF0) arrayList.get(i)).Y(keyEvent2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[PHI: r10
  0x0070: PHI (r10v16 Df0) = (r10v13 Df0), (r10v20 Df0) binds: [B:43:0x0090, B:28:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [uk1] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [uk1] */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final Boolean c(int i, C6298nP1 c6298nP1, InterfaceC0139Bi0 interfaceC0139Bi0) {
        C0751Hf0 c0751Hf0;
        C0751Hf0 c0751Hf1;
        C8711wQ c8711wQ;
        boolean zC;
        C0335Df0 c0335Df0;
        C0335Df0 c0335Df1;
        C0751Hf0 c0751Hf2 = this.f;
        C0751Hf0 c0751Hf0H = W83.h(c0751Hf2);
        int i2 = 4;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.e;
        if (c0751Hf0H != null) {
            EnumC8144uI0 enumC8144uI0 = (EnumC8144uI0) interfaceC0035Ai0.a();
            C9581zf0 c9581zf0Q0 = c0751Hf0H.Q0();
            if (C6366nf0.a(i, 1)) {
                c0335Df0 = c9581zf0Q0.b;
            } else if (C6366nf0.a(i, 2)) {
                c0335Df0 = c9581zf0Q0.c;
            } else if (C6366nf0.a(i, 5)) {
                c0335Df0 = c9581zf0Q0.d;
            } else if (C6366nf0.a(i, 6)) {
                c0335Df0 = c9581zf0Q0.e;
            } else if (C6366nf0.a(i, 3)) {
                int iOrdinal = enumC8144uI0.ordinal();
                if (iOrdinal == 0) {
                    c0335Df1 = c9581zf0Q0.h;
                } else {
                    if (iOrdinal != 1) {
                        throw new C6288nN();
                    }
                    c0335Df1 = c9581zf0Q0.i;
                }
                if (c0335Df1 == C0335Df0.b) {
                    c0335Df1 = null;
                }
                if (c0335Df1 == null) {
                    c0335Df0 = c9581zf0Q0.f;
                } else {
                    c0335Df0 = c0335Df1;
                }
            } else if (C6366nf0.a(i, 4)) {
                int iOrdinal2 = enumC8144uI0.ordinal();
                if (iOrdinal2 == 0) {
                    c0335Df1 = c9581zf0Q0.i;
                } else {
                    if (iOrdinal2 != 1) {
                        throw new C6288nN();
                    }
                    c0335Df1 = c9581zf0Q0.h;
                }
                if (c0335Df1 == C0335Df0.b) {
                    c0335Df1 = null;
                }
                if (c0335Df1 == null) {
                    c0335Df0 = c9581zf0Q0.g;
                } else {
                    c0335Df0 = c0335Df1;
                }
            } else if (C6366nf0.a(i, 7)) {
                c0335Df0 = (C0335Df0) c9581zf0Q0.j.k(new C6366nf0(i));
            } else {
                if (!C6366nf0.a(i, 8)) {
                    throw new IllegalStateException("invalid FocusDirection".toString());
                }
                c0335Df0 = (C0335Df0) c9581zf0Q0.k.k(new C6366nf0(i));
            }
            if (AbstractC2894ag3.b(c0335Df0, C0335Df0.c)) {
                return null;
            }
            c0751Hf0 = null;
            if (!AbstractC2894ag3.b(c0335Df0, C0335Df0.b)) {
                return Boolean.valueOf(c0335Df0.a(interfaceC0139Bi0));
            }
        } else {
            c0751Hf0 = null;
            c0751Hf0H = null;
        }
        EnumC8144uI0 enumC8144uI1 = (EnumC8144uI0) interfaceC0035Ai0.a();
        A1 a1 = new A1((Object) c0751Hf0H, (Object) this, interfaceC0139Bi0, 24);
        if (C6366nf0.a(i, 1) ? true : C6366nf0.a(i, 2)) {
            if (C6366nf0.a(i, 1)) {
                zC = I2.h(c0751Hf2, a1);
            } else {
                if (!C6366nf0.a(i, 2)) {
                    throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
                }
                zC = I2.c(c0751Hf2, a1);
            }
            return Boolean.valueOf(zC);
        }
        if (C6366nf0.a(i, 3) ? true : C6366nf0.a(i, 4) ? true : C6366nf0.a(i, 5) ? true : C6366nf0.a(i, 6)) {
            return AbstractC6086mc3.y(i, a1, c0751Hf2, c6298nP1);
        }
        if (C6366nf0.a(i, 7)) {
            int iOrdinal3 = enumC8144uI1.ordinal();
            if (iOrdinal3 != 0) {
                if (iOrdinal3 != 1) {
                    throw new C6288nN();
                }
                i2 = 3;
            }
            C0751Hf0 c0751Hf0H2 = W83.h(c0751Hf2);
            return c0751Hf0H2 != null ? AbstractC6086mc3.y(i2, a1, c0751Hf0H2, c6298nP1) : c0751Hf0;
        }
        if (!C6366nf0.a(i, 8)) {
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) C6366nf0.b(i))).toString());
        }
        C0751Hf0 c0751Hf0H3 = W83.h(c0751Hf2);
        boolean zBooleanValue = false;
        if (c0751Hf0H3 == null) {
            c0751Hf1 = c0751Hf0;
            break;
        }
        AbstractC2902ai1 abstractC2902ai1 = c0751Hf0H3.O;
        if (!abstractC2902ai1.a0) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC2902ai1 abstractC2902ai2 = abstractC2902ai1.S;
        HI0 hi0H = S03.h(c0751Hf0H3);
        loop0: while (true) {
            if (hi0H == null) {
                c0751Hf1 = c0751Hf0;
                break;
            }
            if ((((AbstractC2902ai1) hi0H.k0.f).R & 1024) != 0) {
                while (abstractC2902ai2 != null) {
                    if ((abstractC2902ai2.Q & 1024) != 0) {
                        AbstractC2902ai1 abstractC2902ai1B = abstractC2902ai2;
                        ?? c8266uk1 = c0751Hf0;
                        while (abstractC2902ai1B != null) {
                            if (abstractC2902ai1B instanceof C0751Hf0) {
                                C0751Hf0 c0751Hf3 = (C0751Hf0) abstractC2902ai1B;
                                if (c0751Hf3.Q0().a) {
                                    c0751Hf1 = c0751Hf3;
                                    break loop0;
                                }
                            } else if ((abstractC2902ai1B.Q & 1024) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                                AbstractC2902ai1 abstractC2902ai3 = ((AbstractC5260jY) abstractC2902ai1B).c0;
                                int i3 = 0;
                                c8266uk1 = c8266uk1;
                                while (abstractC2902ai3 != null) {
                                    if ((abstractC2902ai3.Q & 1024) != 0) {
                                        i3++;
                                        c8266uk1 = c8266uk1;
                                        if (i3 == 1) {
                                            abstractC2902ai1B = abstractC2902ai3;
                                        } else {
                                            if (c8266uk1 == 0) {
                                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                            }
                                            if (abstractC2902ai1B != null) {
                                                c8266uk1.c(abstractC2902ai1B);
                                                abstractC2902ai1B = c0751Hf0;
                                            }
                                            c8266uk1.c(abstractC2902ai3);
                                        }
                                    }
                                    abstractC2902ai3 = abstractC2902ai3.T;
                                    c8266uk1 = c8266uk1;
                                }
                                if (i3 == 1) {
                                }
                            }
                            abstractC2902ai1B = S03.b(c8266uk1);
                        }
                    }
                    abstractC2902ai2 = abstractC2902ai2.S;
                }
            }
            hi0H = hi0H.s();
            abstractC2902ai2 = (hi0H == null || (c8711wQ = hi0H.k0) == null) ? c0751Hf0 : (C2568Yr2) c8711wQ.e;
        }
        if (c0751Hf1 != null && !c0751Hf1.equals(c0751Hf2)) {
            zBooleanValue = ((Boolean) a1.k(c0751Hf1)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public final boolean d(int i) {
        C5766lQ1 c5766lQ1 = new C5766lQ1();
        c5766lQ1.O = Boolean.FALSE;
        Boolean boolC = c(i, (C6298nP1) this.d.a(), new C3811e7(c5766lQ1, i, 1));
        if (boolC == null || c5766lQ1.O == null) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        if (boolC.equals(bool) && AbstractC2894ag3.b(c5766lQ1.O, bool)) {
            return true;
        }
        if (!(C6366nf0.a(i, 1) ? true : C6366nf0.a(i, 2))) {
            return ((Boolean) this.b.k(new C6366nf0(i))).booleanValue();
        }
        if (!a(i, false, false)) {
            return false;
        }
        Boolean boolC2 = c(i, null, new C5268ja(i, 3));
        return boolC2 != null ? boolC2.booleanValue() : false;
    }
}
