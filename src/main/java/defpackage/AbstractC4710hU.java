package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: hU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4710hU extends AbstractC5337jp {
    public final PU P;
    public transient InterfaceC4174fU Q;

    public AbstractC4710hU(InterfaceC4174fU interfaceC4174fU, PU pu) {
        super(interfaceC4174fU);
        this.P = pu;
    }

    @Override // defpackage.InterfaceC4174fU
    public PU h() {
        return this.P;
    }

    @Override // defpackage.AbstractC5337jp
    public void w() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC4174fU interfaceC4174fU = this.Q;
        if (interfaceC4174fU != null && interfaceC4174fU != this) {
            C4313g00 c4313g00 = (C4313g00) interfaceC4174fU;
            do {
                atomicReferenceFieldUpdater = C4313g00.V;
            } while (atomicReferenceFieldUpdater.get(c4313g00) == AbstractC7797t03.b);
            Object obj = atomicReferenceFieldUpdater.get(c4313g00);
            C2181Uz c2181Uz = obj instanceof C2181Uz ? (C2181Uz) obj : null;
            if (c2181Uz != null) {
                c2181Uz.q();
            }
        }
        this.Q = C5484kN.P;
    }

    public AbstractC4710hU(InterfaceC4174fU interfaceC4174fU) {
        this(interfaceC4174fU, interfaceC4174fU != null ? interfaceC4174fU.h() : null);
    }
}
