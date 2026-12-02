package com.poly.sof309.controllers;

import jakarta.servlet.FilterChain;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Tiện ích giả lập nhẹ các đối tượng Jakarta Servlet để kiểm thử Controller không cần Tomcat/DB.
 */
final class ServletTestHelper {

    private ServletTestHelper() {
    }

    static final class SessionHolder {
        final Map<String, Object> attributes = new HashMap<>();
        boolean invalidated = false;

        final HttpSession proxy = (HttpSession) Proxy.newProxyInstance(
                HttpSession.class.getClassLoader(),
                new Class<?>[]{HttpSession.class},
                (obj, method, args) -> {
                    switch (method.getName()) {
                        case "getAttribute":
                            return attributes.get(args[0]);
                        case "setAttribute":
                            attributes.put((String) args[0], args[1]);
                            return null;
                        case "removeAttribute":
                            attributes.remove(args[0]);
                            return null;
                        case "invalidate":
                            invalidated = true;
                            attributes.clear();
                            return null;
                        default:
                            return defaultReturn(method.getReturnType());
                    }
                }
        );
    }

    static final class RequestHolder {
        final Map<String, String> params = new LinkedHashMap<>();
        final Map<String, Object> attributes = new HashMap<>();
        String forwardedPath;
        String contextPath = "/FOODGO";
        String requestUri = "/FOODGO/home";
        String method = "GET";
        final SessionHolder sessionHolder;
        final HttpServletRequest proxy;

        RequestHolder(SessionHolder sessionHolder) {
            this.sessionHolder = sessionHolder;
            this.proxy = (HttpServletRequest) Proxy.newProxyInstance(
                    HttpServletRequest.class.getClassLoader(),
                    new Class<?>[]{HttpServletRequest.class},
                    (obj, method, args) -> {
                        switch (method.getName()) {
                            case "getParameter":
                                return params.get(args[0]);
                            case "getParameterMap":
                                Map<String, String[]> map = new LinkedHashMap<>();
                                for (Map.Entry<String, String> e : params.entrySet()) {
                                    map.put(e.getKey(), new String[]{e.getValue()});
                                }
                                return map;
                            case "getAttribute":
                                return attributes.get(args[0]);
                            case "setAttribute":
                                attributes.put((String) args[0], args[1]);
                                return null;
                            case "getSession":
                                return this.sessionHolder.proxy;
                            case "getContextPath":
                                return contextPath;
                            case "getRequestURI":
                                return requestUri;
                            case "getMethod":
                                return this.method;
                            case "getRequestDispatcher":
                                String path = (String) args[0];
                                return (RequestDispatcher) Proxy.newProxyInstance(
                                        RequestDispatcher.class.getClassLoader(),
                                        new Class<?>[]{RequestDispatcher.class},
                                        (dObj, dMethod, dArgs) -> {
                                            if ("forward".equals(dMethod.getName())) {
                                                forwardedPath = path;
                                            }
                                            return null;
                                        }
                                );
                            default:
                                return defaultReturn(method.getReturnType());
                        }
                    }
            );
        }
    }

    static final class ResponseHolder {
        String redirectLocation;

        final HttpServletResponse proxy = (HttpServletResponse) Proxy.newProxyInstance(
                HttpServletResponse.class.getClassLoader(),
                new Class<?>[]{HttpServletResponse.class},
                (obj, method, args) -> {
                    if ("sendRedirect".equals(method.getName())) {
                        redirectLocation = (String) args[0];
                    }
                    return defaultReturn(method.getReturnType());
                }
        );
    }

    static final class ChainHolder {
        boolean called = false;

        final FilterChain proxy = (ServletRequest req, ServletResponse resp) -> called = true;
    }

    private static Object defaultReturn(Class<?> type) {
        if (!type.isPrimitive()) {
            return null;
        }
        if (type == boolean.class) {
            return false;
        }
        if (type == int.class) {
            return 0;
        }
        if (type == long.class) {
            return 0L;
        }
        return 0;
    }
}
