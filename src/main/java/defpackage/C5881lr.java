package defpackage;

import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.Layout;

/* JADX INFO: renamed from: lr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5881lr extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5881lr(int i, long j, Object obj, Object obj2, Object obj3) {
        super(1);
        this.P = i;
        this.R = obj;
        this.Q = j;
        this.S = obj2;
        this.T = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0206  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws Throwable {
        float f;
        C4898iA c4898iA;
        float f2;
        EA2 ea2;
        boolean z;
        boolean z2;
        float fA;
        float fA2;
        switch (this.P) {
            case 0:
                JI0 ji0 = (JI0) obj;
                ji0.b();
                C6298nP1 c6298nP1 = (C6298nP1) this.R;
                float f3 = c6298nP1.a;
                C5766lQ1 c5766lQ1 = (C5766lQ1) this.S;
                long j = this.Q;
                C0482Eq c0482Eq = (C0482Eq) this.T;
                C4898iA c4898iA2 = ji0.O;
                LW1 lw1 = (LW1) c4898iA2.P.P;
                float f4 = c6298nP1.b;
                lw1.M(f3, f4);
                try {
                    f2 = f3;
                    try {
                        InterfaceC2990b30.j(ji0, (C6613ob) c5766lQ1.O, 0L, j, 0L, 0L, 0.0f, c0482Eq, 0, 890);
                        ((LW1) c4898iA2.P.P).M(-f2, -f4);
                        return UG2.a;
                    } catch (Throwable th) {
                        th = th;
                        f = f4;
                        c4898iA = c4898iA2;
                        ((LW1) c4898iA.P.P).M(-f2, -f);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    f = f4;
                    c4898iA = c4898iA2;
                    f2 = f3;
                }
                break;
            case 1:
                GA2 ga2 = (GA2) obj;
                if (((int) (ga2.c >> 32)) < ga2.b.d) {
                    float fC = C3298cB2.c(((ZA2) this.R).a.b);
                    C8054ty1 c8054ty1 = (C8054ty1) this.S;
                    if (c8054ty1.h() * fC > C3298cB2.c(this.Q)) {
                        c8054ty1.i(c8054ty1.h() * 0.9f);
                    } else {
                        ((InterfaceC6123mk1) this.T).setValue(Boolean.TRUE);
                    }
                } else {
                    ((InterfaceC6123mk1) this.T).setValue(Boolean.TRUE);
                }
                return UG2.a;
            case 2:
                C6447ny1 c6447ny1 = (C6447ny1) obj;
                int i = c6447ny1.b;
                long j2 = this.Q;
                int iE = i > SA2.e(j2) ? c6447ny1.b : SA2.e(j2);
                int iD = SA2.d(j2);
                int iD2 = c6447ny1.c;
                if (iD2 >= iD) {
                    iD2 = SA2.d(j2);
                }
                long jB = Pa3.b(c6447ny1.b(iE), c6447ny1.b(iD2));
                C5230jQ1 c5230jQ1 = (C5230jQ1) this.S;
                int i2 = c5230jQ1.O;
                C0942Jb c0942Jb = c6447ny1.a;
                c0942Jb.getClass();
                int iE2 = SA2.e(jB);
                int iD3 = SA2.d(jB);
                EA2 ea3 = c0942Jb.d;
                Layout layout = ea3.f;
                int length = layout.getText().length();
                if (iE2 < 0) {
                    throw new IllegalArgumentException("startOffset must be > 0".toString());
                }
                if (iE2 >= length) {
                    throw new IllegalArgumentException("startOffset must be less than text length".toString());
                }
                if (iD3 <= iE2) {
                    throw new IllegalArgumentException("endOffset must be greater than startOffset".toString());
                }
                if (iD3 > length) {
                    throw new IllegalArgumentException("endOffset must be smaller or equal to text length".toString());
                }
                int i3 = (iD3 - iE2) * 4;
                float[] fArr = (float[]) this.R;
                if (fArr.length - i2 < i3) {
                    throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4".toString());
                }
                int lineForOffset = layout.getLineForOffset(iE2);
                int lineForOffset2 = layout.getLineForOffset(iD3 - 1);
                C4280fs0 c4280fs0 = new C4280fs0(ea3);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        int iF = ea3.f(lineForOffset);
                        int iMax = Math.max(iE2, lineStart);
                        int iMin = Math.min(iD3, iF);
                        float fG = ea3.g(lineForOffset);
                        float fE = ea3.e(lineForOffset);
                        int i4 = i2;
                        int i5 = iE2;
                        int i6 = iD3;
                        boolean z3 = false;
                        boolean z4 = layout.getParagraphDirection(lineForOffset) == 1;
                        boolean z5 = !z4;
                        int i7 = iMax;
                        int i8 = i4;
                        while (i7 < iMin) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(i7);
                            if (!z4 || zIsRtlCharAt) {
                                ea2 = ea3;
                                if (z4 && zIsRtlCharAt) {
                                    float fA3 = c4280fs0.a(i7, false, false, false);
                                    z = z4;
                                    fA = c4280fs0.a(i7 + 1, true, true, false);
                                    z2 = false;
                                    fA2 = fA3;
                                } else {
                                    z = z4;
                                    if (z5 && zIsRtlCharAt) {
                                        float fA4 = c4280fs0.a(i7, false, false, true);
                                        fA = c4280fs0.a(i7 + 1, true, true, true);
                                        fA2 = fA4;
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                        fA = c4280fs0.a(i7, false, false, false);
                                        fA2 = c4280fs0.a(i7 + 1, true, true, false);
                                    }
                                }
                            } else {
                                ea2 = ea3;
                                fA = c4280fs0.a(i7, z3, z3, true);
                                fA2 = c4280fs0.a(i7 + 1, true, true, true);
                                z = z4;
                                z2 = false;
                            }
                            fArr[i8] = fA;
                            fArr[i8 + 1] = fG;
                            fArr[i8 + 2] = fA2;
                            fArr[i8 + 3] = fE;
                            i8 += 4;
                            i7++;
                            z3 = z2;
                            ea3 = ea2;
                            z4 = z;
                        }
                        EA2 ea4 = ea3;
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            i2 = i8;
                            iE2 = i5;
                            iD3 = i6;
                            ea3 = ea4;
                        }
                    }
                }
                int iC = (SA2.c(jB) * 4) + c5230jQ1.O;
                int i9 = c5230jQ1.O;
                while (true) {
                    C4964iQ1 c4964iQ1 = (C4964iQ1) this.T;
                    if (i9 >= iC) {
                        c5230jQ1.O = iC;
                        c4964iQ1.O = c0942Jb.b() + c4964iQ1.O;
                        return UG2.a;
                    }
                    int i10 = i9 + 1;
                    float f5 = fArr[i10];
                    float f6 = c4964iQ1.O;
                    fArr[i10] = f5 + f6;
                    int i11 = i9 + 3;
                    fArr[i11] = fArr[i11] + f6;
                    i9 += 4;
                }
                break;
            default:
                byte[] bArr = (byte[]) obj;
                C5498kQ1 c5498kQ1 = (C5498kQ1) this.R;
                if (c5498kQ1.O < 0) {
                    c5498kQ1.O = SystemClock.elapsedRealtime() - this.Q;
                }
                ((C5498kQ1) this.S).O += (long) bArr.length;
                ((AudioTrack) this.T).write(bArr, 0, bArr.length);
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5881lr(long j, float[] fArr, C5230jQ1 c5230jQ1, C4964iQ1 c4964iQ1) {
        super(1);
        this.P = 2;
        this.Q = j;
        this.R = fArr;
        this.S = c5230jQ1;
        this.T = c4964iQ1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5881lr(C6298nP1 c6298nP1, C5766lQ1 c5766lQ1, long j, C0482Eq c0482Eq) {
        super(1);
        this.P = 0;
        this.R = c6298nP1;
        this.S = c5766lQ1;
        this.Q = j;
        this.T = c0482Eq;
    }
}
