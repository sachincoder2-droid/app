package defpackage;

import java.io.Closeable;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: uI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8146uI2 extends AbstractC4710hU {
    public C8682wI2 R;
    public Closeable S;
    public Closeable T;
    public RandomAccessFile U;
    public C5498kQ1 V;
    public C5498kQ1 W;
    public byte[] X;
    public Closeable Y;
    public InputStream Z;
    public long a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ C8682wI2 c0;
    public int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8146uI2(C8682wI2 c8682wI2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.c0 = c8682wI2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.b0 = obj;
        this.d0 |= Integer.MIN_VALUE;
        return this.c0.m(null, null, this);
    }
}
