package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;

/* JADX INFO: renamed from: zD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9463zD implements InterfaceC1802Ri0 {
    public final PU O;
    public final int P;
    public final int Q;

    public AbstractC9463zD(PU pu, int i, int i2) {
        this.O = pu;
        this.P = i;
        this.Q = i2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    @Override // defpackage.InterfaceC1802Ri0
    public final InterfaceC9308ye0 a(PU pu, int i, int i2) {
        PU pu2 = this.O;
        PU puH = pu.H(pu2);
        int i3 = this.Q;
        int i4 = this.P;
        if (i2 == 1) {
            if (i4 != -3) {
                if (i == -3) {
                    i = i4;
                } else if (i4 != -2) {
                    if (i == -2) {
                        i = i4;
                    } else {
                        i += i4;
                        if (i < 0) {
                            i = Reader.READ_DONE;
                        }
                    }
                }
            }
            i2 = i3;
        }
        return (AbstractC2894ag3.b(puH, pu2) && i == i4 && i2 == i3) ? this : d(puH, i, i2);
    }

    @Override // defpackage.InterfaceC9308ye0
    public Object b(InterfaceC9576ze0 interfaceC9576ze0, InterfaceC4174fU interfaceC4174fU) {
        Object objH = AbstractC8746wY2.h(new C8927xD(interfaceC9576ze0, this, null), interfaceC4174fU);
        return objH == XU.O ? objH : UG2.a;
    }

    public abstract Object c(AL1 al1, InterfaceC4174fU interfaceC4174fU);

    public abstract AbstractC9463zD d(PU pu, int i, int i2);

    public InterfaceC9308ye0 e() {
        return null;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        O50 o50 = O50.O;
        PU pu = this.O;
        if (pu != o50) {
            arrayList.add("context=" + pu);
        }
        int i = this.P;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        int i2 = this.Q;
        if (i2 != 1) {
            arrayList.add("onBufferOverflow=".concat(AbstractC3708dj.u(i2)));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return AbstractC6079mb1.g(sb, AbstractC6552oM.Q(arrayList, ", ", null, null, null, 62), ']');
    }
}
