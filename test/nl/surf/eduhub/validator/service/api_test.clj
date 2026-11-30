(ns nl.surf.eduhub.validator.service.api-test
  (:require [clojure.test :refer [deftest is testing]]
            [nl.surf.eduhub.validator.service.config-test :as config-test]
            [nl.surf.eduhub.validator.service.api :as api]
            [nl.jomco.http-status-codes :as http-status]))

(def test-config
  config-test/default-expected-value)

(deftest routes-test
  (testing "Public routes"
    (let [app (api/compose-app test-config)]
      (is (= {:status http-status/not-found}
             (-> {:request-method :get :uri "/favicon.ico"}
                 app
                 (select-keys [:status])))))))
