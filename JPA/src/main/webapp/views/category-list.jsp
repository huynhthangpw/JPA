<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Danh sách Category</title>
</head>
<body>
<h2>Danh sách Category</h2>

<table border="1" cellpadding="5" cellspacing="0">
    <tr>
        <th>ID</th>
        <th>Tên Category</th>
        <th>Người tạo</th>
        <c:if test="${sessionScope.user.roleId != 1}">
            <th>Hành động</th>
        </c:if>
    </tr>
    <c:forEach var="cate" items="${categories}">
        <tr>
            <td>${cate.id}</td>
            <td>${cate.name}</td>
            <td>${cate.user.username}</td>
            <c:if test="${sessionScope.user.roleId != 1}">
                <td>
                    <a href="<c:url value='/category/edit'><c:param name='id' value='${cate.id}'/></c:url>">Sửa</a> |
                    <a href="<c:url value='/category/delete'><c:param name='id' value='${cate.id}'/></c:url>"
                       onclick="return confirm('Bạn có chắc chắn muốn xóa?');">Xóa</a>
                </td>
            </c:if>
        </tr>
    </c:forEach>
</table>

<c:if test="${sessionScope.user.roleId != 1}">
    <br>
    <a href="<c:url value='/category/add'/>">Thêm mới Category</a>
</c:if>

<br><br>
<a href="<c:url value='/logout'/>">Đăng xuất</a>
</body>
</html>
