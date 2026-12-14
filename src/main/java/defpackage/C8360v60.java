package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.util.Range;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: v60, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8360v60 implements InterfaceC3807e60 {
    public static final Range D = Range.create(Long.MAX_VALUE, Long.MAX_VALUE);
    public final int B;
    public int C;
    public final String a;
    public final boolean c;
    public final MediaFormat d;
    public final MediaCodec e;
    public final InterfaceC3005b60 f;
    public final P63 g;
    public final ExecutorC3804e52 h;
    public final InterfaceFutureC7364rO0 i;
    public final C3229bx j;
    public final Object b = new Object();
    public final ArrayDeque k = new ArrayDeque();
    public final ArrayDeque l = new ArrayDeque();
    public final HashSet m = new HashSet();
    public final HashSet n = new HashSet();
    public final ArrayDeque o = new ArrayDeque();
    public final C6718oz0 p = new C6718oz0();
    public InterfaceC4075f60 q = InterfaceC4075f60.j;
    public Executor r = AbstractC3162bg3.b();
    public Range s = D;
    public long t = 0;
    public boolean u = false;
    public Long v = null;
    public ScheduledFuture w = null;
    public C7824t60 x = null;
    public boolean y = false;
    public boolean z = false;
    public boolean A = false;

    /* JADX WARN: Multi-variable type inference failed */
    public C8360v60(Executor executor, InterfaceC4611h60 interfaceC4611h60) throws Throwable {
        P63 c4945iL2;
        C5597kn c5597kn = new C5597kn(2);
        executor.getClass();
        interfaceC4611h60.getClass();
        this.h = new ExecutorC3804e52(executor);
        if (interfaceC4611h60 instanceof C6929pl) {
            this.a = "AudioEncoder";
            this.c = false;
            this.f = new C7288r60(this);
        } else {
            if (!(interfaceC4611h60 instanceof C0882Im)) {
                throw new C8660wD0("Unknown encoder config type");
            }
            this.a = "VideoEncoder";
            this.c = true;
            this.f = new C8092u60(this);
        }
        this.B = interfaceC4611h60.a();
        MediaFormat mediaFormatB = interfaceC4611h60.b();
        this.d = mediaFormatB;
        Objects.toString(mediaFormatB);
        MediaCodec mediaCodecB = c5597kn.b(mediaFormatB);
        this.e = mediaCodecB;
        mediaCodecB.getName();
        boolean z = this.c;
        MediaCodecInfo codecInfo = mediaCodecB.getCodecInfo();
        String strC = interfaceC4611h60.c();
        if (z) {
            c4945iL2 = new C4945iL2(codecInfo, strC);
        } else {
            C6921pj c6921pj = new C6921pj(codecInfo, strC);
            Objects.requireNonNull(((MediaCodecInfo.CodecCapabilities) c6921pj.O).getAudioCapabilities());
            c4945iL2 = c6921pj;
        }
        this.g = c4945iL2;
        boolean z2 = this.c;
        if (z2) {
            InterfaceC4677hL2 interfaceC4677hL2 = (InterfaceC4677hL2) c4945iL2;
            Re3.f(null, z2);
            if (mediaFormatB.containsKey("bitrate")) {
                int integer = mediaFormatB.getInteger("bitrate");
                int iIntValue = ((Integer) interfaceC4677hL2.c().clamp(Integer.valueOf(integer))).intValue();
                if (integer != iIntValue) {
                    mediaFormatB.setInteger("bitrate", iIntValue);
                }
            }
        }
        try {
            h();
            AtomicReference atomicReference = new AtomicReference();
            this.i = Z03.h(Kf3.i(new C0806Ht(atomicReference, 3)));
            C3229bx c3229bx = (C3229bx) atomicReference.get();
            c3229bx.getClass();
            this.j = c3229bx;
            i(1);
        } catch (MediaCodec.CodecException e) {
            throw new C8660wD0(e);
        }
    }

    public final InterfaceFutureC7364rO0 a() {
        switch (AbstractC0094Ax.C(this.C)) {
            case 0:
                return new C0831Hz0(new IllegalStateException("Encoder is not started yet."), 1);
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                AtomicReference atomicReference = new AtomicReference();
                C4031ex c4031exI = Kf3.i(new C0806Ht(atomicReference, 2));
                C3229bx c3229bx = (C3229bx) atomicReference.get();
                c3229bx.getClass();
                this.l.offer(c3229bx);
                c3229bx.a(new M7(28, this, c3229bx), this.h);
                c();
                return c4031exI;
            case 7:
                return new C0831Hz0(new IllegalStateException("Encoder is in error state."), 1);
            case 8:
                return new C0831Hz0(new IllegalStateException("Encoder is released."), 1);
            default:
                throw new IllegalStateException("Unknown state: ".concat(NK.r(this.C)));
        }
    }

    public final void b(int i, String str, Throwable th) {
        switch (AbstractC0094Ax.C(this.C)) {
            case 0:
                d(i, str, th);
                h();
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                i(8);
                l(new RunnableC5413k60(this, i, str, th));
                break;
        }
    }

    public final void c() {
        while (true) {
            ArrayDeque arrayDeque = this.l;
            if (arrayDeque.isEmpty()) {
                return;
            }
            ArrayDeque arrayDeque2 = this.k;
            if (arrayDeque2.isEmpty()) {
                return;
            }
            C3229bx c3229bx = (C3229bx) arrayDeque.poll();
            Objects.requireNonNull(c3229bx);
            Integer num = (Integer) arrayDeque2.poll();
            Objects.requireNonNull(num);
            try {
                JA0 ja0 = new JA0(this.e, num.intValue());
                if (c3229bx.b(ja0)) {
                    this.m.add(ja0);
                    Z03.h(ja0.d).a(new M7(29, this, ja0), this.h);
                } else {
                    ja0.a();
                }
            } catch (MediaCodec.CodecException e) {
                b(1, e.getMessage(), e);
                return;
            }
        }
    }

    public final void d(int i, String str, Throwable th) {
        InterfaceC4075f60 interfaceC4075f60;
        Executor executor;
        synchronized (this.b) {
            interfaceC4075f60 = this.q;
            executor = this.r;
        }
        try {
            executor.execute(new RunnableC3524d3(interfaceC4075f60, i, str, th));
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void e() {
        this.p.getClass();
        this.h.execute(new RunnableC4879i60(this, C6718oz0.r(), 0));
    }

    public final void f() {
        Surface surface;
        HashSet hashSet;
        if (this.y) {
            this.e.stop();
            this.y = false;
        }
        this.e.release();
        InterfaceC3005b60 interfaceC3005b60 = this.f;
        if (interfaceC3005b60 instanceof C8092u60) {
            C8092u60 c8092u60 = (C8092u60) interfaceC3005b60;
            synchronized (c8092u60.O) {
                surface = c8092u60.P;
                c8092u60.P = null;
                hashSet = new HashSet(c8092u60.Q);
                c8092u60.Q.clear();
            }
            if (surface != null) {
                surface.release();
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((Surface) it.next()).release();
            }
        }
        i(9);
        this.j.b(null);
    }

    public final void g() {
        Bundle bundle = new Bundle();
        bundle.putInt("request-sync", 0);
        this.e.setParameters(bundle);
    }

    public final void h() {
        Surface surfaceCreateInputSurface;
        InterfaceC3272c60 interfaceC3272c60;
        Executor executor;
        this.s = D;
        this.t = 0L;
        this.o.clear();
        this.k.clear();
        Iterator it = this.l.iterator();
        while (true) {
            surfaceCreateInputSurface = null;
            if (!it.hasNext()) {
                break;
            }
            C3229bx c3229bx = (C3229bx) it.next();
            c3229bx.d = true;
            C4031ex c4031ex = c3229bx.b;
            if (c4031ex != null && c4031ex.P.cancel(true)) {
                c3229bx.a = null;
                c3229bx.b = null;
                c3229bx.c = null;
            }
        }
        this.l.clear();
        this.e.reset();
        this.y = false;
        this.z = false;
        this.A = false;
        this.u = false;
        ScheduledFuture scheduledFuture = this.w;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.w = null;
        }
        C7824t60 c7824t60 = this.x;
        if (c7824t60 != null) {
            c7824t60.i = true;
        }
        C7824t60 c7824t61 = new C7824t60(this);
        this.x = c7824t61;
        this.e.setCallback(c7824t61);
        this.e.configure(this.d, (Surface) null, (MediaCrypto) null, 1);
        InterfaceC3005b60 interfaceC3005b60 = this.f;
        if (interfaceC3005b60 instanceof C8092u60) {
            C8092u60 c8092u60 = (C8092u60) interfaceC3005b60;
            c8092u60.getClass();
            C8628w60 c8628w60 = (C8628w60) BZ.a.d(C8628w60.class);
            synchronized (c8092u60.O) {
                try {
                    if (c8628w60 == null) {
                        if (c8092u60.P == null) {
                            surfaceCreateInputSurface = AbstractC5949m60.a();
                            c8092u60.P = surfaceCreateInputSurface;
                        }
                        AbstractC5949m60.b(c8092u60.T.e, c8092u60.P);
                    } else {
                        Surface surface = c8092u60.P;
                        if (surface != null) {
                            c8092u60.Q.add(surface);
                        }
                        surfaceCreateInputSurface = c8092u60.T.e.createInputSurface();
                        c8092u60.P = surfaceCreateInputSurface;
                    }
                    interfaceC3272c60 = c8092u60.R;
                    executor = c8092u60.S;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (surfaceCreateInputSurface == null || interfaceC3272c60 == null || executor == null) {
                return;
            }
            try {
                executor.execute(new RunnableC6485o60(7, (C8379vA) interfaceC3272c60, surfaceCreateInputSurface));
            } catch (RejectedExecutionException unused) {
                String str = c8092u60.T.a;
            }
        }
    }

    public final void i(int i) {
        if (this.C == i) {
            return;
        }
        this.C = i;
    }

    public final void j() {
        InterfaceC3005b60 interfaceC3005b60 = this.f;
        if (interfaceC3005b60 instanceof C7288r60) {
            ((C7288r60) interfaceC3005b60).c(false);
            ArrayList arrayList = new ArrayList();
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                arrayList.add(Z03.h(((JA0) it.next()).d));
            }
            Z03.l(arrayList).a(new RunnableC5145j60(this, 0), this.h);
            return;
        }
        if (interfaceC3005b60 instanceof C8092u60) {
            try {
                this.e.signalEndOfInputStream();
                this.A = true;
            } catch (MediaCodec.CodecException e) {
                b(1, e.getMessage(), e);
            }
        }
    }

    public final void k() {
        this.p.getClass();
        this.h.execute(new RunnableC4879i60(this, C6718oz0.r(), 1));
    }

    public final void l(Runnable runnable) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = this.n;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(Z03.h(((Y50) it.next()).S));
        }
        HashSet hashSet2 = this.m;
        Iterator it2 = hashSet2.iterator();
        while (it2.hasNext()) {
            arrayList.add(Z03.h(((JA0) it2.next()).d));
        }
        if (!arrayList.isEmpty()) {
            hashSet.size();
            hashSet2.size();
        }
        Z03.l(arrayList).a(new RunnableC3524d3(this, arrayList, runnable, 10), this.h);
    }
}
