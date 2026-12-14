package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.VolumeShaper;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: oD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6517oD0 {
    public final C5177jD0 A;
    public final int a;
    public final InterfaceC0035Ai0 b;
    public final Context c;
    public final AudioManager d;
    public final Handler e;
    public final AudioAttributes f;
    public MediaPlayer g;
    public MediaPlayer h;
    public MediaPlayer i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public AudioFocusRequest t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* JADX WARN: Type inference failed for: r1v10, types: [jD0] */
    public C6517oD0(Context context, int i, QA0 qa0) {
        this.a = i;
        this.b = qa0;
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext;
        Object systemService = applicationContext.getSystemService("audio");
        this.d = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        this.e = new Handler(Looper.getMainLooper());
        this.f = new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
        this.w = true;
        this.A = new AudioManager.OnAudioFocusChangeListener() { // from class: jD0
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i2) {
                C6517oD0 c6517oD0 = this.a;
                if (i2 == -3) {
                    c6517oD0.v = true;
                    c6517oD0.f(0.25f);
                    return;
                }
                if (i2 == -2 || i2 == -1) {
                    c6517oD0.u = false;
                    c6517oD0.w = false;
                    if (i2 == -1) {
                        c6517oD0.t = null;
                    }
                    c6517oD0.e();
                    return;
                }
                if (i2 != 1) {
                    return;
                }
                c6517oD0.u = true;
                c6517oD0.w = true;
                c6517oD0.v = false;
                c6517oD0.f(1.0f);
                c6517oD0.e();
            }
        };
    }

    public static final void a(C6517oD0 c6517oD0) {
        MediaPlayer mediaPlayer;
        MediaPlayer mediaPlayer2;
        Object nu1;
        if (c6517oD0.n || !c6517oD0.j || !c6517oD0.k || (mediaPlayer = c6517oD0.g) == null || (mediaPlayer2 = c6517oD0.h) == null) {
            return;
        }
        try {
            mediaPlayer.setNextMediaPlayer(mediaPlayer2);
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        c6517oD0.n = !(nu1 instanceof NU1);
    }

    public static void b(MediaPlayer mediaPlayer) {
        if (mediaPlayer == null) {
            return;
        }
        try {
            mediaPlayer.createVolumeShaper(new VolumeShaper.Configuration.Builder().setDuration(AbstractC9316yf3.c(1600L, 1L)).setCurve(new float[]{0.0f, 1.0f}, new float[]{1.0f, 0.0f}).setInterpolatorType(2).build()).apply(VolumeShaper.Operation.PLAY);
        } catch (Exception unused) {
        }
    }

    public final MediaPlayer c(int i, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1) {
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setAudioAttributes(this.f);
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.c.getResources().openRawResourceFd(i);
            try {
                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, null);
                mediaPlayer.setLooping(z);
                mediaPlayer.setOnPreparedListener(new C5713lD0(this, interfaceC0035Ai0));
                mediaPlayer.setOnErrorListener(new C5981mD0(i, interfaceC0035Ai1));
                mediaPlayer.prepareAsync();
                return mediaPlayer;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(assetFileDescriptorOpenRawResourceFd, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("INTRO sound load_failed res=" + i + " " + e.getClass().getSimpleName());
            interfaceC0035Ai1.a();
            return null;
        }
    }

    public final void d() {
        AudioFocusRequest audioFocusRequest;
        if (this.s) {
            return;
        }
        this.s = true;
        AudioManager audioManager = this.d;
        if (audioManager != null && (audioFocusRequest = this.t) != null) {
            try {
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
            } catch (Throwable unused) {
            }
            this.t = null;
            this.u = false;
        }
        ArrayList arrayListA = AbstractC0450Ei.A(new MediaPlayer[]{this.g, this.h, this.i});
        this.g = null;
        this.h = null;
        this.i = null;
        this.x = false;
        this.z = false;
        new Thread(new Z9(26, arrayListA, this), "intro-sound-release").start();
    }

    public final void e() {
        MediaPlayer mediaPlayer;
        boolean z;
        if (this.s) {
            return;
        }
        boolean z2 = (!this.o || this.p || this.q || this.r) ? false : true;
        if (z2 && !this.u && this.w) {
            AudioManager audioManager = this.d;
            if (audioManager == null) {
                this.u = true;
            } else {
                AudioFocusRequest audioFocusRequestBuild = this.t;
                if (audioFocusRequestBuild == null) {
                    audioFocusRequestBuild = new AudioFocusRequest.Builder(2).setAudioAttributes(this.f).setOnAudioFocusChangeListener(this.A, this.e).setWillPauseWhenDucked(false).build();
                    this.t = audioFocusRequestBuild;
                }
                try {
                    z = audioManager.requestAudioFocus(audioFocusRequestBuild) == 1;
                } catch (Exception unused) {
                }
                this.u = z;
                if (!z) {
                    this.w = false;
                    AbstractC3806e6.c("INTRO sound focus_refused");
                }
            }
        }
        boolean z3 = z2 && this.u;
        float fFloatValue = ((Number) this.b.a()).floatValue();
        if (!z3) {
            if (this.x) {
                this.x = false;
                try {
                    MediaPlayer mediaPlayer2 = this.g;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.pause();
                    }
                } catch (Throwable unused2) {
                }
            }
            if (this.z) {
                this.z = false;
                try {
                    MediaPlayer mediaPlayer3 = this.h;
                    if (mediaPlayer3 != null) {
                        mediaPlayer3.pause();
                        return;
                    }
                    return;
                } catch (Throwable unused3) {
                    return;
                }
            }
            return;
        }
        if (fFloatValue >= 30.0f || this.y) {
            if (this.x) {
                this.x = false;
                try {
                    MediaPlayer mediaPlayer4 = this.g;
                    if (mediaPlayer4 != null) {
                        mediaPlayer4.pause();
                    }
                } catch (Throwable unused4) {
                }
            }
            MediaPlayer mediaPlayer5 = this.h;
            if (mediaPlayer5 == null || !this.k || this.z) {
                return;
            }
            try {
                mediaPlayer5.start();
                this.z = true;
            } catch (Exception e) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("INTRO sound bed_failed ".concat(e.getClass().getSimpleName()));
            }
        } else {
            if (this.z) {
                this.z = false;
                try {
                    MediaPlayer mediaPlayer6 = this.h;
                    if (mediaPlayer6 != null) {
                        mediaPlayer6.pause();
                    }
                } catch (Throwable unused5) {
                }
            }
            if (this.m || (mediaPlayer = this.g) == null || !this.j) {
                return;
            }
            int i = (int) (fFloatValue * 1000.0f);
            try {
                if (Math.abs(mediaPlayer.getCurrentPosition() - i) > 150) {
                    mediaPlayer.seekTo(i, 3);
                }
                if (!this.x) {
                    mediaPlayer.start();
                    this.x = true;
                }
            } catch (Exception e2) {
                this.m = true;
                this.x = false;
                File file2 = AbstractC3806e6.a;
                AbstractC3806e6.c("INTRO sound film_failed ".concat(e2.getClass().getSimpleName()));
            }
        }
        f(this.v ? 0.25f : 1.0f);
    }

    public final void f(float f) {
        try {
            MediaPlayer mediaPlayer = this.g;
            if (mediaPlayer != null) {
                mediaPlayer.setVolume(f, f);
            }
        } catch (Throwable unused) {
        }
        try {
            MediaPlayer mediaPlayer2 = this.h;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setVolume(f, f);
            }
        } catch (Throwable unused2) {
        }
    }
}
