package defpackage;

import android.media.MediaCodec;
import android.os.Bundle;
import android.util.Range;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: i60, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4879i60 implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8360v60 P;
    public final /* synthetic */ long Q;

    public /* synthetic */ RunnableC4879i60(C8360v60 c8360v60, long j, int i) {
        this.O = i;
        this.P = c8360v60;
        this.Q = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                C8360v60 c8360v60 = this.P;
                switch (AbstractC0094Ax.C(c8360v60.C)) {
                    case 0:
                    case 2:
                    case 3:
                    case 5:
                    case 7:
                        return;
                    case 1:
                        long j = this.Q;
                        D03.h(j);
                        c8360v60.o.addLast(Range.create(Long.valueOf(j), Long.MAX_VALUE));
                        c8360v60.i(3);
                        return;
                    case 4:
                        c8360v60.i(6);
                        return;
                    case 6:
                    case 8:
                        throw new IllegalStateException("Encoder is released");
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(NK.r(c8360v60.C)));
                }
            default:
                C8360v60 c8360v61 = this.P;
                int iC = AbstractC0094Ax.C(c8360v61.C);
                MediaCodec mediaCodec = c8360v61.e;
                long j2 = this.Q;
                InterfaceC3005b60 interfaceC3005b60 = c8360v61.f;
                switch (iC) {
                    case 0:
                        c8360v61.v = null;
                        D03.h(j2);
                        try {
                            if (c8360v61.y) {
                                c8360v61.h();
                            }
                            c8360v61.s = Range.create(Long.valueOf(j2), Long.MAX_VALUE);
                            mediaCodec.start();
                            if (interfaceC3005b60 instanceof C7288r60) {
                                ((C7288r60) interfaceC3005b60).c(true);
                            }
                            c8360v61.i(2);
                            return;
                        } catch (MediaCodec.CodecException e) {
                            c8360v61.b(1, e.getMessage(), e);
                            return;
                        }
                    case 1:
                    case 4:
                    case 7:
                        return;
                    case 2:
                        c8360v61.v = null;
                        ArrayDeque arrayDeque = c8360v61.o;
                        Range range = (Range) arrayDeque.removeLast();
                        Re3.f("There should be a \"pause\" before \"resume\"", range != null && ((Long) range.getUpper()).longValue() == Long.MAX_VALUE);
                        Long l = (Long) range.getLower();
                        long jLongValue = l.longValue();
                        arrayDeque.addLast(Range.create(l, Long.valueOf(j2)));
                        D03.h(j2);
                        D03.h(j2 - jLongValue);
                        boolean z = c8360v61.c;
                        if ((z || BZ.a.d(C6653oj.class) == null) && (!z || BZ.a.d(C6015mL2.class) == null)) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("drop-input-frames", 0);
                            mediaCodec.setParameters(bundle);
                            if (interfaceC3005b60 instanceof C7288r60) {
                                ((C7288r60) interfaceC3005b60).c(true);
                            }
                        }
                        if (z) {
                            c8360v61.g();
                        }
                        c8360v61.i(2);
                        return;
                    case 3:
                    case 5:
                        c8360v61.i(5);
                        return;
                    case 6:
                    case 8:
                        throw new IllegalStateException("Encoder is released");
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(NK.r(c8360v61.C)));
                }
        }
    }
}
