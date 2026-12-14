package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Size;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: Ot1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1535Ot1 {
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final FloatBuffer r;
    public static final FloatBuffer s;
    public static final C3452cm t;
    public Thread c;
    public EGLConfig f;
    public Surface h;
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final HashMap b = new HashMap();
    public EGLDisplay d = EGL14.EGL_NO_DISPLAY;
    public EGLContext e = EGL14.EGL_NO_CONTEXT;
    public EGLSurface g = EGL14.EGL_NO_SURFACE;
    public int i = -1;
    public int j = -1;
    public int k = -1;
    public int l = -1;
    public int m = -1;

    static {
        Locale locale = Locale.US;
        n = "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";
        o = "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nuniform mat4 uTexMatrix;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";
        p = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
        q = "#version 300 es\n#extension GL_OES_EGL_image_external : require\n#extension GL_EXT_YUV_target : require\nprecision mediump float;\nuniform __samplerExternal2DY2YEXT sTexture;\nin vec2 vTextureCoord;\nout vec4 outColor;\n\nvec3 yuvToRgb(vec3 yuv) {\n  const vec3 yuvOffset = vec3(0.0625, 0.5, 0.5);\n  const mat3 yuvToRgbColorTransform = mat3(\n    1.1689f, 1.1689f, 1.1689f,\n    0.0000f, -0.1881f, 2.1502f,\n    1.6853f, -0.6530f, 0.0000f\n  );\n  return clamp(yuvToRgbColorTransform * (yuv - yuvOffset), 0.0, 1.0);\n}\n\nvoid main() {\n  vec3 srcYuv = texture(sTexture, vTextureCoord).xyz;\n  outColor = vec4(yuvToRgb(srcYuv), 1.0);\n}";
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(32);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        floatBufferAsFloatBuffer.position(0);
        r = floatBufferAsFloatBuffer;
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(32);
        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer2 = byteBufferAllocateDirect2.asFloatBuffer();
        floatBufferAsFloatBuffer2.put(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
        floatBufferAsFloatBuffer2.position(0);
        s = floatBufferAsFloatBuffer2;
        t = new C3452cm(EGL14.EGL_NO_SURFACE, 0, 0);
    }

    public static void a(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        StringBuilder sbI = AbstractC6079mb1.i(str, ": EGL error: 0x");
        sbI.append(Integer.toHexString(iEglGetError));
        throw new IllegalStateException(sbI.toString());
    }

    public static void b(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        StringBuilder sbI = AbstractC6079mb1.i(str, ": GL error 0x");
        sbI.append(Integer.toHexString(iGlGetError));
        throw new IllegalStateException(sbI.toString());
    }

    public static void e(int i, String str) {
        if (i < 0) {
            throw new IllegalStateException(AbstractC6079mb1.e("Unable to locate '", str, "' in program"));
        }
    }

    public static EGLSurface j(EGLDisplay eGLDisplay, EGLConfig eGLConfig, Surface surface) {
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, new int[]{12344}, 0);
        a("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface != null) {
            return eGLSurfaceEglCreateWindowSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    public static int m(W30 w30, C0675Gm0 c0675Gm0) {
        if (c0675Gm0 == C0675Gm0.c0) {
            return o(35632, w30.a() ? q : p);
        }
        try {
            c0675Gm0.getClass();
            throw new IllegalArgumentException("Invalid fragment shader");
        } catch (Throwable th) {
            if (th instanceof IllegalArgumentException) {
                throw th;
            }
            throw new IllegalArgumentException("Unable to compile fragment shader", th);
        }
    }

    public static int o(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        b("glCreateShader type=" + i);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        GLES20.glDeleteShader(iGlCreateShader);
        StringBuilder sbH = AbstractC6079mb1.h("Could not compile shader type ", i, ":");
        sbH.append(GLES20.glGetShaderInfoLog(iGlCreateShader));
        throw new IllegalStateException(sbH.toString());
    }

    public final void c() {
        Re3.f("Method call must be called on the GL thread.", this.c == Thread.currentThread());
    }

    public final void d(boolean z) {
        Re3.f(z ? "OpenGlRenderer is not initialized" : "OpenGlRenderer is already initialized", z == this.a.get());
    }

    public final void f(W30 w30) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.d = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.d, iArr, 0, iArr, 1)) {
            this.d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        int i = w30.a() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.d, new int[]{12324, i, 12323, i, 12322, i, 12321, w30.a() ? 2 : 8, 12325, 0, 12326, 0, 12352, w30.a() ? 64 : 4, 12610, !w30.a() ? 1 : 0, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, w30.a() ? 3 : 2, 12344}, 0);
        a("eglCreateContext");
        this.f = eGLConfig;
        this.e = eGLContextEglCreateContext;
        EGL14.eglQueryContext(this.d, eGLContextEglCreateContext, 12440, new int[1], 0);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007a  */
    /* JADX WARN: Code duplicated, block: B:35:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0084  */
    public final void g(W30 w30, C0675Gm0 c0675Gm0) throws Throwable {
        int i;
        int i2;
        int iO;
        try {
            iO = o(35633, w30.a() ? o : n);
            try {
                int iM = m(w30, c0675Gm0);
                try {
                    int iGlCreateProgram = GLES20.glCreateProgram();
                    try {
                        b("glCreateProgram");
                        GLES20.glAttachShader(iGlCreateProgram, iO);
                        b("glAttachShader");
                        GLES20.glAttachShader(iGlCreateProgram, iM);
                        b("glAttachShader");
                        GLES20.glLinkProgram(iGlCreateProgram);
                        int[] iArr = new int[1];
                        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                        if (iArr[0] == 1) {
                            this.j = iGlCreateProgram;
                        } else {
                            throw new IllegalStateException("Could not link program: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
                        }
                    } catch (IllegalArgumentException e) {
                        e = e;
                        i = iM;
                        e = e;
                        i2 = iGlCreateProgram;
                        if (iO != -1) {
                            GLES20.glDeleteShader(iO);
                        }
                        if (i != -1) {
                            GLES20.glDeleteShader(i);
                        }
                        if (i2 != -1) {
                            GLES20.glDeleteProgram(i2);
                        }
                        throw e;
                    } catch (IllegalStateException e2) {
                        e = e2;
                        i = iM;
                        e = e;
                        i2 = iGlCreateProgram;
                        if (iO != -1) {
                            GLES20.glDeleteShader(iO);
                        }
                        if (i != -1) {
                            GLES20.glDeleteShader(i);
                        }
                        if (i2 != -1) {
                            GLES20.glDeleteProgram(i2);
                        }
                        throw e;
                    }
                } catch (IllegalArgumentException | IllegalStateException e3) {
                    i2 = -1;
                    i = iM;
                    e = e3;
                }
            } catch (IllegalArgumentException | IllegalStateException e4) {
                e = e4;
                i = -1;
                i2 = -1;
            }
        } catch (IllegalArgumentException e5) {
            e = e5;
            i = -1;
            i2 = -1;
            iO = -1;
            if (iO != -1) {
                GLES20.glDeleteShader(iO);
            }
            if (i != -1) {
                GLES20.glDeleteShader(i);
            }
            if (i2 != -1) {
                GLES20.glDeleteProgram(i2);
            }
            throw e;
        } catch (IllegalStateException e6) {
            e = e6;
            i = -1;
            i2 = -1;
            iO = -1;
            if (iO != -1) {
                GLES20.glDeleteShader(iO);
            }
            if (i != -1) {
                GLES20.glDeleteShader(i);
            }
            if (i2 != -1) {
                GLES20.glDeleteProgram(i2);
            }
            throw e;
        }
    }

    public final void h() {
        EGLDisplay eGLDisplay = this.d;
        EGLConfig eGLConfig = this.f;
        Objects.requireNonNull(eGLConfig);
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
        a("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface == null) {
            throw new IllegalStateException("surface was null");
        }
        this.g = eGLSurfaceEglCreatePbufferSurface;
    }

    public final void i() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        b("glGenTextures");
        int i = iArr[0];
        GLES20.glBindTexture(36197, i);
        b("glBindTexture " + i);
        GLES20.glTexParameterf(36197, 10241, 9728.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        b("glTexParameter");
        this.i = i;
    }

    public final String k(W30 w30) {
        d(false);
        try {
            f(w30);
            h();
            p(this.g);
            String strGlGetString = GLES20.glGetString(7939);
            return strGlGetString != null ? strGlGetString : "";
        } catch (IllegalStateException e) {
            e.getMessage();
            return "";
        } finally {
            q();
        }
    }

    public final void l(W30 w30, C0675Gm0 c0675Gm0) throws Throwable {
        d(false);
        try {
            if (w30.a() && !k(w30).contains("GL_EXT_YUV_target")) {
                w30 = W30.d;
            }
            f(w30);
            h();
            p(this.g);
            g(w30, c0675Gm0);
            n();
            i();
            t();
            this.c = Thread.currentThread();
            this.a.set(true);
        } catch (IllegalArgumentException e) {
            e = e;
            q();
            throw e;
        } catch (IllegalStateException e2) {
            e = e2;
            q();
            throw e;
        }
    }

    public final void n() {
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.j, "aPosition");
        this.l = iGlGetAttribLocation;
        e(iGlGetAttribLocation, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.j, "aTextureCoord");
        this.m = iGlGetAttribLocation2;
        e(iGlGetAttribLocation2, "aTextureCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.j, "uTexMatrix");
        this.k = iGlGetUniformLocation;
        e(iGlGetUniformLocation, "uTexMatrix");
    }

    public final void p(EGLSurface eGLSurface) {
        this.d.getClass();
        this.e.getClass();
        if (!EGL14.eglMakeCurrent(this.d, eGLSurface, eGLSurface, this.e)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    public final void q() {
        int i = this.j;
        if (i != -1) {
            GLES20.glDeleteProgram(i);
            this.j = -1;
        }
        if (!Objects.equals(this.d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            HashMap map = this.b;
            for (C3452cm c3452cm : map.values()) {
                if (!Objects.equals(c3452cm.a, EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.d, c3452cm.a)) {
                    try {
                        a("eglDestroySurface");
                    } catch (IllegalStateException e) {
                        e.toString();
                    }
                }
            }
            map.clear();
            if (!Objects.equals(this.g, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.d, this.g);
                this.g = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.d, this.e);
                this.e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.d);
            this.d = EGL14.EGL_NO_DISPLAY;
        }
        this.f = null;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = -1;
        this.i = -1;
        this.h = null;
        this.c = null;
    }

    public final void r(Surface surface, boolean z) {
        if (this.h == surface) {
            this.h = null;
            p(this.g);
        }
        HashMap map = this.b;
        C3452cm c3452cm = t;
        C3452cm c3452cm2 = z ? (C3452cm) map.remove(surface) : (C3452cm) map.put(surface, c3452cm);
        if (c3452cm2 == null || c3452cm2 == c3452cm) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.d, c3452cm2.a);
        } catch (RuntimeException e) {
            e.getMessage();
        }
    }

    public final void s(long j, float[] fArr, Surface surface) {
        d(true);
        c();
        HashMap map = this.b;
        Re3.f("The surface is not registered.", map.containsKey(surface));
        C3452cm c3452cm = (C3452cm) map.get(surface);
        Objects.requireNonNull(c3452cm);
        if (c3452cm == t) {
            try {
                EGLDisplay eGLDisplay = this.d;
                EGLConfig eGLConfig = this.f;
                Objects.requireNonNull(eGLConfig);
                EGLSurface eGLSurfaceJ = j(eGLDisplay, eGLConfig, surface);
                int[] iArr = new int[1];
                EGL14.eglQuerySurface(this.d, eGLSurfaceJ, 12375, iArr, 0);
                int i = iArr[0];
                int[] iArr2 = new int[1];
                EGL14.eglQuerySurface(this.d, eGLSurfaceJ, 12374, iArr2, 0);
                Size size = new Size(i, iArr2[0]);
                c3452cm = new C3452cm(eGLSurfaceJ, size.getWidth(), size.getHeight());
            } catch (IllegalArgumentException | IllegalStateException e) {
                e.getMessage();
                c3452cm = null;
            }
            if (c3452cm == null) {
                return;
            } else {
                map.put(surface, c3452cm);
            }
        }
        Surface surface2 = this.h;
        EGLSurface eGLSurface = c3452cm.a;
        if (surface != surface2) {
            p(eGLSurface);
            this.h = surface;
            int i2 = c3452cm.b;
            int i3 = c3452cm.c;
            GLES20.glViewport(0, 0, i2, i3);
            GLES20.glScissor(0, 0, i2, i3);
        }
        GLES20.glUniformMatrix4fv(this.k, 1, false, fArr, 0);
        b("glUniformMatrix4fv");
        GLES20.glDrawArrays(5, 0, 4);
        b("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.d, eGLSurface, j);
        if (EGL14.eglSwapBuffers(this.d, eGLSurface)) {
            return;
        }
        Integer.toHexString(EGL14.eglGetError());
        r(surface, false);
    }

    public final void t() {
        GLES20.glUseProgram(this.j);
        b("glUseProgram");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.i);
        GLES20.glEnableVertexAttribArray(this.l);
        b("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.l, 2, 5126, false, 0, (Buffer) r);
        b("glVertexAttribPointer");
        GLES20.glEnableVertexAttribArray(this.m);
        b("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.m, 2, 5126, false, 0, (Buffer) s);
        b("glVertexAttribPointer");
    }
}
