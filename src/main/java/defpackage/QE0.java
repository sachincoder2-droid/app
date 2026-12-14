package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class QE0 extends AbstractC1362Nc0 {
    @Override // defpackage.AbstractC1362Nc0
    public void a(C0516Ey1 c0516Ey1, C0516Ey1 c0516Ey2) throws IOException {
        if (c0516Ey1.f().renameTo(c0516Ey2.f())) {
            return;
        }
        throw new IOException("failed to move " + c0516Ey1 + " to " + c0516Ey2);
    }

    @Override // defpackage.AbstractC1362Nc0
    public final void b(C0516Ey1 c0516Ey1) throws IOException {
        if (c0516Ey1.f().mkdir()) {
            return;
        }
        Z70 z70E = e(c0516Ey1);
        if (z70E == null || !z70E.c) {
            throw new IOException("failed to create directory: " + c0516Ey1);
        }
    }

    @Override // defpackage.AbstractC1362Nc0
    public final void c(C0516Ey1 c0516Ey1) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File fileF = c0516Ey1.f();
        if (fileF.delete() || !fileF.exists()) {
            return;
        }
        throw new IOException("failed to delete " + c0516Ey1);
    }

    @Override // defpackage.AbstractC1362Nc0
    public Z70 e(C0516Ey1 c0516Ey1) {
        File fileF = c0516Ey1.f();
        boolean zIsFile = fileF.isFile();
        boolean zIsDirectory = fileF.isDirectory();
        long jLastModified = fileF.lastModified();
        long length = fileF.length();
        if (zIsFile || zIsDirectory || jLastModified != 0 || length != 0 || fileF.exists()) {
            return new Z70(zIsFile, zIsDirectory, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
        }
        return null;
    }

    @Override // defpackage.AbstractC1362Nc0
    public final PE0 f(C0516Ey1 c0516Ey1) {
        return new PE0(false, new RandomAccessFile(c0516Ey1.f(), "r"));
    }

    @Override // defpackage.AbstractC1362Nc0
    public final PE0 g(C0516Ey1 c0516Ey1) {
        return new PE0(true, new RandomAccessFile(c0516Ey1.f(), "rw"));
    }

    @Override // defpackage.AbstractC1362Nc0
    public final InterfaceC6656oj2 h(C0516Ey1 c0516Ey1) {
        File fileF = c0516Ey1.f();
        Logger logger = AbstractC6951pq1.a;
        return new C2217Vi(1, new FileInputStream(fileF), PB2.d);
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
