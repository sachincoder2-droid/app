package defpackage;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: Xt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2469Xt extends InterfaceC6656oj2, ReadableByteChannel {
    String B();

    byte[] E();

    int G();

    boolean I();

    String R();

    long Y();

    String a0(long j);

    int d0(C6971pv1 c6971pv1);

    C0702Gt e();

    void i0(long j);

    void n0(C0702Gt c0702Gt, long j);

    C1849Ru o(long j);

    long p0();

    String q0(Charset charset);

    void r(long j);

    InputStream r0();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    boolean v(long j);
}
