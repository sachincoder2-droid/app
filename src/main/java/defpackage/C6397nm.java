package defpackage;

import android.content.Context;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Build;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: nm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6397nm implements AutoCloseable {
    public final LW1 O;
    public final AtomicBoolean P;
    public final AtomicReference Q;
    public final AtomicReference R;
    public final AtomicReference S;
    public final AtomicBoolean T;
    public final P63 U;
    public final Executor V;
    public final InterfaceC7379rS W;
    public final boolean X;
    public final boolean Y;
    public final long Z;

    public C6397nm(P63 p63, Executor executor, InterfaceC7379rS interfaceC7379rS, long j) {
        this.O = Build.VERSION.SDK_INT >= 30 ? new LW1(new C7072qI(), 16) : new LW1(new C0675Gm0(23), 16);
        this.P = new AtomicBoolean(false);
        this.Q = new AtomicReference(null);
        this.R = new AtomicReference(null);
        this.S = new AtomicReference(new OO1());
        this.T = new AtomicBoolean(false);
        if (p63 == null) {
            throw new NullPointerException("Null getOutputOptions");
        }
        this.U = p63;
        this.V = executor;
        this.W = interfaceC7379rS;
        this.X = false;
        this.Y = false;
        this.Z = j;
    }

    public final void c(Uri uri) {
        if (this.P.get()) {
            d((InterfaceC7379rS) this.S.getAndSet(null), uri);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        c(Uri.EMPTY);
    }

    public final void d(InterfaceC7379rS interfaceC7379rS, Uri uri) {
        if (interfaceC7379rS != null) {
            ((InterfaceC7339rI) this.O.P).close();
            interfaceC7379rS.a(uri);
        } else {
            throw new AssertionError("Recording " + this + " has already been finalized");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6397nm)) {
            return false;
        }
        C6397nm c6397nm = (C6397nm) obj;
        if (this.U.equals(c6397nm.U)) {
            Executor executor = c6397nm.V;
            Executor executor2 = this.V;
            if (executor2 != null ? executor2.equals(executor) : executor == null) {
                InterfaceC7379rS interfaceC7379rS = c6397nm.W;
                InterfaceC7379rS interfaceC7379rS2 = this.W;
                if (interfaceC7379rS2 != null ? interfaceC7379rS2.equals(interfaceC7379rS) : interfaceC7379rS == null) {
                    if (this.X == c6397nm.X && this.Y == c6397nm.Y && this.Z == c6397nm.Z) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void finalize() throws Throwable {
        try {
            ((InterfaceC7339rI) this.O.P).a();
            InterfaceC7379rS interfaceC7379rS = (InterfaceC7379rS) this.S.getAndSet(null);
            if (interfaceC7379rS != null) {
                d(interfaceC7379rS, Uri.EMPTY);
            }
        } finally {
            super.finalize();
        }
    }

    public final void g(Context context) {
        InterfaceC7379rS c2281Vy;
        if (this.P.getAndSet(true)) {
            throw new AssertionError("Recording " + this + " has already been initialized");
        }
        ((InterfaceC7339rI) this.O.P).d("finalizeRecording");
        P63 p63 = this.U;
        this.Q.set(new NO1(p63));
        if (this.X) {
            int i = Build.VERSION.SDK_INT;
            AtomicReference atomicReference = this.R;
            if (i >= 31) {
                atomicReference.set(new RO1(this, context));
            } else {
                atomicReference.set(new SO1(this));
            }
        }
        if (p63 instanceof C9572zd1) {
            C9572zd1 c9572zd1 = (C9572zd1) p63;
            c2281Vy = Build.VERSION.SDK_INT >= 29 ? new C2281Vy(c9572zd1, 3) : new C0206Bz(4, c9572zd1, context);
        } else {
            c2281Vy = null;
        }
        if (c2281Vy != null) {
            this.S.set(c2281Vy);
        }
    }

    public final int hashCode() {
        int iHashCode = (((C9572zd1) this.U).P.hashCode() ^ 1000003) * 1000003;
        Executor executor = this.V;
        int iHashCode2 = (iHashCode ^ (executor == null ? 0 : executor.hashCode())) * 1000003;
        InterfaceC7379rS interfaceC7379rS = this.W;
        int iHashCode3 = (((iHashCode2 ^ (interfaceC7379rS != null ? interfaceC7379rS.hashCode() : 0)) * 1000003) ^ (this.X ? 1231 : 1237)) * 1000003;
        int i = this.Y ? 1231 : 1237;
        long j = this.Z;
        return ((iHashCode3 ^ i) * 1000003) ^ ((int) ((j >>> 32) ^ j));
    }

    public final MediaMuxer m(int i, C2281Vy c2281Vy) throws IOException {
        if (!this.P.get()) {
            throw new AssertionError("Recording " + this + " has not been initialized");
        }
        NO1 no1 = (NO1) this.Q.getAndSet(null);
        if (no1 == null) {
            throw new AssertionError("One-time media muxer creation has already occurred for recording " + this);
        }
        try {
            return no1.a(i, c2281Vy);
        } catch (RuntimeException e) {
            throw new IOException("Failed to create MediaMuxer by " + e, e);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecordingRecord{getOutputOptions=");
        sb.append(this.U);
        sb.append(", getCallbackExecutor=");
        sb.append(this.V);
        sb.append(", getEventListener=");
        sb.append(this.W);
        sb.append(", hasAudioEnabled=");
        sb.append(this.X);
        sb.append(", isPersistent=");
        sb.append(this.Y);
        sb.append(", getRecordingId=");
        return AbstractC3708dj.i(this.Z, "}", sb);
    }

    public final void w(AbstractC7354rL2 abstractC7354rL2) {
        int i;
        P63 p63 = abstractC7354rL2.a;
        P63 p64 = this.U;
        if (!Objects.equals(p63, p64)) {
            throw new AssertionError("Attempted to update event listener with event from incorrect recording [Recording: " + p63 + ", Expected: " + p64 + "]");
        }
        "Sending VideoRecordEvent ".concat(abstractC7354rL2.getClass().getSimpleName());
        if ((abstractC7354rL2 instanceof C6819pL2) && (i = ((C6819pL2) abstractC7354rL2).c) != 0) {
            switch (i) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    StringBuilder sb = new StringBuilder("Unknown(");
                    sb.append(i);
                    sb.append(")");
                    break;
            }
        }
        Executor executor = this.V;
        if (executor == null || this.W == null) {
            return;
        }
        try {
            executor.execute(new PO1(0, this, abstractC7354rL2));
        } catch (RejectedExecutionException unused) {
        }
    }
}
