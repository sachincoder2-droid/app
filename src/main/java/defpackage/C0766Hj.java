package defpackage;

/* JADX INFO: renamed from: Hj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0766Hj {
    public final /* synthetic */ int a;
    public final StringBuilder b;
    public boolean c;

    public C0766Hj(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new StringBuilder();
                break;
            case 2:
                this.b = new StringBuilder();
                break;
            default:
                this.b = new StringBuilder();
                break;
        }
    }

    public final String a(String str) {
        CharSequence charSequenceSubSequence;
        StringBuilder sb = this.b;
        switch (this.a) {
            case 0:
                StringBuilder sb2 = new StringBuilder(str.length());
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (sb.length() != 0) {
                        sb.append(cCharAt);
                        int length2 = sb.length();
                        if (length2 == 2 && !AbstractC0974Jj.d(cCharAt)) {
                            sb2.append((CharSequence) sb);
                            sb.setLength(0);
                        } else if (cCharAt == ']') {
                            if (length2 < 4) {
                                sb2.append((CharSequence) sb);
                            } else {
                                this.c = true;
                            }
                            sb.setLength(0);
                        } else if (!AbstractC0974Jj.c(cCharAt) || length2 >= 48) {
                            sb2.append((CharSequence) sb);
                            sb.setLength(0);
                        }
                    } else if (cCharAt == '[') {
                        sb.append(cCharAt);
                    } else if (this.c && cCharAt == ' ') {
                        this.c = false;
                    } else {
                        this.c = false;
                        sb2.append(cCharAt);
                    }
                }
                return sb2.toString();
            case 1:
                StringBuilder sb3 = new StringBuilder(str.length());
                int length3 = str.length();
                for (int i2 = 0; i2 < length3; i2++) {
                    char cCharAt2 = str.charAt(i2);
                    if (sb.length() != 0) {
                        sb.append(cCharAt2);
                        if (cCharAt2 == ']') {
                            if (sb.length() < 4) {
                                sb3.append((CharSequence) sb);
                            } else {
                                this.c = true;
                            }
                            sb.setLength(0);
                        } else if ((('a' > cCharAt2 || cCharAt2 >= '{') && (('A' > cCharAt2 || cCharAt2 >= '[') && cCharAt2 != '_')) || sb.length() > 26) {
                            sb3.append((CharSequence) sb);
                            sb.setLength(0);
                        }
                    } else if (cCharAt2 == '[') {
                        sb.append(cCharAt2);
                    } else if (this.c && cCharAt2 == ' ') {
                        this.c = false;
                    } else {
                        this.c = false;
                        sb3.append(cCharAt2);
                    }
                }
                return sb3.toString();
            default:
                if (this.c) {
                    int length4 = str.length();
                    int i3 = 0;
                    while (true) {
                        if (i3 < length4) {
                            char cCharAt3 = str.charAt(i3);
                            if (Character.isDigit(cCharAt3) || cCharAt3 == '.') {
                                i3++;
                            } else {
                                charSequenceSubSequence = str.subSequence(i3, str.length());
                            }
                        } else {
                            charSequenceSubSequence = "";
                        }
                    }
                    str = charSequenceSubSequence.toString();
                    if (str.length() == 0) {
                        return "";
                    }
                    this.c = false;
                }
                sb.append(str);
                String string = sb.toString();
                LQ1 lq1 = GL0.a;
                if (AbstractC5868ln2.x(string, "string=\"", false) || AbstractC5868ln2.x(string, "DSML", false)) {
                    LQ1 lq2 = GL0.b;
                    LQ1 lq3 = GL0.a;
                    C6869pY0 c6869pY0 = (C6869pY0) Z42.j(LQ1.c(lq2, lq3.g(string, "")));
                    this.c = c6869pY0 != null && c6869pY0.b().P == lq3.g(string, "").length() - 1;
                }
                String strA = GL0.a(string);
                int length5 = strA.length() - 64;
                if (length5 < 0) {
                    length5 = 0;
                }
                int length6 = strA.length();
                int i4 = length5;
                while (true) {
                    if (i4 >= length6) {
                        i4 = -1;
                    } else {
                        char cCharAt4 = strA.charAt(i4);
                        if (cCharAt4 != '\"' && cCharAt4 != '<') {
                            i4++;
                        }
                    }
                }
                if (i4 < 0) {
                    length5 = strA.length();
                } else {
                    int i5 = i4 - 24;
                    if (i5 >= length5) {
                        length5 = i5;
                    }
                    if (length5 < 0) {
                        length5 = 0;
                    }
                }
                sb.setLength(0);
                sb.append((CharSequence) strA, length5, strA.length());
                return strA.substring(0, length5);
        }
    }

    public String b() {
        switch (this.a) {
            case 0:
                StringBuilder sb = this.b;
                String string = sb.toString();
                sb.setLength(0);
                this.c = false;
                return string;
            default:
                StringBuilder sb2 = this.b;
                String string2 = sb2.toString();
                sb2.setLength(0);
                this.c = false;
                return string2;
        }
    }
}
