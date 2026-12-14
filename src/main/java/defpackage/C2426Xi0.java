package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.os.Process;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: renamed from: Xi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2426Xi0 extends Thread {
    public final GLSurfaceView.Renderer O;
    public final InterfaceC0035Ai0 P;
    public volatile int Q;
    public final Object R;
    public SurfaceTexture S;
    public int T;
    public int U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public volatile boolean a0;
    public EGL10 b0;
    public EGLDisplay c0;
    public EGLConfig d0;
    public EGLContext e0;
    public EGLSurface f0;
    public boolean g0;

    public C2426Xi0(GLSurfaceView.Renderer renderer, C8864x c8864x) {
        super("Live2DGLTexture");
        this.O = renderer;
        this.P = c8864x;
        this.Q = 33;
        this.R = new Object();
        this.Z = true;
        this.a0 = true;
    }

    public final C2322Wi0 a() {
        synchronized (this.R) {
            while (this.a0) {
                boolean z = this.W;
                SurfaceTexture surfaceTexture = this.S;
                if (z || surfaceTexture != null || (this.Y && !this.X)) {
                    this.W = false;
                    this.S = null;
                    boolean z2 = this.V;
                    this.V = false;
                    return new C2322Wi0(z, surfaceTexture, z2, this.T, this.U);
                }
                try {
                    this.R.wait();
                } catch (InterruptedException unused) {
                }
            }
            return null;
        }
    }

    public final boolean b(SurfaceTexture surfaceTexture) {
        EGLSurface eGLSurfaceEglCreateWindowSurface;
        EGL10 egl10 = this.b0;
        if (egl10 == null) {
            return false;
        }
        try {
            eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(this.c0, this.d0, surfaceTexture, null);
        } catch (Throwable unused) {
            eGLSurfaceEglCreateWindowSurface = null;
        }
        if (eGLSurfaceEglCreateWindowSurface == null || eGLSurfaceEglCreateWindowSurface.equals(EGL10.EGL_NO_SURFACE)) {
            this.f0 = null;
            return false;
        }
        if (!egl10.eglMakeCurrent(this.c0, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, this.e0)) {
            try {
                egl10.eglDestroySurface(this.c0, eGLSurfaceEglCreateWindowSurface);
            } catch (Throwable unused2) {
            }
            this.f0 = null;
            return false;
        }
        this.f0 = eGLSurfaceEglCreateWindowSurface;
        if (!this.g0) {
            this.O.onSurfaceCreated(null, null);
            this.g0 = true;
        }
        return true;
    }

    public final void c() {
        EGL10 egl10 = this.b0;
        if (egl10 == null) {
            return;
        }
        try {
            EGLContext eGLContext = this.e0;
            if (eGLContext != null) {
                egl10.eglDestroyContext(this.c0, eGLContext);
            }
        } catch (Throwable unused) {
        }
        this.e0 = null;
    }

    public final void d() {
        EGL10 egl10 = this.b0;
        if (egl10 == null) {
            return;
        }
        EGLSurface eGLSurface = this.f0;
        this.f0 = null;
        if (eGLSurface != null) {
            EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
            if (eGLSurface.equals(eGLSurface2)) {
                return;
            }
            try {
                egl10.eglMakeCurrent(this.c0, eGLSurface2, eGLSurface2, EGL10.EGL_NO_CONTEXT);
            } catch (Throwable unused) {
            }
            try {
                egl10.eglDestroySurface(this.c0, eGLSurface);
            } catch (Throwable unused2) {
            }
        }
    }

    public final boolean e() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.b0 = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.c0 = eGLDisplayEglGetDisplay;
        egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        if (!egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 8, 12344}, eGLConfigArr, 1, iArr) || iArr[0] <= 0) {
            return false;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.d0 = eGLConfig;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, eGLContext, new int[]{12440, 2, 12344});
        this.e0 = eGLContextEglCreateContext;
        return (eGLContextEglCreateContext == null || AbstractC2894ag3.b(eGLContextEglCreateContext, eGLContext)) ? false : true;
    }

    public final void f(boolean z) {
        synchronized (this.R) {
            this.Y = z;
            this.R.notifyAll();
        }
    }

    /* JADX WARN: Code duplicated, block: B:91:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        C2322Wi0 c2322Wi0A;
        EGLSurface eGLSurface;
        int iEglGetError;
        try {
            Process.setThreadPriority(-4);
        } catch (Throwable unused) {
        }
        try {
            try {
                try {
                    try {
                        if (!e()) {
                            try {
                                d();
                            } catch (Throwable unused2) {
                            }
                            try {
                                c();
                            } catch (Throwable unused3) {
                            }
                            synchronized (this.R) {
                                this.Y = false;
                                this.Z = false;
                                this.a0 = false;
                                this.R.notifyAll();
                            }
                            try {
                                this.P.a();
                                return;
                            } catch (Throwable unused4) {
                                return;
                            }
                        }
                        while (this.a0 && (c2322Wi0A = a()) != null) {
                            if (c2322Wi0A.a) {
                                d();
                                f(false);
                            }
                            SurfaceTexture surfaceTexture = c2322Wi0A.b;
                            if (surfaceTexture != null) {
                                if (this.f0 != null) {
                                    d();
                                }
                                f(b(surfaceTexture));
                            }
                            if (this.f0 != null) {
                                if (c2322Wi0A.c || c2322Wi0A.b != null) {
                                    this.O.onSurfaceChanged(null, c2322Wi0A.d, c2322Wi0A.e);
                                }
                                this.O.onDrawFrame(null);
                                EGL10 egl10 = this.b0;
                                if ((egl10 == null || (eGLSurface = this.f0) == null || (!egl10.eglSwapBuffers(this.c0, eGLSurface) && ((iEglGetError = egl10.eglGetError()) == 12299 || iEglGetError == 12301))) ? false : true) {
                                    Thread.sleep(this.Q);
                                } else {
                                    d();
                                    f(false);
                                }
                            }
                        }
                        try {
                            d();
                        } catch (Throwable unused5) {
                        }
                        try {
                            c();
                        } catch (Throwable unused6) {
                        }
                        synchronized (this.R) {
                            this.Y = false;
                            this.Z = false;
                            this.a0 = false;
                            this.R.notifyAll();
                        }
                        this.P.a();
                        return;
                        c();
                    } catch (Throwable unused7) {
                    }
                    this.P.a();
                    return;
                } catch (Throwable unused8) {
                    return;
                }
            } catch (Throwable unused9) {
                c();
                synchronized (this.R) {
                    this.Y = false;
                    this.Z = false;
                    this.a0 = false;
                    this.R.notifyAll();
                }
            }
        } catch (Throwable unused10) {
            d();
            c();
            synchronized (this.R) {
                this.Y = false;
                this.Z = false;
                this.a0 = false;
                this.R.notifyAll();
                this.P.a();
                return;
            }
        }
        synchronized (this.R) {
            this.Y = false;
            this.Z = false;
            this.a0 = false;
            this.R.notifyAll();
        }
    }
}
