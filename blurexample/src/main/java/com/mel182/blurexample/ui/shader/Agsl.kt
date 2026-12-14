package com.mel182.blurexample.ui.shader

/**
 * The Android Graphics Shading Language (AGSL) written as Kotlin string
 * that RuntimeShader compiles at runtime.
 *
 * AGSL's syntax is based on OpenGL Shading Language (GLSL), which is why you see types like float2 and half4.
 * One practical consequence of it being a string is that a typo in the shader won't fail your Kotlin build.
 * It throws when RuntimeShader(FOCUS_MASK) is constructed.
 * Created by Melchior Vrolijk
 * Droid Dev Tips (c) 2026. All rights reserved.
 */
const val FOCUS_MASK = """
    uniform float2 size;

    half4 main(float2 coord) {
        float dist = distance(coord, size * 0.5);
        float shortSide = min(size.x, size.y);
        // 0 inside the inner circle, 1 beyond the outer one
        float amount = smoothstep(shortSide * 0.2, shortSide * 0.5, dist);
        return half4(0.0, 0.0, 0.0, amount);
    }
"""