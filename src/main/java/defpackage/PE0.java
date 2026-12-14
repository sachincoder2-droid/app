package defpackage;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public final class PE0 implements Closeable {
    public final boolean O;
    public boolean P;
    public int Q;
    public final ReentrantLock R = new ReentrantLock();
    public final RandomAccessFile S;

    public PE0(boolean z, RandomAccessFile randomAccessFile) {
        this.O = z;
        this.S = randomAccessFile;
    }

    public static C0427Ec0 c(PE0 pe0) {
        if (!pe0.O) {
            throw new IllegalStateException("file handle is read-only".toString());
        }
        ReentrantLock reentrantLock = pe0.R;
        reentrantLock.lock();
        try {
            if (!(!pe0.P)) {
                throw new IllegalStateException("closed".toString());
            }
            pe0.Q++;
            reentrantLock.unlock();
            return new C0427Ec0(pe0, 0L);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.R;
        reentrantLock.lock();
        try {
            if (this.P) {
                reentrantLock.unlock();
                return;
            }
            this.P = true;
            if (this.Q != 0) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            synchronized (this) {
                this.S.close();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final C0531Fc0 d(long j) {
        ReentrantLock reentrantLock = this.R;
        reentrantLock.lock();
        try {
            if (!(!this.P)) {
                throw new IllegalStateException("closed".toString());
            }
            this.Q++;
            reentrantLock.unlock();
            return new C0531Fc0(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void flush() {
        if (!this.O) {
            throw new IllegalStateException("file handle is read-only".toString());
        }
        ReentrantLock reentrantLock = this.R;
        reentrantLock.lock();
        try {
            if (!(!this.P)) {
                throw new IllegalStateException("closed".toString());
            }
            reentrantLock.unlock();
            synchronized (this) {
                this.S.getFD().sync();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long size() {
        long length;
        ReentrantLock reentrantLock = this.R;
        reentrantLock.lock();
        try {
            if (!(!this.P)) {
                throw new IllegalStateException("closed".toString());
            }
            reentrantLock.unlock();
            synchronized (this) {
                length = this.S.length();
            }
            return length;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
